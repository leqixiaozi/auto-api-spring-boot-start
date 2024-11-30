package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.CompareTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.ComputerTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.QlValueTypeEnum;
import lombok.Data;

@Data
public class EntityComputer {
    /**
     * 常量、变量、输入值
     */
    private String value;
    private QlValueTypeEnum valueType;
    private ComputerTypeEnum computerType;
    private CompareTypeEnum compareType;
}
