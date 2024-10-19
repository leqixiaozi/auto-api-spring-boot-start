package com.collapse.union.gitee.auto.provider.api.controller;

import com.collapse.union.gitee.auto.core.root.exception.AutoFlowExceptionHandler;
import com.collapse.union.gitee.auto.core.root.utils.Res;
import com.collapse.union.gitee.auto.provider.api.entity.qo.ApiParamsQo;
import com.collapse.union.gitee.auto.provider.api.entity.vo.ApiParamsVo;
import com.collapse.union.gitee.auto.provider.api.manager.ApiParamsManager;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author pucong
 * @description api参数信息 controller
 * @create 2024-09-24
 */
@RestController
@Validated
@RequestMapping("/api/apiParams")
public class ApiParamsController implements AutoFlowExceptionHandler {

    @Resource
    private ApiParamsManager apiParamsManager;

    @GetMapping("/getList")
    public Res<List<ApiParamsVo>> getList(ApiParamsQo dto) {
        List<ApiParamsVo> apiParamsList = apiParamsManager.getList(dto);
        return Res.ok(apiParamsList);
    }
}
