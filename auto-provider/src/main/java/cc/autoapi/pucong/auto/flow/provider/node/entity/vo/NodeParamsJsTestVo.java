package cc.autoapi.pucong.auto.flow.provider.node.entity.vo;

import cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum.DataTypeEnum;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-06-09
 */
@Data

public class NodeParamsJsTestVo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String paramName;

    
    private String paramValue;

    
    private DataTypeEnum dateType;
}
