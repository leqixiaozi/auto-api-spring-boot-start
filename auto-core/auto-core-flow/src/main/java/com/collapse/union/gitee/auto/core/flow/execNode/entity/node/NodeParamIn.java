package com.collapse.union.gitee.auto.core.flow.execNode.entity.node;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.DataTypeEnum;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author pucong
 * @description 参数信息
 * @create 2024-09-24
 */
@Data
@Accessors(chain = true)
public class NodeParamIn implements Serializable {

    private static final long serialVersionUID = 1L;

    private String paramCode;

    /**
     * 数据类型 0数字 1字符串 2布尔 3时间 4map 5数组
     */
    private DataTypeEnum dateType;

    /**
     * 参数值
     */
    private String dataValue;

    /**
     * 是否必填
     */
    private Boolean needValue;

    private String desc;
}
