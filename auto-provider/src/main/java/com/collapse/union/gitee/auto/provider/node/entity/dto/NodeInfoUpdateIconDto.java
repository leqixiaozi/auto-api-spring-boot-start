package com.collapse.union.gitee.auto.provider.node.entity.dto;


import lombok.Data;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.io.Serializable;

/**
 * @author pucong
 * @description 节点信息 updateDto
 * @create 2024-09-23
 */
@Data

public class NodeInfoUpdateIconDto implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String nodeIcoId;

}
