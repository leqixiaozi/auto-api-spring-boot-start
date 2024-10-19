package com.collapse.union.gitee.auto.provider.sys.controller;

import com.collapse.union.gitee.auto.core.root.entity.UserJwt;
import com.collapse.union.gitee.auto.core.root.exception.AutoFlowExceptionHandler;
import com.collapse.union.gitee.auto.core.root.utils.Res;
import com.collapse.union.gitee.auto.provider.sys.entity.SysReturnUrl;
import com.collapse.union.gitee.auto.provider.sys.entity.UserLoginVo;
import com.collapse.union.gitee.auto.provider.sys.service.SysLoginService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * @author pucong
 * @company gitee.com/pucong
 * @create 2020-12-01
 */
@RestController
@RequestMapping("/sys/login")
public class SysLoginController implements AutoFlowExceptionHandler {

    @Autowired
    private SysLoginService sysLoginService;

    @GetMapping("/isLogin")
    public Res<Boolean> isLogin() {
        Boolean aBoolean = sysLoginService.isLogin();
        return Res.ok(aBoolean);
    }

    @GetMapping("/getLoginUser")
    public Res<UserJwt> getLoginUser() {
        UserJwt userJwt = sysLoginService.getLoginUser();
        return Res.ok(userJwt);
    }

    @PostMapping("/login")
    public Res<UserJwt> login(@Valid @RequestBody UserLoginVo userLoginVo) {
        UserJwt userJwt = sysLoginService.login(userLoginVo);
        return Res.ok(userJwt);
    }

    @GetMapping("/loginOut")
    public Res<SysReturnUrl> loginOut() {
        SysReturnUrl sysReturnUrl = sysLoginService.loginOut();
        return Res.ok(sysReturnUrl);
    }
}
