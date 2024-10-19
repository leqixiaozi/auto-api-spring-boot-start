package com.collapse.union.gitee.auto.provider.sys.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @company gitee.com/pucong
 * @create 2020-12-01
 */
@Data
public class UserLoginVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "账号不能为空")
    private String loginName;

    @NotBlank(message = "密码不能为空")
    private String password;
}
