package com.collapse.union.gitee.auto.provider.log.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api实例节点关系 addDto
 * @create 2024-10-07
 */
@Data
@Schema(name = "api实例节点关系 新增 dto")
public class ApiInstanceNodeRelationAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "主键")
    private String uuid;

    @SchemaProperty(name = "api id")
    private String apiId;

    @SchemaProperty(name = "api的节点 id")
    private String apiNodeId;

    @SchemaProperty(name = "api 实例 id")
    private String apiInstanceId;

    @SchemaProperty(name = "源节点参数id")
    private String nodeFromId;

    @SchemaProperty(name = "目标节点参数id")
    private String nodeToId;

}
