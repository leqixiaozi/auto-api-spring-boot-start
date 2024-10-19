package cc.autoapi.pucong.auto.flow.core.flow.execNode.task.extend;


import com.alibaba.fastjson2.JSONObject;

/**
 * 扩展的自定义组件，需要基础此类
 */
public abstract class AbstractScriptTask {
    /**
     * 执行
     *
     * @return
     */
    public abstract JSONObject handle(JSONObject json);
}
