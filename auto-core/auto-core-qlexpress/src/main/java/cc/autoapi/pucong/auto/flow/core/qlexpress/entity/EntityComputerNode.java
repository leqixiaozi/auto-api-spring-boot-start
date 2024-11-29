package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.ComputerTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.QlValueTypeEnum;

public class EntityComputerNode {
    /**
     * 常量、变量、输入值
     */
    private String valueId;
    private QlValueTypeEnum valueType;
    private ComputerTypeEnum computerType;

    public String getValueId() {
        return valueId;
    }

    public void setValueId(String valueId) {
        this.valueId = valueId;
    }

    public QlValueTypeEnum getValueType() {
        return valueType;
    }

    public void setValueType(QlValueTypeEnum valueType) {
        this.valueType = valueType;
    }

    public ComputerTypeEnum getComputerType() {
        return computerType;
    }

    public void setComputerType(ComputerTypeEnum computerType) {
        this.computerType = computerType;
    }
}
