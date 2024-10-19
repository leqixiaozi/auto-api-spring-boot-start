package com.collapse.union.gitee.auto.core.flow.execNode.selfenum;

public enum MsgTypeEnum {

    API_MSG("ApiHandler"),
    NODE_MSG("NodeHandler"),
    LOG_MSG("LogHandler"),
    ;

    private String type;

    public String getType() {
        return type;
    }

    MsgTypeEnum(String type) {
        this.type = type;
    }
}
