package com.collapse.union.gitee.auto.core.flow.execNode.exec.publish;

import com.collapse.union.gitee.auto.core.flow.execNode.entity.api.ApiHandlerMsgDto;
import com.collapse.union.gitee.auto.core.flow.execNode.eventBus.IPublisher;
import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.MsgTypeEnum;

/**
 * api 处理器
 */
public class ProcessExecApiPublish implements IPublisher<ApiHandlerMsgDto> {

    @Override
    public String getMessageType() {
        return MsgTypeEnum.API_MSG.getType();
    }

    @Override
    public void publishMessage(ApiHandlerMsgDto message) {
        IPublisher.super.publishMessage(message);
    }

    @Override
    public void publicMessageByAsync(ApiHandlerMsgDto message) {
        IPublisher.super.publicMessageByAsync(message);
    }
}
