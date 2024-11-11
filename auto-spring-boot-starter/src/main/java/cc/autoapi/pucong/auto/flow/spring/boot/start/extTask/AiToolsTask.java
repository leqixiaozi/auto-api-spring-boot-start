package cc.autoapi.pucong.auto.flow.spring.boot.start.extTask;


import cc.autoapi.pucong.auto.flow.core.flow.execNode.ai.send.AbstractAiSendSendTool;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.api.ApiHandlerMsgDto;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.log.LogNodeHandlerMsgDto;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.node.*;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.exec.DataBus;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.exec.publish.ProcessExecApiPublish;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.exec.publish.ProcessExecLogPublish;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.DataTypeEnum;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.LogLevelTypeEnum;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.NodeTypeEnum;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.task.AbstractTask;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.task.TaskFactory;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.task.extend.AbstractExtendTask;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.utils.DataValueUtils;
import cc.autoapi.pucong.auto.flow.core.root.utils.ApplicationContextUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class AiToolsTask extends AbstractExtendTask {

    private List<NodeParamIn> paramsIns;
    private List<NodeParamOut> paramsOuts;
    private JSONArray messages = new JSONArray();

    public AiToolsTask() {
        paramsIns = new ArrayList<>();
        NodeParamIn system = new NodeParamIn()
                .setParamCode("system")
                .setDateType(DataTypeEnum.TXT)
                .setDesc("系统提示词")
                .setNeedValue(false);
        paramsIns.add(system);
        NodeParamIn question = new NodeParamIn()
                .setParamCode("question")
                .setDateType(DataTypeEnum.TXT)
                .setDesc("问题内容")
                .setNeedValue(true);
        paramsIns.add(question);

        paramsOuts = new ArrayList<>();
        NodeParamOut msg = new NodeParamOut()
                .setParamCode("msg")
                .setDesc("ai回答结果")
                .setDateType(DataTypeEnum.STRING);
        paramsOuts.add(msg);
    }

    @Override
    public void run() {
        ExecParamIn system = getParamInInfo("system");
        Object systemObj = system.getDateValue();
        String systemStr = systemObj.toString();

        ExecParamIn question = getParamInInfo("question");
        Object questionObj = question.getDateValue();
        String questionStr = questionObj.toString();

        AbstractAiSendSendTool sendSendTool = (AbstractAiSendSendTool) ApplicationContextUtil.getBean(AbstractAiSendSendTool.class);
        // 查询工具信息
        JSONArray tools = getToolsInfo();
        sendSendTool.initTools(tools);
        JSONObject systemMsg = new JSONObject();
        systemMsg.put("role", "system");
        systemMsg.put("content", systemStr);
        JSONObject startNodeInfo = new JSONObject();
        startNodeInfo.put("role", "user");
        startNodeInfo.put("content", questionStr);
        messages.add(systemMsg);
        messages.add(startNodeInfo);
        JSONObject jsonObject = sendSendTool.sendToolsToAi(messages);
        // 使用工具
        String result = userTool(sendSendTool, jsonObject);
        setParamOutValue("msg", result);
    }

    private String userTool(AbstractAiSendSendTool sendSendTool, JSONObject jsonObject) {
        messages.add(jsonObject);
        JSONArray toolCalls = jsonObject.getJSONArray("tool_calls");
        if (toolCalls != null) {
            // 异步执行
            for (Object toolCall : toolCalls) {
                JSONObject toolCallJson = (JSONObject) toolCall;
                String id = toolCallJson.getString("id");
                String toolCallName = toolCallJson.getJSONObject("function").getString("name");
                JSONObject toolCallArguments = toolCallJson.getJSONObject("function").getJSONObject("arguments");
                // 执行工具
                JSONObject toolsResult = runResult(toolCallName, toolCallArguments);
                // 设置结果
                JSONObject msg = new JSONObject();
                msg.put("role", "tool");
                msg.put("tool_call_id", id);
                msg.put("name", toolCallName);
                msg.put("content", JSON.toJSONString(toolsResult));
                messages.add(msg);
            }
            // 再次调用
            JSONObject jsonObject1 = sendSendTool.sendToolsToAi(messages);
            return userTool(sendSendTool, jsonObject1);
        } else {
            return jsonObject.getString("content");
        }
    }

    private JSONObject runResult(String toolCallName, JSONObject toolCallArguments) {
        ProcessExecApiPublish apiPublish = DataBus.getApiPublish();
        ProcessExecLogPublish nodeLogPublish = DataBus.getNodeLogPublish();
        String instanceId = getInstanceId();
        JSONObject result = new JSONObject();
        //执行工具组件
        ExecNode execNode = getExecNode();
        String nodeId = execNode.getUuid();
        String apiId = getApiId();
        // 查询下一节点
        List<TaskNodeRelation> taskNodeRelationList = DataBus.getTaskNodeRelationList(apiId);
        List<String> nextNodeIdList = taskNodeRelationList.stream().filter(relation -> {
            return relation.getNodeFromId().equals(nodeId) && relation.getRelationType() == 2;
        }).map(relation -> relation.getNodeToId()).collect(Collectors.toList());
        List<TaskNode> execNodeList = DataBus.getTaskNodeList(apiId);
        Map<String, TaskNode> execParamInHashMap = execNodeList.stream().collect(Collectors.toMap(TaskNode::getUuid, s -> s));
        for (String id : nextNodeIdList) {
            TaskNode taskNode = execParamInHashMap.get(id);
            if (taskNode != null) {
                if (toolCallName.equals(taskNode.getNodeName())) {
                    ExecNode execNode1 = new ExecNode(taskNode);
                    if (NodeTypeEnum.FOR.getKey().equals(taskNode.getNodeType())) {
                        execNode1 = new ExecNodeFor(taskNode);
                    } else if (NodeTypeEnum.PROCESS.getKey().equals(taskNode.getNodeType())) {
                        execNode1 = new ExecNodeProcess(taskNode);
                    }
                    AbstractTask task = TaskFactory.getTask(execNode1.getNodeType());
                    task.setApiId(apiId);
                    task.setInstanceId(instanceId);
                    task.setExecNode(execNode1);
                    // 设置输入参数
                    List<ExecParamIn> paramInList = execNode1.getParamInList();
                    for (ExecParamIn execParamIn : paramInList) {
                        String paramCode = execParamIn.getParamCode();
                        DataTypeEnum dateType = execParamIn.getDateType();
                        // 获取参数值
                        Object dateValue = toolCallArguments.get(paramCode);
                        // 转换数据类型
                        execParamIn.setDateValue(DataValueUtils.transDataType(paramCode, dateType, dateValue));
                    }
                    nodeLogPublish.publicMessageByAsync(LogNodeHandlerMsgDto.start(apiId, instanceId, execNode1.getUuid()));
                    // 执行
                    try {
                        task.run();
                        // 成功通知
                        nodeLogPublish.publicMessageByAsync(LogNodeHandlerMsgDto.ok(apiId, instanceId, nodeId, false));
                    } catch (Exception e) {
                        String stackTrace = ExceptionUtils.getStackTrace(e);
                        String logContent = String.format("节点执行失败,api实例id：%s，节点名称:%s,\r error: %s", instanceId, execNode.getNodeName(), stackTrace);
                        log.error(logContent, e);
                        apiPublish.publicMessageByAsync(ApiHandlerMsgDto.error(apiId, instanceId, logContent));
                        apiPublish.publicMessageByAsync(ApiHandlerMsgDto.log(apiId, instanceId, LogLevelTypeEnum.ERROR, logContent));
                        nodeLogPublish.publicMessageByAsync(LogNodeHandlerMsgDto.error(apiId, instanceId, execNode1.getUuid()));
                        nodeLogPublish.publicMessageByAsync(LogNodeHandlerMsgDto.log(apiId, instanceId, execNode1.getUuid(), LogLevelTypeEnum.ERROR, logContent));
                        execNode.setNodeExecResultError(logContent);
                    }
                    // 获取结果
                    List<ExecParamOut> paramOutList = execNode1.getParamOutList();
                    for (ExecParamOut execParamOut : paramOutList) {
                        Object dataValue = execParamOut.getDateValue();
                        String paramCode = execParamOut.getParamCode();
                        result.put(paramCode, dataValue);
                    }
                }
            }
        }
        return result;
    }

    private JSONArray getToolsInfo() {
        JSONArray tools = new JSONArray();
        ExecNode execNode = getExecNode();
        String nodeId = execNode.getUuid();
        String apiId = getApiId();
        // 查询下一节点
        List<TaskNodeRelation> taskNodeRelationList = DataBus.getTaskNodeRelationList(apiId);
        List<String> nextNodeIdList = taskNodeRelationList.stream().filter(relation -> {
            return relation.getNodeFromId().equals(nodeId) && relation.getRelationType() == 2;
        }).map(relation -> relation.getNodeToId()).collect(Collectors.toList());
        List<TaskNode> execNodeList = DataBus.getTaskNodeList(apiId);
        Map<String, TaskNode> execParamInHashMap = execNodeList.stream().collect(Collectors.toMap(TaskNode::getUuid, s -> s));
        for (String id : nextNodeIdList) {
            TaskNode execNode1 = execParamInHashMap.get(id);
            if (execNode1 != null) {
                JSONObject tool = new JSONObject();
                tool.put("type", "function");
                JSONObject function = new JSONObject();
                function.put("name", execNode1.getNodeName());
                function.put("description", execNode1.getNodeDesc());
                JSONObject parameters = new JSONObject();
                // 输入参数
                parameters.put("type", "object");
                JSONArray properties = new JSONArray();
                JSONArray required = new JSONArray();
                List<TaskNodeParamIn> taskNodeParamInList = execNode1.getTaskNodeParamInList();
                for (TaskNodeParamIn taskNodeParamIn : taskNodeParamInList) {
                    String paramCode = taskNodeParamIn.getParamCode();
                    DataTypeEnum dateType = taskNodeParamIn.getDateType();
                    String paramDesc = taskNodeParamIn.getParamDesc();
                    Boolean needValue = taskNodeParamIn.getNeedValue();
                    if (needValue) {
                        required.add(paramCode);
                    }
                    JSONObject property = new JSONObject();
                    JSONObject propertyValue = new JSONObject();
                    propertyValue.put("type", getToolsDataType(dateType));
                    propertyValue.put("description", paramDesc);
                    property.put(paramCode, propertyValue);
                    properties.add(property);
                }
                parameters.put("required", required);
                parameters.put("properties", properties);
                function.put("parameters", parameters);
                tool.put("function", function);
                tools.add(tool);
            }
        }
        return tools;
    }

    private String getToolsDataType(DataTypeEnum dateType) {
        switch (dateType) {
            case NUMBER:
                return "integer";
            case STRING:
            case TXT:
                return "string";
            case BOOLEAN:
                return "boolean";
            case MAP:
                return "object";
            case LIST:
                return "array";
            default:
                return "string";
        }
    }

    @Override
    public List<TaskNode> fitterNextPublishNode(List<TaskNode> nextNodeList) {
        List<TaskNodeRelation> taskNodeRelationList = DataBus.getTaskNodeRelationList(getApiId());
        TaskNodeRelation relation = taskNodeRelationList.stream().filter(item -> {
            return item.getRelationType() == 0 && item.getNodeFromId().equals(getExecNode().getUuid());
        }).findFirst().orElse(null);
        List<TaskNode> nextNodes = new ArrayList<>();
        if (relation != null) {
            String nextNodeId = relation.getNodeToId();
            for (TaskNode taskNode : nextNodeList) {
                if (nextNodeId.equals(taskNode.getUuid())) {
                    nextNodes.add(taskNode);
                }
            }
        }
        return nextNodes;
    }

    @Override
    public String getTaskName() {
        return "ai对话+工具";
    }

    @Override
    public String getTaskDesc() {
        return "  本组件有一个booleanCheck输入参数，数据类型是对象，可以是任意类型数据，如果是字符串，则判断长度是否大于0，如果是数字则判断是否大于0，如果是布尔值则直接判断。\n" +
                "                如果判断的结果是true，则执行下一节点关系类型是3的节点，如果判断的结果是false则执行下一节点关系类型是4的节点。";

    }

    @Override
    public String getTaskSvgIcon() {
        return "<svg t=\"1727020682272\" class=\"icon\" viewBox=\"0 0 1024 1024\" version=\"1.1\" xmlns=\"http://www.w3.org/2000/svg\" p-id=\"21401\" width=\"32\" height=\"32\"><path d=\"M752.355556 259.271111H285.866667c-12.8 0-21.191111 8.391111-21.191111 21.191111v466.488889c0 12.8 8.391111 21.191111 21.191111 21.191111h466.488889c12.8 0 21.191111-8.391111 21.191111-21.191111v-466.488889c0-12.8-8.391111-21.191111-21.191111-21.191111z m-427.804445 124.017778l1.137778-1.137778a23.182222 23.182222 0 0 1 32.853333 0l46.791111 46.791111 104.248889-104.248889c9.528889-9.528889 24.462222-9.528889 33.991111 0 9.528889 9.102222 9.528889 24.462222 0 33.706667l-120.604444 121.031111-0.142222 0.142222-0.284445 0.284445-0.711111 0.711111c-9.244444 8.817778-23.893333 8.675556-32.853333-0.426667l-64.284445-64a23.04 23.04 0 0 1-0.142222-32.853333z m27.448889 297.244444c-9.528889-9.528889-9.528889-24.462222 0-33.991111l299.804444-299.804444c9.528889-9.528889 24.462222-9.528889 33.991112 0 9.528889 9.528889 9.528889 24.888889 0 33.991111L385.991111 680.533333c-9.528889 9.528889-24.462222 9.528889-33.991111 0z m343.751111-22.328889c9.528889 9.528889 9.528889 24.462222 0 33.991112-9.528889 9.528889-24.462222 9.528889-33.991111 0l-29.297778-29.297778-30.72 30.72c-9.528889 9.528889-24.462222 9.528889-33.991111 0-9.528889-9.528889-9.528889-24.462222 0-33.991111l30.72-30.72-32.142222-32.142223c-9.528889-9.528889-9.528889-24.462222 0-33.991111 9.528889-9.528889 24.462222-9.528889 33.991111 0l32.142222 32.142223 30.72-30.72c9.528889-9.528889 24.462222-9.528889 33.991111 0 9.102222 9.102222 9.102222 24.462222 0 33.991111l-30.72 30.72 29.297778 29.297777zM512 0C229.262222 0 0 229.262222 0 512s229.262222 512 512 512 512-229.262222 512-512S794.737778 0 512 0z m303.928889 747.093333c0 33.991111-29.582222 63.573333-63.573333 63.573334H285.866667c-33.991111 0-63.573333-29.582222-63.573334-63.573334v-466.488889c0-33.991111 29.582222-63.573333 63.573334-63.573333h466.488889c33.991111 0 63.573333 29.582222 63.573333 63.573333v466.488889z\" fill=\"#3181FF\" p-id=\"21402\"></path></svg>";
    }

    @Override
    public List<NodeParamIn> getPropertyParamsIns() {
        return paramsIns;
    }

    @Override
    public List<NodeParamOut> getPropertyParamsOuts() {
        return paramsOuts;
    }
}
