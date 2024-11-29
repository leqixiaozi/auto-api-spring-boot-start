package cc.autoapi.pucong.auto.flow.core.qlexpress.entity;

import cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf.NodeTypeEnum;
import cn.hutool.core.lang.UUID;

public class EntityBase {
    private String uuid;
    private NodeTypeEnum nodeType;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public NodeTypeEnum getNodeType() {
        return nodeType;
    }

    public void setNodeType(NodeTypeEnum nodeType) {
        this.nodeType = nodeType;
    }

    public EntityBase(NodeTypeEnum nodeType) {
        setUuid(UUID.fastUUID().toString());
        this.nodeType = nodeType;
    }
}
