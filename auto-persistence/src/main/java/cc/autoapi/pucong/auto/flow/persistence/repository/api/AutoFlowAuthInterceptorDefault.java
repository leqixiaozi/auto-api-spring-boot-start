package cc.autoapi.pucong.auto.flow.persistence.repository.api;


import cc.autoapi.pucong.auto.flow.persistence.po.api.ApiInfoPo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-11-04 15:13
 **/
public class AutoFlowAuthInterceptorDefault implements AutoFlowAuthInterceptor {

    private String usernameSelf;

    private String passwordSelf;

    public AutoFlowAuthInterceptorDefault(String username, String password) {
        this.usernameSelf = username;
        this.passwordSelf = password;
    }

    @Override
    public Boolean checkLogin(String userName, String password) {
        return usernameSelf.equals(userName) && passwordSelf.equals(password);
    }

    @Override
    public List<ApiInfoPo> fitterApiList(List<ApiInfoPo> apiInfos) {
        return apiInfos;
    }

    @Override
    public Boolean checkExecPermission(HttpServletRequest request, ApiInfoPo apiInfoPo) {
        return true;
    }
}
