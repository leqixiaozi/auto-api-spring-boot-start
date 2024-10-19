package com.collapse.union.gitee.auto.provider.node.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点信息 updateDto
 * @create 2024-09-23
 */
@Data
@Schema(name = "节点信息 修改icon Dto")
public class NodeInfoUpdateIconDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "图标id")
    private String nodeIcoId;

}
