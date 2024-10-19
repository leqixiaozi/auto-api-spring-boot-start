package com.collapse.union.gitee.auto.provider.log.entity.qo;


import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api实例节点关系 qo
 * @create 2024-10-07
 */
@Data

public class ApiInstanceNodeRelationQo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String uuid;

    
    private String apiId;

    
    private String apiNodeId;

    
    private String apiInstanceId;

    
    private String nodeFromId;

    
    private String nodeToId;

}
