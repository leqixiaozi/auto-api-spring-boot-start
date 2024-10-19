package com.collapse.union.gitee.auto.provider.api.manager;


import com.collapse.union.gitee.auto.core.flow.execNode.entity.task.ApiExecResult;
import com.collapse.union.gitee.auto.core.flow.execNode.exec.ProcessExecStart;
import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.RunStatusEnum;
import com.collapse.union.gitee.auto.core.root.exception.AutoFlowException;
import com.collapse.union.gitee.auto.core.root.selfenum.ApiTypeEnum;
import com.collapse.union.gitee.auto.core.root.selfenum.CommonBoolenEnum;
import com.collapse.union.gitee.auto.core.root.utils.UUID;
import com.collapse.union.gitee.auto.persistence.po.api.ApiInfoPo;
import com.collapse.union.gitee.auto.persistence.repository.api.ApiInfoService;
import com.collapse.union.gitee.auto.persistence.repository.api.ApiNodeService;
import com.collapse.union.gitee.auto.persistence.repository.log.ApiInstanceNodeService;
import com.collapse.union.gitee.auto.persistence.repository.log.ApiInstanceService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author pucong
 * @description 接口信息 managerService 实现类
 * @create 2024-09-24
 */
@Service
@Slf4j
public class ApiExecManager {


    @Resource
    private ApiInfoService apiInfoService;

    @Resource
    private ApiNodeService apiNodeService;

    @Resource
    private ApiInstanceService apiInstanceService;

    @Resource
    private ApiInstanceNodeService apiInstanceNodeService;

    public Object serviceExec(HttpServletRequest request, String apiToken,
                              Map<String, String> headerMap,
                              Map<String, Object> bodyMap,
                              Map<String, Object> queryMap) {
        String requestURI = request.getRequestURI();
        String accessUrl = requestURI.replaceAll("/auto-api/api/exec/apiExec/", "")
                .replaceAll("/auto-api/api/exec/apiExecStream/", "");
        // 获取访问方式
        String method = request.getMethod();
        ApiTypeEnum requestMethod = ApiTypeEnum.POST;
        if ("POST".equals(method)) {
            requestMethod = ApiTypeEnum.POST;
        } else if ("DELETE".equals(method)) {
            requestMethod = ApiTypeEnum.DELETE;
        } else if ("GET".equals(method)) {
            requestMethod = ApiTypeEnum.GET;
        } else if ("PUT".equals(method)) {
            requestMethod = ApiTypeEnum.PUT;
        }

        ApiInfoPo apiInfoPo = apiInfoService.getOneByCodesAndType(new String[]{accessUrl, "/" + accessUrl}, requestMethod);
        if (apiInfoPo == null) {
            throw new AutoFlowException("传入参数错误");
        }
        if (apiInfoPo.getApiStatus() == CommonBoolenEnum.否) {
            throw new AutoFlowException("已禁用，无法使用");
        }
        // 校验授权token

        // 创建实例信息
        String instanceId = UUID.uuid();
        // 开始执行
        ProcessExecStart processExecStart = new ProcessExecStart(apiInfoPo.getUuid(), instanceId, queryMap, headerMap, bodyMap);
        ApiExecResult result = null;
        try {
            result = processExecStart.start();
        } catch (Exception e) {
            log.error("执行服务异常: ", e);
            throw new AutoFlowException("执行失败,", e.getMessage());
        }
        RunStatusEnum runStatus = result.getRunStatus();
        if (runStatus == RunStatusEnum.执行成功) {
            Object data = result.getData();
            return data;
        } else if (runStatus == RunStatusEnum.执行失败) {
            throw new AutoFlowException(result.getErrorLog());
        }
        return null;
    }
}
