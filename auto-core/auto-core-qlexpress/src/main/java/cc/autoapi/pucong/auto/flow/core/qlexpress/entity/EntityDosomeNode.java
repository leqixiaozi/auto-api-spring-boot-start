package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;
import lombok.Data;

/**
 * 实体属性
 */
@Data
public class EntityDosomeNode extends EntityBase {

    private String paramsId;
    private String paramsValue;

    public EntityDosomeNode() {
        super(NodeTypeEnum.变量赋值);
    }
}
