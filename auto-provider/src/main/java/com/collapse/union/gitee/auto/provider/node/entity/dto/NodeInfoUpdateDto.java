package com.collapse.union.gitee.auto.provider.node.entity.dto;


import lombok.Data;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 节点信息 updateDto
 * @create 2024-09-23
 */
@Data

public class NodeInfoUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    
    private String nodeName;

    @NotBlank
    
    private String nodeCode;

    @NotBlank
    
    private String groupId;

    
    private Integer sortIndex;

    
    private Integer languageType;

    
    private String nodeDesc;

    
    private String nodeScript;

}
