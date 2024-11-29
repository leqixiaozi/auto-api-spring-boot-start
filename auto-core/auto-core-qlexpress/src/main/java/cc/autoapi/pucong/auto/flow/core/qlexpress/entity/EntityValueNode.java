package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;

import java.util.List;

/**
 * 实体属性
 */
public class EntityValueNode extends EntityBase {

    private List<EntityComputer> computerNodeList;

    public List<EntityComputer> getComputerNodeList() {
        return computerNodeList;
    }

    public void setComputerNodeList(List<EntityComputer> computerNodeList) {
        this.computerNodeList = computerNodeList;
    }

    public EntityValueNode() {
        super(NodeTypeEnum.变量);
    }
}
