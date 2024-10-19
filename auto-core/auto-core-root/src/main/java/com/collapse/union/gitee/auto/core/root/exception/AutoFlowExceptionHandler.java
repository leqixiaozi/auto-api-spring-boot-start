package com.collapse.union.gitee.auto.core.root.exception;

import com.collapse.union.gitee.auto.core.root.utils.Res;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 接口异常处理器
 *
 * @author pucong
 */
public interface AutoFlowExceptionHandler {

    Logger logger = LoggerFactory.getLogger(AutoFlowExceptionHandler.class);

    /**
     * 接口异常处理
     *
     * @param e 异常对象
     * @return 返回json对象
     */
    @ExceptionHandler(Exception.class)
    @ResponseBody
    default Object exceptionHandler(Exception e) {
        logger.error("api调用接口出错", e);
        return Res.error(e.getMessage());
    }

    /**
     * 接口异常处理
     *
     * @param e 异常对象
     * @return 返回json对象
     */
    @ExceptionHandler(AutoFlowException.class)
    @ResponseBody
    default Object exceptionHandler(AutoFlowException e) {
        return Res.error(e.getMessage());
    }
}