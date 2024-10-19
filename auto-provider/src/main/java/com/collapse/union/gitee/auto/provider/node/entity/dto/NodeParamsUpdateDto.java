package com.collapse.union.gitee.auto.provider.node.entity.dto;


import lombok.Data;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点参数信息 updateDto
 * @create 2024-09-23
 */
@Data

public class NodeParamsUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    
    private String nodeId;

    @NotBlank
    
    private String paramCode;

    @NotBlank
    
    private Integer paramType;

    
    private Integer sortIndex;

    @NotBlank
    
    private Integer dateType;

    @NotBlank
    
    private Integer needValue;

    
    private String paramDesc;

}
