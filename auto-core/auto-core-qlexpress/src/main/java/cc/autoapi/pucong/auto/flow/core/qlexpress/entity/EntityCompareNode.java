package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.CompareTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;
import lombok.Data;

import java.util.List;

/**
 * 实体属性
 */
@Data
public class EntityCompareNode extends EntityBase {
    public EntityCompareNode() {
        super(NodeTypeEnum.比较符);
    }

    private CompareTypeEnum compareType;
    private List<EntityComputer> computerNodeList;
}
