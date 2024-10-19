package cc.autoapi.pucong.auto.flow.provider.log.manager;


import cc.autoapi.pucong.auto.flow.provider.log.entity.ApiInstanceConvert;
import cn.hutool.core.date.DateUtil;
import cc.autoapi.pucong.auto.flow.persistence.po.log.ApiInstancePo;
import cc.autoapi.pucong.auto.flow.persistence.repository.log.ApiInstanceService;
import cc.autoapi.pucong.auto.flow.provider.log.entity.qo.ApiInstanceQo;
import cc.autoapi.pucong.auto.flow.provider.log.entity.vo.ApiInstanceDetailVo;
import cc.autoapi.pucong.auto.flow.provider.log.entity.vo.ApiInstanceVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author pucong
 * @description 项目api实例 managerService 实现类
 * @create 2024-10-07
 */
@Service
@Slf4j
public class ApiInstanceManager {

    @Resource
    private ApiInstanceService apiInstanceService;

    public List<ApiInstanceVo> queryByPage(int pageNum, int pageSize, ApiInstanceQo qo) {
        List<ApiInstancePo> pages = apiInstanceService.page(pageNum, pageSize, qo.getApiId(), qo.getExeStartTime(), qo.getExeEndTime(), qo.getExeStatus());
        return ApiInstanceConvert.INSTANCE.po2vos(pages);
    }

    public ApiInstanceDetailVo getDetailById(String id) {
        ApiInstancePo apiInstance = apiInstanceService.getById(id);
        ApiInstanceDetailVo apiInstanceVo = ApiInstanceConvert.INSTANCE.po2Detailvo(apiInstance);
        if (apiInstanceVo.getExeStartTime() != null && apiInstanceVo.getExeEndTime() != null) {
            String time = DateUtil.formatBetween(apiInstance.getExeStartTime(), apiInstance.getExeEndTime());
            apiInstanceVo.setExeTime(time);
        }
        return apiInstanceVo;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public Boolean batchDeleteByIds(List<String> ids) {
        Boolean i = apiInstanceService.removeBatchByIds(ids);
        return i;
    }
}
