package com.collapse.union.gitee.auto.provider.node.entity.vo;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.DataTypeEnum;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-06-09
 */
@Data

public class NodeParamsTestVo implements Serializable {

    private static final long serialVersionUID = 1L;


    
    private String paramCode;

    @SchemaProperty(name ="值")
    private String paramValue;

    @SchemaProperty(name ="数据类型")
    private DataTypeEnum dateType;

}
