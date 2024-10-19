package com.collapse.union.gitee.auto.provider.node.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-05-31
 */
@Data
@Schema(name = "节点信息 测试执行 Dto")
public class NodeExeTestVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Boolean status;

    private Long time;

    private Object jsonData;

}
