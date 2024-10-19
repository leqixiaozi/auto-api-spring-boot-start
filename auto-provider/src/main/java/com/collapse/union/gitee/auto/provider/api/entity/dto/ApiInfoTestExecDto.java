package com.collapse.union.gitee.auto.provider.api.entity.dto;

import com.alibaba.fastjson2.JSONObject;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 接口信息 updateDto
 * @create 2024-09-24
 */
@Data
public class ApiInfoTestExecDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private JSONObject params;
}
