package com.collapse.union.gitee.auto.provider.node.entity.qo;


import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 节点信息 qo
 * @create 2024-09-23
 */
@Data

public class NodeInfoQo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String nodeName;

    
    private String groupId;

    
    private Integer whetherEnable;

}
