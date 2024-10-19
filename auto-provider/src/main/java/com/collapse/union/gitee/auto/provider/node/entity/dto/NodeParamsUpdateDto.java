package com.collapse.union.gitee.auto.provider.node.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点参数信息 updateDto
 * @create 2024-09-23
 */
@Data
@Schema(name = "节点参数信息 修改 Dto")
public class NodeParamsUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    @SchemaProperty(name = "节点 id")
    private String nodeId;

    @NotBlank
    @SchemaProperty(name = "参数编码")
    private String paramCode;

    @NotBlank
    @SchemaProperty(name = "类型 0输入参数 1输出参数")
    private Integer paramType;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;

    @NotBlank
    @SchemaProperty(name = "数据类型")
    private Integer dateType;

    @NotBlank
    @SchemaProperty(name = "是否必填")
    private Integer needValue;

    @SchemaProperty(name = "节点描述")
    private String paramDesc;

}
