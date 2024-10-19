package com.collapse.union.gitee.auto.core.flow.execNode.exec.publish;

import com.collapse.union.gitee.auto.core.flow.execNode.entity.log.LogNodeHandlerMsgDto;
import com.collapse.union.gitee.auto.core.flow.execNode.eventBus.IPublisher;
import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.MsgTypeEnum;

/**
 * api 处理器
 */
public class ProcessExecLogPublish implements IPublisher<LogNodeHandlerMsgDto> {

    @Override
    public String getMessageType() {
        return MsgTypeEnum.LOG_MSG.getType();
    }

    @Override
    public void publishMessage(LogNodeHandlerMsgDto message) {
        IPublisher.super.publishMessage(message);
    }

    @Override
    public void publicMessageByAsync(LogNodeHandlerMsgDto message) {
        IPublisher.super.publicMessageByAsync(message);
    }
}
