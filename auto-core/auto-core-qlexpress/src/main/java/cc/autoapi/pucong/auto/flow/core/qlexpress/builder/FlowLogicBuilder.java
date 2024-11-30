package cc.autoapi.pucong.auto.flow.core.qlexpress.builder;

import cc.autoapi.pucong.auto.flow.core.qlexpress.entity.EntityBase;
import cc.autoapi.pucong.auto.flow.core.qlexpress.entity.EntityValueNode;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.ComputerTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.QlValueTypeEnum;
import cc.autoapi.pucong.auto.flow.core.qlexpress.exception.FlowPressException;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class FlowLogicBuilder {

    @Getter
    private List<EntityBase> entityList;

    public FlowLogicBuilder() {
        entityList = new ArrayList<>();
    }

    public static FlowLogicBuilder start() {
        FlowLogicBuilder flowLogicBuilder = new FlowLogicBuilder();
        return flowLogicBuilder;
    }

    public EntityValueNode choiceParams(QlValueTypeEnum qlValueType, ComputerTypeEnum computerType, String value) {
        EntityValueNode valueNode = new EntityValueNode();
        valueNode.setNodeType(NodeTypeEnum.变量);
        switch (qlValueType) {
            case 输入值:
                valueNode.addComputerInput(value);
                break;
            case 选择常量:
                valueNode.addChoiceGlobal(value);
                break;
            case 选择输入参数:
                valueNode.addChoiceParam(value);
                break;
            case 操作符:
                valueNode.addOperation(computerType);
                break;
        }
        return valueNode;
    }

    public EntityValueNode choiceParams(QlValueTypeEnum qlValueType, String value) {
        EntityValueNode valueNode = new EntityValueNode();
        valueNode.setNodeType(NodeTypeEnum.变量);
        switch (qlValueType) {
            case 输入值:
                valueNode.addComputerInput(value);
                break;
            case 选择常量:
                valueNode.addChoiceGlobal(value);
                break;
            case 选择输入参数:
                valueNode.addChoiceParam(value);
                break;
            default:
                throw new FlowPressException("逻辑设置错误！操作类型只能是输入值、选择常量、选择输入参数");
        }
        return valueNode;
    }

    public static void main(String[] args) {
        FlowLogicBuilder start = FlowLogicBuilder.start();
        start.choiceParams(QlValueTypeEnum.输入值, "12");
    }
}
