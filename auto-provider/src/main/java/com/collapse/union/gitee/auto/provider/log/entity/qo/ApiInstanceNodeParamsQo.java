package com.collapse.union.gitee.auto.provider.log.entity.qo;


import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api实例 节点参数信息 qo
 * @create 2024-10-07
 */
@Data

public class ApiInstanceNodeParamsQo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String uuid;

    
    private String apiId;

    
    private String apiNodeId;

    
    private String apiInstanceId;

    
    private String paramCode;

    
    private String paramValue;

    
    private Integer returnValue;

    
    private Integer dateType;

    
    private Integer paramType;

    
    private Integer needValue;

    
    private String paramDesc;

}
