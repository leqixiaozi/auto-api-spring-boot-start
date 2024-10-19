package com.collapse.union.gitee.auto.core.flow.execNode.eventBus.test;


import com.collapse.union.gitee.auto.core.flow.execNode.eventBus.ISubscriber;

/**
 * 订阅者实现类
 *
 * @author zeng wenbin
 * @date Created in 2019/8/12
 */
public class SubscriberImp implements ISubscriber {

    private String messageType;

    public SubscriberImp(String messageType) {
        this.messageType = messageType;
    }

    @Override
    public String getMessageType() {
        return messageType;
    }

    @Override
    public void receiveMessage(Object message) {
        //此处做一些计算,增加订阅者处理消息耗时
        for (int i = 0; i < 1000; i++) {
            for (int j = 0; j < 1000; j++) {
                int i1 = i + j;
            }
        }
        System.out.println("消息类型："+this.messageType+"  消息："+message.toString() + ",线程名称：" + Thread.currentThread().getName());
    }
}
