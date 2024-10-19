package com.collapse.union.gitee.auto.provider.properties.entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 全局参数信息 updateDto
 * @create 2024-10-06
 */
@Data
public class PropertiesInfoUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String groupId;

    @NotBlank
    private String propertiesCode;

    @NotNull
    private Integer propertiesType;

    @NotBlank
    private String propertiesValue;

    private String propertiesDesc;

}
