package com.collapse.union.gitee.auto.provider.node.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 节点信息 updateDto
 * @create 2024-09-23
 */
@Data
@Schema(name = "节点信息 修改 Dto")
public class NodeInfoUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    @SchemaProperty(name = "节点名称")
    private String nodeName;

    @NotBlank
    @SchemaProperty(name = "节点编码")
    private String nodeCode;

    @NotBlank
    @SchemaProperty(name = "分组id")
    private String groupId;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;

    @SchemaProperty(name = "语言类型 0js 1java 2python")
    private Integer languageType;

    @SchemaProperty(name = "节点描述")
    private String nodeDesc;

    @SchemaProperty(name = "节点源码")
    private String nodeScript;

}
