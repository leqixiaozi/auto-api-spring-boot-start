package cc.autoapi.pucong.auto.flow.provider.sys.service;

import cc.autoapi.pucong.auto.flow.core.root.entity.UserJwt;
import cc.autoapi.pucong.auto.flow.core.root.exception.AutoFlowException;
import cc.autoapi.pucong.auto.flow.core.root.properties.AutoFlowDesignConfiguration;
import cc.autoapi.pucong.auto.flow.core.root.properties.SecurityConfig;
import cc.autoapi.pucong.auto.flow.core.root.utils.SystemConstant;
import cc.autoapi.pucong.auto.flow.core.root.utils.UserRequest;
import cc.autoapi.pucong.auto.flow.persistence.bo.jwt.CheckResult;
import cc.autoapi.pucong.auto.flow.persistence.bo.jwt.Claims;
import cc.autoapi.pucong.auto.flow.persistence.utils.JwtUtils;
import cc.autoapi.pucong.auto.flow.provider.sys.entity.SysReturnUrl;
import cc.autoapi.pucong.auto.flow.provider.sys.entity.UserLoginVo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;


@Service
public class SysLoginServiceImpl implements SysLoginService {

    @Autowired
    private AutoFlowDesignConfiguration autoFlowDesignConfiguration;

    @Override
    public Boolean isLogin() {
        String user_token = JwtUtils.getToken();
        if (StringUtils.isNotBlank(user_token)) {
            // 校验token
            CheckResult checkResult = JwtUtils.verifyToken(user_token);
            if (checkResult.isSuccess()) {
                // 获取用户信息
                UserJwt loginUser = checkResult.getClaims().getUserJwt();
                if (loginUser == null) {
                    return false;
                }
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override
    public UserJwt getLoginUser() {
        UserJwt loginUser = UserRequest.getLoginUser();
        return loginUser;
    }

    @Override
    public UserJwt login(UserLoginVo userLoginVo) {
        // 获取账号密码
        SecurityConfig securityConfig = autoFlowDesignConfiguration.getSecurityConfig();
        String adminAccount = securityConfig.getUsername();
        String adminPassword = securityConfig.getPassword();

        if (adminAccount.equals(userLoginVo.getLoginName()) && adminPassword.equals(userLoginVo.getPassword())) {
            // 获取token
            UserJwt userJwt = new UserJwt("1", adminAccount, adminAccount);
            String token = this.createToken(userJwt);
            userJwt.setToken(token);
            // 设置请求
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            ObjectMapper objectMapper = new ObjectMapper();
            String userJson = "";
            try {
                userJson = objectMapper.writeValueAsString(userJwt);
            } catch (JsonProcessingException e) {
                throw new AutoFlowException("登录用户名密码错误");
            }
            request.setAttribute(SystemConstant.JWT_TOKEN, userJson);
            return userJwt;
        } else {
            throw new AutoFlowException("账号异常");
        }
    }

    @Override
    public SysReturnUrl loginOut() {
        UserJwt loginUser = UserRequest.getLoginUser();
        // 清理头部的token
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        request.removeAttribute(SystemConstant.JWT_TOKEN);
        // 设置返回信息
        SysReturnUrl url = new SysReturnUrl();
        url.setLssoUrl(SystemConstant.SYS_LOGIN_PATH);
        return url;
    }

    @Override
    public String createToken(UserJwt userJwt) {
        // jwt实体数据
        Claims claims = Claims.builder()
                .userId(userJwt.getUuid())
                .userJwt(userJwt)
                .build();
        String token = JwtUtils.createToken(claims);
        return token;
    }
}
