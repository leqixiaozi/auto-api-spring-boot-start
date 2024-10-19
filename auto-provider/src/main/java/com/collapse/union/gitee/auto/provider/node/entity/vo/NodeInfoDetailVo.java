package com.collapse.union.gitee.auto.provider.node.entity.vo;


import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 节点信息 vo
 * @create 2024-09-23
 */
@Data

public class NodeInfoDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String uuid;

    
    private String nodeName;

    
    private String nodeCode;

    
    private String nodeIcoId;

    
    private String groupId;

    
    private Integer sortIndex;

    
    private Integer nodeType;

    
    private Integer languageType;

    
    private String nodeScript;

    
    private String nodeDesc;

    
    private String createByName;

    
    private Date createTime;

    
    private Integer whetherEnable;

}
