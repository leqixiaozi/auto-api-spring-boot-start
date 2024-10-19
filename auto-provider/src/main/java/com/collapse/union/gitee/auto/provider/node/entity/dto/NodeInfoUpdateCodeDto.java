package com.collapse.union.gitee.auto.provider.node.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点信息 updateDto
 * @create 2024-09-23
 */
@Data
@Schema(name = "节点信息 修改脚本 Dto")
public class NodeInfoUpdateCodeDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "脚本内容")
    private String nodeScript;

}
