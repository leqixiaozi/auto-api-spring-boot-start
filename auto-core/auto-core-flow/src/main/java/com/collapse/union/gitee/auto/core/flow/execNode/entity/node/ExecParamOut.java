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
public class ExecParamOut implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String apiNodeId;
    
    private String paramCode;

    /**
     * 数据类型 0数字 1字符串 2布尔 3时间 4map 5数组
     */
    private DataTypeEnum dateType;

    /**
     * 值
     */
    private Object dateValue;

    /**
     * 是否是流程返回值
     */
    private Boolean returnValue;

    public ExecParamOut(NodeParamOut nodeParamOut) {
        this.paramCode = nodeParamOut.getParamCode();
        this.dateType = nodeParamOut.getDateType();
    }
    
    public ExecParamOut(TaskNodeParamOut taskNodeParamOut) {
        this.uuid = taskNodeParamOut.getUuid();
        this.apiNodeId = taskNodeParamOut.getApiNodeId();
        this.paramCode = taskNodeParamOut.getParamCode();
        this.dateType = taskNodeParamOut.getDateType();
        this.returnValue = taskNodeParamOut.getReturnValue();
    }
}
