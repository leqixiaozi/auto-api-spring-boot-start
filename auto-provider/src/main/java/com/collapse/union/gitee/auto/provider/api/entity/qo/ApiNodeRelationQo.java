package com.collapse.union.gitee.auto.provider.api.entity.qo;

import lombok.Data;

import java.io.Serializable;

/**
 * api节点关系 查询 qo
 * @author pucong
 * @description api节点关系 qo
 * @create 2024-09-24
 */
@Data
public class ApiNodeRelationQo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String apiId;
    /**
     * 关系类型 0一般执行关系 2true执行关系 3false执行关系
     */
    private Integer relationType;

    private String nodeFromId;

    private String nodeToId;

}
