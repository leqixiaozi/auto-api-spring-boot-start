package com.collapse.union.gitee.auto.provider.sys.service;


import com.collapse.union.gitee.auto.provider.sys.entity.SysReturnUrl;
import com.collapse.union.gitee.auto.core.root.entity.UserJwt;
import com.collapse.union.gitee.auto.provider.sys.entity.UserLoginVo;

public interface SysLoginService {

    /**
     * 是否登录
     * @return
     */
    Boolean isLogin();

    /**
     * 获取登录用户
     * @return
     */
    UserJwt getLoginUser();

    /**
     * 登录
     * @param userLoginVo
     * @return
     */
    UserJwt login(UserLoginVo userLoginVo);

    /**
     * 退出登录
     */
    SysReturnUrl loginOut();


    String createToken(UserJwt userJwt);
}
