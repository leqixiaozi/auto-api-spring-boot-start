package cc.autoapi.pucong.auto.flow.provider.aop.controller;

import cc.autoapi.pucong.auto.flow.core.root.entity.BatchDeleteIdDto;
import cc.autoapi.pucong.auto.flow.core.root.utils.Res;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.*;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopFitterApiVo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopInfoVo;
import cc.autoapi.pucong.auto.flow.provider.aop.manager.AopInfoManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@RestController
@RequestMapping("/business/project/projectAopInfo")
public class ProjectAopInfoController {

    @Autowired
    private AopInfoManager aopInfoManager;

    @GetMapping("/getProjectAopInfoList")
    public Res<List<ProjectAopInfoVo>> getProjectAopInfoList(ProjectAopInfoSelectDto projectAopInfoSelectDto) {
        List<ProjectAopInfoVo> projectAopInfoList = aopInfoManager.getProjectAopInfoList(projectAopInfoSelectDto);
        return Res.ok(projectAopInfoList);
    }

    @GetMapping("/getProjectAopInfoById/{id}")
    public Res<ProjectAopInfoVo> getProjectAopInfoById(@PathVariable("id") String id) {
        ProjectAopInfoVo vo = aopInfoManager.getProjectAopInfoById(id);
        return Res.ok(vo);
    }

    @GetMapping("/getProjectOpenDesignByAopId/{aopId}")
    public Res<String> getProjectOpenDesignByAopId(@PathVariable("aopId") String aopId) {
        String str = aopInfoManager.getProjectAopDesignByAopId(aopId);
        return Res.ok(str);
    }

    @PostMapping("/insertProjectAopInfo")
    public Res<Integer> insertProjectAopInfo(@Validated @RequestBody ProjectAopInfoInsertDto dto) {
        int i = aopInfoManager.insertProjectAopInfo(dto);
        return Res.ok(i);
    }

    @PostMapping("/insertProjectAopInfoByAopId")
    public Res<String> insertProjectAopInfoByAopId(@Validated @RequestBody ProjectAopInfoInsertByAopDto dto) {
        String id = aopInfoManager.insertProjectAopInfoByAopId(dto);
        return Res.ok(id);
    }

    @PutMapping("/updateProjectAopInfoById/{id}")
    public Res<Integer> updateProjectAopInfoById(@PathVariable("id") String id, @Validated @RequestBody ProjectAopInfoUpdateDto dto) {
        int i = aopInfoManager.updateProjectAopInfoById(id, dto);
        return Res.ok(i);
    }

    @PostMapping("/updateProjectAopDesignInfoById/{id}")
    public Res<Integer> updateProjectAopDesignInfoById(@PathVariable("id") String id, @RequestBody ProjectAopDesignUpdateDto dto) {
        int i = aopInfoManager.updateProjectAopDesignInfoById(id, dto);
        return Res.ok(i);
    }

    @PostMapping("/startProjectAopByAopId/{aopId}")
    public Res<Integer> startProjectAopById(@PathVariable("aopId") String aopId) {
        int i = aopInfoManager.startProjectAopByAopId(aopId);
        return Res.ok(i);
    }

    @PostMapping("/stopProjectAopByAopId/{aopId}")
    public Res<Integer> stopProjectAopById(@PathVariable("aopId") String aopId) {
        int i = aopInfoManager.stopProjectAopByAopId(aopId);
        return Res.ok(i);
    }

    @PostMapping("/checkProjectAopByAopId/{aopId}")
    public Res<Boolean> checkProjectAopByAopId(@PathVariable("aopId") String aopId) {
        Boolean i = aopInfoManager.checkProjectAopByAopId(aopId);
        return Res.ok(i);
    }

    @GetMapping("/exportProjectAopByAopId/{aopId}")
    public void exportProjectAopByAopId(@PathVariable("aopId") String aopId,
                                        HttpServletResponse response) {
        aopInfoManager.exportProjectAopByAopId(response, aopId);
    }

    /**
     * 根据主键获取符合规则的服务
     *
     * @param aopId
     * @return
     */
    @GetMapping("/getFitterApiListByAopId/{aopId}")
    public Res<List<ProjectAopFitterApiVo>> getFitterApiListByAopId(@PathVariable("aopId") String aopId) {
        List<ProjectAopFitterApiVo> vos = aopInfoManager.getFitterApiListByAopId(aopId);
        return Res.ok(vos);
    }

    @DeleteMapping("/batchDeleteProjectAopInfoByIds")
    public Res<Integer> batchDeleteProjectAopInfoByIds(BatchDeleteIdDto dto) {
        int i = aopInfoManager.batchDeleteProjectAopInfoByIds(dto.getIdList());
        return Res.ok(i);
    }

    /**
     * 导入aop信息 接受json文件
     *
     * @param file
     * @param projectId
     */
    @PostMapping("/uploadAopInfo")
    public void uploadAopInfo(@RequestParam("file") MultipartFile file, String projectId) {
        aopInfoManager.uploadAopInfo(file, projectId);
    }
}