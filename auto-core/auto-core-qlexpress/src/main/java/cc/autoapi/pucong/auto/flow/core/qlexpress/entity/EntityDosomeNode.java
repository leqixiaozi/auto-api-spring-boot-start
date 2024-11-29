package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;

/**
 * 实体属性
 */
public class EntityDosomeNode extends EntityBase {

    private String paramsId;
    private String paramsValue;

    public String getParamsId() {
        return paramsId;
    }

    public void setParamsId(String paramsId) {
        this.paramsId = paramsId;
    }

    public String getParamsValue() {
        return paramsValue;
    }

    public void setParamsValue(String paramsValue) {
        this.paramsValue = paramsValue;
    }

    public EntityDosomeNode() {
        super(NodeTypeEnum.变量赋值);
    }
}
