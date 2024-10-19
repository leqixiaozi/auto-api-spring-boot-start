package com.collapse.union.gitee.auto.core.flow.execNode.entity.node;

import com.collapse.union.gitee.auto.core.flow.execNode.eventBus.PublishMsg;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
public class NodeHandlerMsgDto extends PublishMsg implements Serializable {

    private static final long serialVersionUID = 1L;

    private String instanceId;

    private String apiId;

    private String nodeId;

    public NodeHandlerMsgDto(String apiId, String instanceId, String nodeId) {
        this.apiId = apiId;
        this.instanceId = instanceId;
        this.nodeId = nodeId;
    }
}
