package com.collapse.union.gitee.auto.core.root.utils;


import com.collapse.union.gitee.auto.core.root.entity.UserJwt;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class UserRequest {

    /**
     * 获取当前登录用户
     *
     * @return
     */
    public static UserJwt getLoginUser() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Object attribute = request.getAttribute(SystemConstant.JWT_TOKEN);
        if (attribute == null) {
            if (!ApplicationContextUtil.isDev()) {
                return null;
            } else {
                UserJwt userJwt = new UserJwt();
                userJwt.setUuid("1");
                userJwt.setUserName("超级管理员");
                userJwt.setLoginName("superadmin");
                return userJwt;
            }
        } else {
            UserJwt loginUser = (UserJwt) attribute;
            return loginUser;
        }
    }
}
