package com.collapse.union.gitee.auto.provider.api.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 接口信息 addDto
 * @create 2024-09-24
 */
@Data
public class ApiInfoAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String apiName;

    @NotBlank
    private String groupId;

}
