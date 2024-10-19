package com.collapse.union.gitee.auto.provider.properties.entity.qo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 全局参数信息 qo
 * @create 2024-10-06
 */
@Data
public class PropertiesInfoQo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String groupId;

    private String propertiesCode;
}
