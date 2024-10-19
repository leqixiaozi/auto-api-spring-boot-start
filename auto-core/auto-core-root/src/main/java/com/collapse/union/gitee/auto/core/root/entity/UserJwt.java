package com.collapse.union.gitee.auto.core.root.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @company gitee.com/pucong
 * @create 2020-12-01
 */
@Data
public class UserJwt implements Serializable {

    private static final long serialVersionUID = 1L;

    public UserJwt() {
    }

    public UserJwt(String uuid, String loginName, String userName) {
        this.uuid = uuid;
        this.loginName = loginName;
        this.userName = userName;
    }

    private String uuid;

    private String loginName;

    private String userName;

    private String token;
}
