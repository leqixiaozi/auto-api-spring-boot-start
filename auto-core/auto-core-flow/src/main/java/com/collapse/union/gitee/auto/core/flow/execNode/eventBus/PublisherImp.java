package com.collapse.union.gitee.auto.core.flow.execNode.eventBus;


/**
 * 发布者实现类
 *
 * @author zeng wenbin
 * @date Created in 2019/8/12
 */
public class PublisherImp implements IPublisher {
    /**
     * 消息类型
     */
    private String messageType;

    public PublisherImp(String messageType) {
        this.messageType = messageType;
    }

    @Override
    public String getMessageType() {
        return messageType;
    }
}
