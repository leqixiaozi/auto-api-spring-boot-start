package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.ComputerTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.QlValueTypeEnum;

import java.util.List;

/**
 * 实体属性
 */
public class EntityValueNode extends EntityBase {

    private List<EntityComputerNode> computerNodeList;

    public List<EntityComputerNode> getComputerNodeList() {
        return computerNodeList;
    }

    public void setComputerNodeList(List<EntityComputerNode> computerNodeList) {
        this.computerNodeList = computerNodeList;
    }

    public EntityValueNode() {
        super(NodeTypeEnum.变量);
    }
}
