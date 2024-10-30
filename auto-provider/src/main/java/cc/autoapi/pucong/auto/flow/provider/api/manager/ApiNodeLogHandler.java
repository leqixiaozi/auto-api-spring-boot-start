package cc.autoapi.pucong.auto.flow.provider.api.manager;


import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.log.LogNodeHandlerMsgDto;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.eventBus.ISubscriberAbstract;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.LogLevelTypeEnum;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.MsgTypeEnum;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.RunStatusEnum;
import cc.autoapi.pucong.auto.flow.core.root.utils.ThreadPoolUtils;
import cc.autoapi.pucong.auto.flow.persistence.repository.log.ApiInstanceNodeService;
import cc.autoapi.pucong.auto.flow.provider.log.manager.LogManager;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-10-08 09:31
 **/
@Service
public class ApiNodeLogHandler extends ISubscriberAbstract<LogNodeHandlerMsgDto> {

    @Resource
    private ApiInstanceNodeService apiInstanceNodeService;

    @Resource
    private LogManager logManager;

    @Override
    public String getMessageType() {
        return MsgTypeEnum.LOG_MSG.getType();
    }

    @Override
    public void receiveMessage(LogNodeHandlerMsgDto message) {
        RunStatusEnum runStatus = message.getRunStatus();
        ThreadPoolUtils.executor(() -> {
            apiInstanceNodeService.updateNodeStatus(message.getApiId(), message.getInstanceId(), message.getNodeId(), runStatus, message.getCreateTime());
        });
        if (runStatus != null) {
            if (runStatus == RunStatusEnum.执行中) {
                logManager.appendLog(LogLevelTypeEnum.INFO, message.getInstanceId(), message.getNodeId(), "开始执行");
            } else if (runStatus == RunStatusEnum.执行成功) {
                logManager.appendLog(LogLevelTypeEnum.INFO, message.getInstanceId(), message.getNodeId(), "执行成功");
            } else if (runStatus == RunStatusEnum.执行失败) {
                logManager.appendLog(LogLevelTypeEnum.INFO, message.getInstanceId(), message.getNodeId(), "执行失败");
            } else if (runStatus == RunStatusEnum.已跳过) {
                logManager.appendLog(LogLevelTypeEnum.INFO, message.getInstanceId(), message.getNodeId(), "跳过执行");
            }
        }
        LogLevelTypeEnum logLevel = message.getLogLevel();
        if (logLevel != null) {
            // 插入执行日志
            logManager.appendLog(logLevel, message.getInstanceId(), message.getNodeId(), message.getLogContent());
        }
    }
}
