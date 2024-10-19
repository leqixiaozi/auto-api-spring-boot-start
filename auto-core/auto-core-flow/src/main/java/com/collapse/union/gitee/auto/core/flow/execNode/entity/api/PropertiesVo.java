package com.collapse.union.gitee.auto.core.flow.execNode.entity.api;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 全局参数信息 vo
 * @create 2024-10-06
 */
@Data
public class PropertiesVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String propertiesCode;

    /**
     * 属性类型 0数字 1字符串 2布尔 3时间
     */
    private Integer propertiesType;

    private String propertiesValue;
}
