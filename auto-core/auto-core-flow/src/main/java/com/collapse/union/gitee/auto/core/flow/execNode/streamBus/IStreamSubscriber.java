package com.collapse.union.gitee.auto.core.flow.execNode.streamBus;

/**
 * 订阅者
 */
public interface IStreamSubscriber {
    void update(String message);

    void emitter(IStreamServiceEmitter IStreamServiceEmitter, IStreamServiceComplate iStreamServiceComplate);

    void runComplete();
}