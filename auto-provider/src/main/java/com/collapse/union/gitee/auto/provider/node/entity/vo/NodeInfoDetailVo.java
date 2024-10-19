package com.collapse.union.gitee.auto.provider.node.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 节点信息 vo
 * @create 2024-09-23
 */
@Data
@Schema(name = "节点信息 详情 vo")
public class NodeInfoDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "主键")
    private String uuid;

    @SchemaProperty(name = "节点名称")
    private String nodeName;

    @SchemaProperty(name = "节点编码")
    private String nodeCode;

    @SchemaProperty(name = "图标id")
    private String nodeIcoId;

    @SchemaProperty(name = "分组id")
    private String groupId;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;

    @SchemaProperty(name = "类型 0http 1提示词 2ai对话")
    private Integer nodeType;

    @SchemaProperty(name = "语言类型 0js 1java 2python")
    private Integer languageType;

    @SchemaProperty(name = "节点源码")
    private String nodeScript;

    @SchemaProperty(name = "节点描述")
    private String nodeDesc;

    @SchemaProperty(name = "创建人名称")
    private String createByName;

    @SchemaProperty(name = "创建时间")
    private Date createTime;

    @SchemaProperty(name = "是否启用 1启用 0未启用")
    private Integer whetherEnable;

}
