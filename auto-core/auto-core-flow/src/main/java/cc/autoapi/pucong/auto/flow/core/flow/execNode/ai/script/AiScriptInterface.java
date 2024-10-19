package cc.autoapi.pucong.auto.flow.core.flow.execNode.ai.script;


import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.node.AiNodeScriptParamIn;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.node.AiNodeScriptParamOut;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.ai.send.AbstractAiSendSendTool;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.streamBus.IStreamSubscriber;

import java.util.List;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-10-14 08:55
 **/
public interface AiScriptInterface {


    void initAiTool(AbstractAiSendSendTool aiSendSendTool);

    /**
     * 发送消息
     *
     * @param nodeName
     * @param desc
     * @param nodeType
     * @return
     */
    String getScript(String nodeName, String desc, List<AiNodeScriptParamIn> ins, List<AiNodeScriptParamOut> outs, String nodeType);

    /**
     * 发送流式消息
     *
     * @param nodeName
     * @param desc
     * @param nodeType
     * @return
     */
    IStreamSubscriber getScriptStream(String nodeName, String desc, List<AiNodeScriptParamIn> ins, List<AiNodeScriptParamOut> outs, String nodeType);

}
