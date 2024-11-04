package cc.autoapi.pucong.auto.flow.persistence.repository.api;


import cc.autoapi.pucong.auto.flow.persistence.po.api.ApiInfoPo;

import javax.servlet.http.HttpServletRequest;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-11-04 15:13
 **/
public class AutoFlowExecFitterDefault implements AutoFlowExecFitter {
    @Override
    public Boolean checkPermission(HttpServletRequest request, ApiInfoPo apiInfoPo) {
        return true;
    }
}
