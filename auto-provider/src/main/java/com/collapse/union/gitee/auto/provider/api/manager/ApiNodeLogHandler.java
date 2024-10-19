package com.collapse.union.gitee.auto.provider.api.manager;


import com.collapse.union.gitee.auto.core.flow.execNode.entity.log.LogNodeHandlerMsgDto;
import com.collapse.union.gitee.auto.core.flow.execNode.eventBus.ISubscriberAbstract;
import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.LogLevelTypeEnum;
import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.MsgTypeEnum;
import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.RunStatusEnum;
import com.collapse.union.gitee.auto.core.root.utils.ThreadPoolUtils;
import com.collapse.union.gitee.auto.persistence.repository.log.ApiInstanceNodeService;
import com.collapse.union.gitee.auto.provider.log.manager.LogManager;
import jakarta.annotation.Resource;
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
            }
        }
        LogLevelTypeEnum logLevel = message.getLogLevel();
        if (logLevel != null) {
            // 插入执行日志
            logManager.appendLog(logLevel, message.getInstanceId(), message.getNodeId(), message.getLogContent());
        }
    }
}
