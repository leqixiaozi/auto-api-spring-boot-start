package com.collapse.union.gitee.auto.provider.node.controller;

import com.collapse.union.gitee.auto.core.root.entity.BatchDeleteIdDto;
import com.collapse.union.gitee.auto.core.root.exception.AutoFlowExceptionHandler;
import com.collapse.union.gitee.auto.core.root.utils.Res;
import com.collapse.union.gitee.auto.provider.node.entity.dto.*;
import com.collapse.union.gitee.auto.provider.node.entity.qo.NodeInfoQo;
import com.collapse.union.gitee.auto.provider.node.entity.vo.NodeInfoDetailVo;
import com.collapse.union.gitee.auto.provider.node.entity.vo.NodeTreeVo;
import com.collapse.union.gitee.auto.provider.node.manager.NodeInfoManager;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author pucong
 * @description 节点信息 controller
 * @create 2024-09-23
 */
@RestController
@Validated
@RequestMapping("/node/nodeInfo")
public class NodeInfoController implements AutoFlowExceptionHandler {

    @Resource
    private NodeInfoManager nodeInfoManager;

    @GetMapping("/getList")
    public Res<List<NodeTreeVo>> getList(NodeInfoQo dto) {
        List<NodeTreeVo> nodeInfoList = nodeInfoManager.getList(dto);
        return Res.ok(nodeInfoList);
    }

    @GetMapping("/getDetailById/{id}")
    public Res<NodeInfoDetailVo> getDetailById(@PathVariable("id") String id) {
        NodeInfoDetailVo nodeInfoDto = nodeInfoManager.getDetailById(id);
        return Res.ok(nodeInfoDto);
    }

    @PostMapping("/javaExeTest")
    public Res<NodeExeTestVo> javaExeTest(@Validated @RequestBody NodeExeTestDto dto) {
        NodeExeTestVo i = nodeInfoManager.javaExeTest(dto);
        return Res.ok(i);
    }

    @PostMapping("/jsExeTest")
    public Res<NodeExeTestVo> jsExeTest(@Validated @RequestBody NodeExeJsTestDto dto) {
        NodeExeTestVo i = nodeInfoManager.jsExeTest(dto);
        return Res.ok(i);
    }

    @PostMapping("/pythonExeTest")
    public Res<NodeExeTestVo> pythonExeTest(@Validated @RequestBody NodeExeJsTestDto dto) {
        NodeExeTestVo i = nodeInfoManager.pythonExeTest(dto);
        return Res.ok(i);
    }

    @PostMapping("/add")
    public Res<String> add(@RequestBody NodeInfoAddDto dto) {
        String id = nodeInfoManager.add(dto);
        return Res.ok(id);
    }

    @PostMapping("/updateById/{id}")
    public Res<Boolean> updateById(@PathVariable("id") String id,
                                   @RequestBody NodeInfoUpdateDto dto) {
        Boolean i = nodeInfoManager.updateById(id, dto);
        return Res.ok(i);
    }

    @PostMapping("/updateNodeIcon/{id}")
    public Res<Boolean> updateNodeIcon(@PathVariable("id") String id,
                                       @Validated @RequestBody NodeInfoUpdateIconDto dto) {
        Boolean i = nodeInfoManager.updateNodeIcon(id, dto);
        return Res.ok(i);
    }

    @PostMapping("/updateNodeSourceCode/{id}")
    public Res<Boolean> updateNodeSourceCode(@PathVariable("id") String id,
                                             @Validated @RequestBody NodeInfoUpdateCodeDto dto) {
        Boolean i = nodeInfoManager.updateNodeSourceCode(id, dto);
        return Res.ok(i);
    }

    @PostMapping("/enabledById/{id}")
    public Res<Boolean> enabledById(@PathVariable("id") String id) {
        Boolean i = nodeInfoManager.enabledById(id);
        return Res.ok(i);
    }

    @PostMapping("/disabledById/{id}")
    public Res<Boolean> disabledById(@PathVariable("id") String id) {
        Boolean i = nodeInfoManager.disabledById(id);
        return Res.ok(i);
    }

    @DeleteMapping("/batchDeleteByIds")
    public Res<Boolean> batchDeleteByIds(BatchDeleteIdDto dto) {
        Boolean i = nodeInfoManager.batchDeleteByIds(dto.getIdList());
        return Res.ok(i);
    }
}
