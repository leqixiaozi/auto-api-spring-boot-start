package cc.autoapi.pucong.auto.flow.core.flow.execNode.exec;


import cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.task.ApiExecResult;

import java.util.concurrent.Future;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-09-25 15:37
 **/
public interface ProcessExecInterface {
    /**
     * 执行，阻塞
     *
     * @return
     * @throws Exception
     */
    ApiExecResult start() throws Exception;


    Future<ApiExecResult> startFuture();
}
