package com.collapse.union.gitee.auto.core.root.selfenum;

import com.fasterxml.jackson.annotation.JsonCreator;

// FATAL > ERROR > WARN > INFO > DEBUG > TRACE
public enum LogLevelTypeEnum implements CommonEnum<Integer> {

    FATAL(0),
    ERROR(1),
    WARN(2),
    INFO(3),
    DEBUG(4),
    TRACE(5);

    private Integer type;

    LogLevelTypeEnum(Integer type) {
        this.type = type;
    }

    @Override
    public String getName() {
        return this.name();
    }

    @Override
    public Integer getValue() {
        return type;
    }

    @JsonCreator
    public LogLevelTypeEnum getItemByValue(Integer value) {
        LogLevelTypeEnum[] itemArr = LogLevelTypeEnum.values();
        if (value != null) {
            for (LogLevelTypeEnum item : itemArr) {
                if (value.equals(item.getValue())) {
                    return item;
                }
            }
        }
        return null;
    }
}
