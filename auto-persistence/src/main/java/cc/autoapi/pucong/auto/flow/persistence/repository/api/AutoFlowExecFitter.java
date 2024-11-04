package cc.autoapi.pucong.auto.flow.persistence.repository.api;


import cc.autoapi.pucong.auto.flow.persistence.po.api.ApiInfoPo;

import javax.servlet.http.HttpServletRequest;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-11-04 15:07
 **/
public interface AutoFlowExecFitter {

    /**
     * 执行时，校验权限
     * @param request
     * @param apiInfoPo
     * @return
     */
    Boolean checkPermission(HttpServletRequest request, ApiInfoPo apiInfoPo);
}
