package com.collapse.union.gitee.auto.persistence.utils.jdbc;


import java.io.Serializable;

public class ResultFiledVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String filedName;

    private String filedType;

    public String getFiledName() {
        return filedName;
    }

    public void setFiledName(String filedName) {
        this.filedName = filedName;
    }

    public String getFiledType() {
        return filedType;
    }

    public void setFiledType(String filedType) {
        this.filedType = filedType;
    }
}
