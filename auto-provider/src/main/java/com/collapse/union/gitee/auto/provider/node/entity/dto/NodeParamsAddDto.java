package com.collapse.union.gitee.auto.provider.node.entity.dto;

import lombok.Data;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点参数信息 addDto
 * @create 2024-09-23
 */
@Data
public class NodeParamsAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String nodeId;

    @NotBlank
    private String paramCode;

    /**
     * 类型 0输入参数 1输出参数
     */
    @NotBlank
    private Integer paramType;

    @NotBlank
    private Integer dateType;

    @NotBlank
    private Integer needValue;

    private String paramDesc;

}
