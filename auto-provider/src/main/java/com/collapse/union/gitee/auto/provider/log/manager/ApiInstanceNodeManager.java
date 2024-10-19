package com.collapse.union.gitee.auto.provider.log.manager;


import cn.hutool.core.date.DateUtil;
import com.collapse.union.gitee.auto.persistence.po.log.ApiInstanceNodePo;
import com.collapse.union.gitee.auto.persistence.repository.log.ApiInstanceNodeService;
import com.collapse.union.gitee.auto.provider.log.entity.ApiInstanceNodeConvert;
import com.collapse.union.gitee.auto.provider.log.entity.qo.ApiInstanceNodeQo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceNodeDetailVo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceNodeVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author pucong
 * @description 项目接口实例节点日志 managerService 实现类
 * @create 2024-10-07
 */
@Service
@Slf4j
public class ApiInstanceNodeManager {

    @Resource
    private ApiInstanceNodeService apiInstanceNodeService;

    public List<ApiInstanceNodeVo> getList(ApiInstanceNodeQo qo) {
        List<ApiInstanceNodePo> apiInstanceNodes = apiInstanceNodeService.list(qo.getApiId(), qo.getApiNodeId(), qo.getApiInstanceId());
        List<ApiInstanceNodeVo> apiInstanceNodeVos = ApiInstanceNodeConvert.INSTANCE.po2vos(apiInstanceNodes);
        for (ApiInstanceNodeVo apiInstanceNodeVo : apiInstanceNodeVos) {
            if (apiInstanceNodeVo.getExeStartTime() != null && apiInstanceNodeVo.getExeEndTime() != null) {
                String time = DateUtil.formatBetween(apiInstanceNodeVo.getExeStartTime(), apiInstanceNodeVo.getExeEndTime());
                apiInstanceNodeVo.setExeTime(time);
            }
        }
        return apiInstanceNodeVos;
    }

    public ApiInstanceNodeDetailVo getDetailById(String instancesId, String apiNodeId) {
        ApiInstanceNodePo apiInstanceNode = apiInstanceNodeService.getOne(instancesId, apiNodeId);
        ApiInstanceNodeDetailVo apiInstanceNodeVo = ApiInstanceNodeConvert.INSTANCE.po2Detailvo(apiInstanceNode);
        if (apiInstanceNodeVo.getExeStartTime() != null && apiInstanceNodeVo.getExeEndTime() != null) {
            String time = DateUtil.formatBetween(apiInstanceNodeVo.getExeStartTime(), apiInstanceNodeVo.getExeEndTime());
            apiInstanceNodeVo.setExeTime(time);
        }
        return apiInstanceNodeVo;
    }
}
