package com.collapse.union.gitee.auto.provider.node.entity.vo;


import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点参数信息 vo
 * @create 2024-09-23
 */
@Data

public class NodeParamsVo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String uuid;

    
    private String nodeId;

    
    private String paramCode;

    
    private Integer paramType;

    
    private Integer sortIndex;

    
    private Integer dateType;

    
    private Integer needValue;

    
    private String paramDesc;

}
