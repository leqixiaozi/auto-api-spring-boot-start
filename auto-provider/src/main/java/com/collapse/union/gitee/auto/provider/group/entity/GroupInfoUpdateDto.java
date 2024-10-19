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
public class GroupInfoUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String name;

    @NotNull
    private Integer sortIndex;
}
