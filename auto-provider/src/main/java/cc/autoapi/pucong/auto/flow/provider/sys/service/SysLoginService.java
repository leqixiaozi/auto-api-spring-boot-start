package cc.autoapi.pucong.auto.flow.provider.sys.service;


import cc.autoapi.pucong.auto.flow.provider.sys.entity.SysReturnUrl;
import cc.autoapi.pucong.auto.flow.provider.sys.entity.UserLoginVo;
import cc.autoapi.pucong.auto.flow.core.root.entity.UserJwt;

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
