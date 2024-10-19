package com.collapse.union.gitee.auto.core.flow.execNode.streamBus;


/**
 * 消息执行
 */

@FunctionalInterface
public interface IStreamServiceEmitter {

    void run(String message);
}
