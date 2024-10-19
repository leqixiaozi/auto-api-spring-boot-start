package cc.autoapi.pucong.auto.flow.core.flow.execNode.task.extend;


import cc.autoapi.pucong.auto.flow.core.flow.execNode.task.AbstractTask;

/**
 * 扩展的自定义组件，需要基础此类
 */
public abstract class AbstractExtendTask extends AbstractTask {
    @Override
    public String getTaskClassId() {
        return "3";
    }
}
