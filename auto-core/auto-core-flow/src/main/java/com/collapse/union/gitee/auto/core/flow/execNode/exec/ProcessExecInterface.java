package com.collapse.union.gitee.auto.core.flow.execNode.exec;


import com.collapse.union.gitee.auto.core.flow.execNode.entity.task.ApiExecResult;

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
