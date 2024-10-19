package cc.autoapi.pucong.auto.flow.provider.node.entity.vo;

import cc.autoapi.pucong.auto.flow.core.root.selfenum.CommonBoolenEnum;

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
