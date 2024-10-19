package com.collapse.union.gitee.auto.core.flow.execNode.task.extend;


import com.collapse.union.gitee.auto.core.flow.execNode.task.AbstractTask;

/**
 * 扩展的自定义组件，需要基础此类
 */
public abstract class AbstractExtendTask extends AbstractTask {
    @Override
    public String getTaskClassId() {
        return "3";
    }
}
