package com.collapse.union.gitee.auto.provider.group.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-05-31
 */
@Data
public class GroupInfoSelectDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    /**
     * 类型 0节点 1api接口 3全局参数
     */
    private Integer groupType;
}
