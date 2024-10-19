package com.collapse.union.gitee.auto.provider.node.entity.dto;

import com.collapse.union.gitee.auto.provider.node.entity.vo.NodeParamsJsTestVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-05-31
 */
@Data
@Schema(name = "节点信息 测试执行js Dto")
public class NodeExeJsTestDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String nodeScript;

    private List<NodeParamsJsTestVo> paramsTestVos;

}
