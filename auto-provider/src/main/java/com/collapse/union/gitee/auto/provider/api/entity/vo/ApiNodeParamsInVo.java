package com.collapse.union.gitee.auto.provider.api.entity.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api节点参数信息 vo
 * @create 2024-09-24
 */
@Data
public class ApiNodeParamsInVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String paramCode;
    /**
     * 数据类型 0数字 1字符串 2布尔 3时间
     */
    private Integer dateType;
    /**
     * 默认值
     */
    private Object defaultValue;
    /**
     * 是否必填
     */
    private Boolean needValue;

    private String desc;

}
