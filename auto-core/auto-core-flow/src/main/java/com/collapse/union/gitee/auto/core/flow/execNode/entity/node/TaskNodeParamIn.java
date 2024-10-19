package com.collapse.union.gitee.auto.core.flow.execNode.entity.node;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.DataTypeEnum;
import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.ParamPositionEnum;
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
public class TaskNodeParamIn implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String apiNodeId;

    private String paramCode;
    private String paramDesc;

    /**
     * 数据类型 0数字 1字符串 2布尔 3时间 4map 5数组
     */
    private DataTypeEnum dateType;

    /**
     * 值
     */
    private String paramValue;

    /**
     * 是否必填
     */
    private Boolean needValue;

    /**
     * apiconfig使用
     */
    private ParamPositionEnum paramPosition;

    /**
     * 参数类型 0静态值 1前置接口返回值 2全局参数
     */
    private Integer paramDataType;
}
