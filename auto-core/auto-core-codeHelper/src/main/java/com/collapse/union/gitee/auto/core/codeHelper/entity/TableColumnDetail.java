package com.collapse.union.gitee.auto.core.codeHelper.entity;


import lombok.Data;

import java.io.Serializable;

/**
 * @author pcuong
 */
@Data
public class TableColumnDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 名称 **/
    private String name;

    /** 父级编码 **/
    private String parentCode;

    /** 编码 **/
    private String code;

    /** 中文值 **/
    private String value;

    /** 排序号 **/
    private Integer index;

    /** 描述 **/
    private String description;
}
