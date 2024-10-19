package com.collapse.union.gitee.auto.provider.group.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-05-31
 */
@Data
public class GroupInfoInsertDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String name;
    /**
     * 类型 0节点 1api接口 3全局参数
     */
    @NotNull
    private Integer groupType;

    @NotNull
    private Integer sortIndex;
}
