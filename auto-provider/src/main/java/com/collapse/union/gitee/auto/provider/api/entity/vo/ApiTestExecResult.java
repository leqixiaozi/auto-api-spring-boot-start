package com.collapse.union.gitee.auto.provider.api.entity.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
public class ApiTestExecResult implements Serializable {

    private static final long serialVersionUID = 1L;

    private String errorLog;

    private Object data;

    /**
     * 耗时
     */
    private Long time;

    private Boolean runSuccess;
}
