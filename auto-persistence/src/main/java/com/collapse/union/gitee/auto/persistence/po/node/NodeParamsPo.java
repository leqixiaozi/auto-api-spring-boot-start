package com.collapse.union.gitee.auto.persistence.po.node;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点参数信息 po
 * @create 2024-09-23
 */
@Data
public class NodeParamsPo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String uuid;

    /**
     * 节点 id
     */
    private String nodeId;

    /**
     * 参数编码
     */
    private String paramCode;

    /**
     * 类型 0输入参数 1输出参数
     */
    private Integer paramType;

    /**
     * 数据类型
     */
    private Integer dateType;

    /**
     * 是否必填
     */
    private Integer needValue;

    /**
     * 节点描述
     */
    private String paramDesc;

}
