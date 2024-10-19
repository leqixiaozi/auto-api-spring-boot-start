package com.collapse.union.gitee.auto.provider.node.entity.vo;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.NodeTypeEnum;
import com.collapse.union.gitee.auto.core.root.selfenum.CommonBoolenEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-05-31
*/
@Data
@Schema(name = "节点 tree vo")
public class NodeTreeVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="主键")
    private String uuid;

    @SchemaProperty(name ="节点名称")
    private String nodeName;

    @SchemaProperty(name ="节点code")
    private String nodeCode;

    @SchemaProperty(name ="父id")
    private String parentId;

    @SchemaProperty(name ="图标id")
    private String nodeIcoId;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;

    @SchemaProperty(name = "类型 0分类 1节点")
    private Integer treeType;

    @SchemaProperty(name ="是否启用 1启用 0未启用")
    private CommonBoolenEnum whetherEnable;
}
