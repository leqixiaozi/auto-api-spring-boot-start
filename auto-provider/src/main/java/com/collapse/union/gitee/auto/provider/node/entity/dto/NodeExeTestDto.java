package com.collapse.union.gitee.auto.provider.node.entity.dto;

import com.collapse.union.gitee.auto.provider.node.entity.vo.NodeParamsTestVo;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.List;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-05-31
*/
@Data

public class NodeExeTestDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String nodeScript;

    private List<NodeParamsTestVo> paramsTestVos;

}
