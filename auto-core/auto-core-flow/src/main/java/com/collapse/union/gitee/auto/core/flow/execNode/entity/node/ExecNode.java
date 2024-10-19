package com.collapse.union.gitee.auto.core.flow.execNode.entity.node;

import com.collapse.union.gitee.auto.core.flow.execNode.entity.task.NodeExecResult;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author pucong
 * @description 执行node信息
 * @create 2024-09-24
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class ExecNode implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String nodeName;
    /**
     * 节点标签
     */
    private String nodeTag;

    private String nodeType;

    /**
     * 节点脚本
     */
    private String nodeScript;

    private List<ExecParamIn> paramInList;

    private List<ExecParamOut> paramOutList;

    private NodeExecResult nodeExecResult;

    public ExecNode(ExecNode execNode) {
        this.uuid = execNode.getUuid();
        this.nodeName = execNode.getNodeName();
        this.nodeTag = execNode.getNodeTag();
        this.nodeType = execNode.getNodeType();
        if (execNode.getParamInList() != null) {
            this.paramInList = new ArrayList<>(execNode.getParamInList());
        }
        if (execNode.getParamOutList() != null) {
            this.paramOutList = new ArrayList<>(execNode.getParamOutList());
        }
    }

    public ExecNode(TaskNode taskNode) {
        this.uuid = taskNode.getUuid();
        this.nodeName = taskNode.getNodeName();
        this.nodeTag = taskNode.getNodeTag();
        this.nodeType = taskNode.getNodeType();
        this.nodeScript = taskNode.getNodeScript();
        if (taskNode.getTaskNodeParamInList() != null) {
            List<TaskNodeParamIn> taskNodeParamInList1 = taskNode.getTaskNodeParamInList();
            List<ExecParamIn> results = new ArrayList<>();
            for (TaskNodeParamIn taskNodeParamIn : taskNodeParamInList1) {
                results.add(new ExecParamIn(taskNodeParamIn));
            }
            this.paramInList = results;
        }
        if (taskNode.getTaskNodeParamOutList() != null) {
            List<TaskNodeParamOut> taskNodeParamOuts = taskNode.getTaskNodeParamOutList();
            List<ExecParamOut> results = new ArrayList<>();
            for (TaskNodeParamOut taskNodeParamOut : taskNodeParamOuts) {
                results.add(new ExecParamOut(taskNodeParamOut));
            }
            this.paramOutList = results;
        }
    }

    public Object getParamOutValue(String paramCode) {
        ExecParamOut execParamOut = paramOutList.stream().filter(paramOut -> paramCode.equals(paramOut.getParamCode())).findFirst().orElse(null);
        if (execParamOut != null) {
            return execParamOut.getDateValue();
        }
        return null;
    }
    public Object getParamInValue(String paramCode) {
        ExecParamIn execParamIn = paramInList.stream().filter(paramOut -> paramCode.equals(paramOut.getParamCode())).findFirst().orElse(null);
        if (execParamIn != null) {
            return execParamIn.getDateValue();
        }
        return null;
    }
}
