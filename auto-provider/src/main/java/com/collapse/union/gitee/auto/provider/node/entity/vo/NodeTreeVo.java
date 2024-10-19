package com.collapse.union.gitee.auto.provider.node.entity.vo;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.NodeTypeEnum;
import com.collapse.union.gitee.auto.core.root.selfenum.CommonBoolenEnum;

import lombok.Data;

import java.io.Serializable;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-05-31
*/
@Data

public class NodeTreeVo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String uuid;

    
    private String nodeName;

    
    private String nodeCode;

    
    private String parentId;

    
    private String nodeIcoId;

    
    private Integer sortIndex;

    
    private Integer treeType;

    
    private CommonBoolenEnum whetherEnable;
}
