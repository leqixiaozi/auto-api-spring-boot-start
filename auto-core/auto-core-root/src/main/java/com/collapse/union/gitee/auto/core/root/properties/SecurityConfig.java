package com.collapse.union.gitee.auto.core.root.properties;

/**
 * 安全配置
 *
 * @author pucong
 */
public class SecurityConfig {

    /**
     * 登录用的用户名
     */
    private String username = "admin";

    /**
     * 登录用的密码
     */
    private String password = "123456";

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
