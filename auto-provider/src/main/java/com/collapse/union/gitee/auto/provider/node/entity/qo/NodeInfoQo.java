package com.collapse.union.gitee.auto.provider.node.entity.qo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 节点信息 qo
 * @create 2024-09-23
 */
@Data
@Schema(name = "节点信息 查询 qo")
public class NodeInfoQo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "节点名称")
    private String nodeName;

    @SchemaProperty(name = "分组id")
    private String groupId;

    @SchemaProperty(name = "是否启用 1启用 0未启用")
    private Integer whetherEnable;

}
