package com.collapse.union.gitee.auto.provider.api.entity.qo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api参数信息 qo
 * @create 2024-09-24
 */
@Data
public class ApiParamsQo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String apiId;

    private Integer paramType;
}
