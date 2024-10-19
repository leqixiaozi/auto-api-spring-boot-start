package com.collapse.union.gitee.auto.provider.node.entity.qo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点参数信息 qo
 * @create 2024-09-23
 */
@Data
public class NodeParamsQo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nodeId;

    private String paramCode;

    private Integer paramType;
}
