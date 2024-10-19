package com.collapse.union.gitee.auto.provider.node.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点参数信息 vo
 * @create 2024-09-23
 */
@Data
@Schema(name = "节点参数信息vo")
public class NodeParamsVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "主键")
    private String uuid;

    @SchemaProperty(name = "节点 id")
    private String nodeId;

    @SchemaProperty(name = "参数编码")
    private String paramCode;

    @SchemaProperty(name = "类型 0输入参数 1输出参数")
    private Integer paramType;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;

    @SchemaProperty(name = "数据类型")
    private Integer dateType;

    @SchemaProperty(name = "是否必填")
    private Integer needValue;

    @SchemaProperty(name = "节点描述")
    private String paramDesc;

}
