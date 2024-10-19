package com.collapse.union.gitee.auto.provider.log.controller;

import com.collapse.union.gitee.auto.core.root.entity.BatchDeleteIdDto;
import com.collapse.union.gitee.auto.core.root.exception.AutoFlowExceptionHandler;
import com.collapse.union.gitee.auto.core.root.utils.Res;
import com.collapse.union.gitee.auto.provider.log.entity.qo.ApiInstanceQo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceDetailVo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceVo;
import com.collapse.union.gitee.auto.provider.log.manager.ApiInstanceManager;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author pucong
 * @description 项目api实例 controller
 * @create 2024-10-07
 */
@RestController
@Validated
@RequestMapping("/log/apiInstance")
public class ApiInstanceController implements AutoFlowExceptionHandler {

    @Resource
    private ApiInstanceManager apiInstanceManager;

    @GetMapping("/queryByPage/{pageNum}/{pageSize}")
    public Res<List<ApiInstanceVo>> queryByPage(@PathVariable("pageNum") int pageNum,
                                                @PathVariable("pageSize") int pageSize,
                                                ApiInstanceQo qo) {
        List<ApiInstanceVo> apiInstancePageList = apiInstanceManager.queryByPage(pageNum, pageSize, qo);
        return Res.ok(apiInstancePageList);
    }

    @GetMapping("/getDetailById/{id}")
    public Res<ApiInstanceDetailVo> getDetailById(@PathVariable("id") String id) {
        ApiInstanceDetailVo apiInstanceDto = apiInstanceManager.getDetailById(id);
        return Res.ok(apiInstanceDto);
    }

    @DeleteMapping("/batchDeleteByIds")
    public Res<Boolean> batchDeleteByIds(BatchDeleteIdDto dto) {
        Boolean i = apiInstanceManager.batchDeleteByIds(dto.getIdList());
        return Res.ok(i);
    }
}
