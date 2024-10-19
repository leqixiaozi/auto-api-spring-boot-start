package com.collapse.union.gitee.auto.provider.node.entity.vo;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.DataTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-06-09
 */
@Data
@Schema(name = "节点参数 js 测试信息vo")
public class NodeParamsJsTestVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="名称")
    private String paramName;

    @SchemaProperty(name ="值")
    private String paramValue;

    @SchemaProperty(name = "数据类型")
    private DataTypeEnum dateType;
}
