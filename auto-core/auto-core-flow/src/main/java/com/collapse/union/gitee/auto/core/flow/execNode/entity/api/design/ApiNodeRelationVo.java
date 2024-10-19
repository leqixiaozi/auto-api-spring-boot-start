package com.collapse.union.gitee.auto.core.flow.execNode.entity.api.design;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api节点关系 vo
 * @create 2024-09-24
 */
@Data
public class ApiNodeRelationVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 关系类型 0一般执行关系 2工具执行关系 3true执行关系 4false执行关系
     */
    private Integer relationType;

    /**
     * 源节点id
     */
    private String nodeFromId;

    /**
     * 目标节点id
     */
    private String nodeToId;

}
