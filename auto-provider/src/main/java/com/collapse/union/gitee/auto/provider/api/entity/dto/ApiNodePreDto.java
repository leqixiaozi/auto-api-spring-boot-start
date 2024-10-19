package com.collapse.union.gitee.auto.provider.api.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 组件脚本 查询前置节点 dto
 *
 * @author pucong
 * @description 接口信息 addDto
 * @create 2024-09-24
 */
@Data
public class ApiNodePreDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String apiJson;

    @NotBlank
    private String nodeId;
}
