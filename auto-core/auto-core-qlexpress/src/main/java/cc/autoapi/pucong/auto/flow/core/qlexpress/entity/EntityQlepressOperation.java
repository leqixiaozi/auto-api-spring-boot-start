package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.OperationTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.QlValueTypeEnum;

public class EntityQlepressOperation extends EntityQlepressBase {

    /**
     * 操作类型
     */
    private OperationTypeEnum operationType;

    private QlValueTypeEnum valueType;
    private Object value;
}
