package cc.autoapi.pucong.auto.flow.core.flow.execNode.exec.publish;

import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.api.ApiHandlerMsgDto;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.eventBus.IPublisher;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.MsgTypeEnum;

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
