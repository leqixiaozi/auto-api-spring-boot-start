package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.CompareTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;

import java.util.List;

/**
 * 实体属性
 */
public class EntityCompareNode extends EntityBase {
    public EntityCompareNode() {
        super(NodeTypeEnum.比较符);
    }

    private CompareTypeEnum compareType;
    private List<EntityComputer> computerNodeList;

    public List<EntityComputer> getComputerNodeList() {
        return computerNodeList;
    }

    public void setComputerNodeList(List<EntityComputer> computerNodeList) {
        this.computerNodeList = computerNodeList;
    }

    public CompareTypeEnum getCompareType() {
        return compareType;
    }

    public void setCompareType(CompareTypeEnum compareType) {
        this.compareType = compareType;
    }
}
