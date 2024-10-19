package com.collapse.union.gitee.auto.core.flow.execNode.streamBus;

public interface IStreamPublisher {


    /**
     * 触发消息
     */
    void send(String msg);

    /**
     * 完成
     */
    void complete();
}
