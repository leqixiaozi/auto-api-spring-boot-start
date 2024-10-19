package com.collapse.union.gitee.auto.provider.api.controller;

import com.collapse.union.gitee.auto.core.root.exception.AutoFlowExceptionHandler;
import com.collapse.union.gitee.auto.core.root.utils.Res;
import com.collapse.union.gitee.auto.provider.api.entity.dto.ApiNodePreDto;
import com.collapse.union.gitee.auto.provider.api.entity.dto.ApiNodeScriptAiDto;
import com.collapse.union.gitee.auto.provider.api.entity.qo.ApiNodeQo;
import com.collapse.union.gitee.auto.provider.api.entity.vo.ApiNodePreTreeVo;
import com.collapse.union.gitee.auto.provider.api.entity.vo.ApiNodeTreeVo;
import com.collapse.union.gitee.auto.provider.api.manager.ApiNodeManager;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author pucong
 * @description api 关联节点信息 controller
 * @create 2024-09-24
 */
@RestController
@Validated
@RequestMapping("/api/apiNode")
public class ApiNodeController implements AutoFlowExceptionHandler {

    @Resource
    private ApiNodeManager apiNodeManager;

    /**
     * 查询设计页面，左侧的工具节点列表
     *
     * @param dto
     * @return
     */
    @GetMapping("/getList")
    public Res<List<ApiNodeTreeVo>> getList(ApiNodeQo dto) {
        List<ApiNodeTreeVo> apiNodeList = apiNodeManager.getList(dto);
        return Res.ok(apiNodeList);
    }

    /**
     * 获取前置节点输出参数
     *
     * @param dto
     * @return
     */
    @PostMapping("/getPreData")
    public Res<List<ApiNodePreTreeVo>> getPreData(@Validated @RequestBody ApiNodePreDto dto) {
        List<ApiNodePreTreeVo> apiNodeList = apiNodeManager.getPreData(dto);
        return Res.ok(apiNodeList);
    }

    /**
     * 根据ai生成脚本内容
     *
     * @param dto
     * @return
     */
    @PostMapping("/getScriptByAi")
    public Res<String> getScriptByAi(@Validated @RequestBody ApiNodeScriptAiDto dto) {
        String script = apiNodeManager.getScriptByAi(dto);
        return Res.ok(script);
    }
}
