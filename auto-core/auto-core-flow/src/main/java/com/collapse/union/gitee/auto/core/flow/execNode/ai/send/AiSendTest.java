package com.collapse.union.gitee.auto.core.flow.execNode.ai.send;


import com.collapse.union.gitee.auto.core.flow.execNode.ai.send.handler.QianfanTinyAiHandlerSend;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-10-14 09:48
 **/
public class AiSendTest {
    public static void main(String[] args) {
        QianfanTinyAiHandlerSend qianfanTinyAiHandler = new QianfanTinyAiHandlerSend("FFMY1j0ff7mpbAfY0eEb6oi9", "CIpfm2MULlhGL7QA7GCdt8OxXSFbPRCg");
        String s = qianfanTinyAiHandler.sendToAi("给我推荐一些重庆的自驾游路线");
        System.out.println(s);
    }

}
