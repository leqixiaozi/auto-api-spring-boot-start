package cc.autoapi.pucong.auto.flow.provider.aop.manager;


import cc.autoapi.pucong.auto.flow.core.root.entity.UserJwt;
import cc.autoapi.pucong.auto.flow.core.root.utils.ApplicationContextUtil;
import cc.autoapi.pucong.auto.flow.core.root.utils.FileUtil;
import cc.autoapi.pucong.auto.flow.core.root.utils.ThreadPoolUtils;
import cc.autoapi.pucong.auto.flow.core.root.utils.ZipUtil;
import cc.autoapi.pucong.auto.flow.persistence.po.aop.ProjectAopInfoPo;
import cc.autoapi.pucong.auto.flow.persistence.po.aop.ProjectAopRulePo;
import cc.autoapi.pucong.auto.flow.persistence.repository.node.NodeInfoService;
import cc.autoapi.pucong.auto.flow.persistence.utils.UserRequest;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.ProjectAopRuleBeanConvert;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.*;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopFitterApiVo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopInfoVo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopRuleExecVo;
import cc.autoapi.pucong.auto.flow.provider.api.utils.ApiDesignUtils;
import cc.autoapi.pucong.auto.flow.provider.group.service.GroupInfoService;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.sun.org.apache.xalan.internal.lib.NodeInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;
import java.util.stream.Collectors;


/**
 * AOP信息 service实现类
 *
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Service
@Slf4j
public class AopInfoManager {

    @Autowired
    private NodeInfoService nodeInfoService;

    @Autowired
    private GroupInfoService groupInfoService;

    @Autowired
    private ProjectAopRuleBeanConvert projectAopRuleBeanConvert;


    public List<ProjectAopInfoVo> getProjectAopInfoList(ProjectAopInfoSelectDto dto) {
        List<ProjectAopInfoVo> projectAopInfos = projectAopInfoMapper.getProjectAopInfoList(dto);
        return projectAopInfos;
    }


    public ProjectAopInfoVo getProjectAopInfoById(String id) {
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(id);
        ProjectAopInfoVo projectAopInfoVo = projectAopInfoBeanConvert.do2vo(projectAopInfoPo);
        return projectAopInfoVo;
    }


    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int insertProjectAopInfo(ProjectAopInfoInsertDto dto) {
        // 项目下code唯一
        LambdaQueryWrapper<ProjectAopInfoPo> params = new LambdaQueryWrapper<>();
        params.eq(ProjectAopInfoPo::getProjectId, dto.getProjectId());
        params.eq(ProjectAopInfoPo::getAopCode, dto.getAopCode());
        Long i1 = projectAopInfoMapper.selectCount(params);
        if (i1 > 0) {
            throw new BusinessException("该编码已存在");
        }
        // 项目下code唯一
        LambdaQueryWrapper<ProjectApiInfo> params2 = new LambdaQueryWrapper<>();
        params2.eq(ProjectApiInfo::getProjectId, dto.getProjectId());
        params2.eq(ProjectApiInfo::getApiCode, dto.getAopCode());
        Long i2 = projectApiInfoMapper.selectCount(params2);
        if (i2 > 0) {
            throw new BusinessException("该编码在api中已存在");
        }
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoBeanConvert.dto2do(dto);
        String uuid = UUID.uuid();
        projectAopInfoPo.setUuid(uuid);
        projectAopInfoPo.setAopStatus(0);
        projectAopInfoPo.setCreateBy(UserRequest.getLoginUser().getUuid());
        projectAopInfoPo.setCreateTime(new Date());
        int i = projectAopInfoMapper.insert(projectAopInfoPo);
        return i;
    }


    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int updateProjectAopInfoById(String id, ProjectAopInfoUpdateDto dto) {
        ProjectAopInfoPo projectAopInfoPoUpdate = projectAopInfoBeanConvert.dto2do(dto);
        projectAopInfoPoUpdate.setUuid(id);
        int i = projectAopInfoMapper.updateById(projectAopInfoPoUpdate);

        LambdaQueryWrapper<ProjectAopRulePo> delete = new LambdaQueryWrapper<>();
        delete.eq(ProjectAopRulePo::getAopId, id);
        projectAopRuleMapper.delete(delete);
        return i;
    }


    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int batchDeleteProjectAopInfoByIds(List<String> ids) {
        int i = projectAopInfoMapper.deleteBatchIds(ids);
        // 删除匹配规则
        LambdaQueryWrapper<ProjectAopRulePo> params = new LambdaQueryWrapper<>();
        params.in(ProjectAopRulePo::getAopId, ids);
        projectAopRuleMapper.delete(params);
        return i;
    }


    public String getProjectAopDesignByAopId(String aopId) {
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(aopId);
        return projectAopInfoPo.getDesignJson();
    }


    public int updateProjectAopDesignInfoById(String id, ProjectAopDesignUpdateDto dto) {
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(id);
        ProjectAopInfoPo update = new ProjectAopInfoPo();
        update.setUuid(id);
        update.setDesignJson(dto.getApiJson());
        int i = projectAopInfoMapper.updateById(update);
        // 保存设计数据

        List<String> apiIds = new ArrayList<>();
        apiIds.add(id);

        LambdaQueryWrapper<ProjectApiNode> deleteNodeParams = new LambdaQueryWrapper<>();
        deleteNodeParams.eq(ProjectApiNode::getProjectId, projectAopInfoPo.getProjectId());
        deleteNodeParams.in(ProjectApiNode::getApiId, apiIds);
        projectApiNodeMapper.delete(deleteNodeParams);

        LambdaQueryWrapper<ProjectApiNodeRelation> deleteNodeRelationParams = new LambdaQueryWrapper<>();
        deleteNodeRelationParams.eq(ProjectApiNodeRelation::getProjectId, projectAopInfoPo.getProjectId());
        deleteNodeRelationParams.in(ProjectApiNodeRelation::getApiId, apiIds);
        projectApiNodeRelationMapper.delete(deleteNodeRelationParams);

        LambdaQueryWrapper<ProjectApiNodeParams> deleteProjectApiNodeParams = new LambdaQueryWrapper<>();
        deleteProjectApiNodeParams.eq(ProjectApiNodeParams::getProjectId, projectAopInfoPo.getProjectId());
        deleteProjectApiNodeParams.in(ProjectApiNodeParams::getApiId, apiIds);
        projectApiNodeParamsMapper.delete(deleteProjectApiNodeParams);

        List<ProjectApiNodeRelation> addRelateList = new ArrayList<>();
        List<ProjectApiNode> addNodeList = new ArrayList<>();
        List<ProjectApiNodeParams> addNodeParamsList = new ArrayList<>();
        UserJwt loginUser = UserRequest.getLoginUser();
        // 获取数据
        ApiDesignUtils.dealJson2List(dto.getApiJson(), projectAopInfoPo.getProjectId(), projectAopInfoPo.getUuid(), loginUser.getUuid(), addRelateList, addNodeList, addNodeParamsList);
        // 保存数据
        if (addNodeList.size() > 0) {
            projectApiNodeService.saveBatch(addNodeList);
        }
        if (addRelateList.size() > 0) {
            projectApiNodeRelationService.saveBatch(addRelateList);
        }
        if (addNodeParamsList.size() > 0) {
            projectApiNodeParamsService.saveBatch(addNodeParamsList);
        }
        // 重新发布
        ThreadPoolUtils.executor(() -> {
            ProjectInfo projectInfo = projectInfoMapper.selectById(projectAopInfoPo.getProjectId());
            if (projectInfo.getProjectStatus() == ProjectStatusEnum.已启动 && projectAopInfoPo.getAopStatus() == 1) {
                projectServersService.restartAop(projectAopInfoPo.getProjectId(), projectAopInfoPo.getUuid());
            }
        });
        return 1;
    }


    public int startProjectAopByAopId(String aopId) {
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(aopId);
        if (projectAopInfoPo != null) {
            // 修改状态为启用
            ProjectAopInfoPo update = new ProjectAopInfoPo();
            update.setUuid(aopId);
            update.setAopStatus(1);
            projectAopInfoMapper.updateById(update);
            // 重新发布
            ThreadPoolUtils.executor(() -> {
                ProjectInfo projectInfo = projectInfoMapper.selectById(projectAopInfoPo.getProjectId());
                if (projectInfo.getProjectStatus() == ProjectStatusEnum.已启动 && projectAopInfoPo.getAopStatus() == 1) {
                    projectServersService.restartAop(projectAopInfoPo.getProjectId(), projectAopInfoPo.getUuid());
                }
            });
        }
        return 0;
    }


    public int stopProjectAopByAopId(String aopId) {
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(aopId);
        if (projectAopInfoPo != null) {
            // 修改状态为停止
            ProjectAopInfoPo update = new ProjectAopInfoPo();
            update.setUuid(aopId);
            update.setAopStatus(0);
            projectAopInfoMapper.updateById(update);
            // 删除aop
            ThreadPoolUtils.executor(() -> {
                ProjectInfo projectInfo = projectInfoMapper.selectById(projectAopInfoPo.getProjectId());
                if (projectInfo.getProjectStatus() == ProjectStatusEnum.已启动 && projectAopInfoPo.getAopStatus() == 1) {
                    projectServersService.deleteAop(projectAopInfoPo.getProjectId(), projectAopInfoPo.getUuid());
                }
            });
        }
        return 0;
    }


    public Boolean checkProjectAopByAopId(String aopId) {
        LambdaQueryWrapper<ProjectApiNode> projectApiNodeParams = new LambdaQueryWrapper<>();
        projectApiNodeParams.eq(ProjectApiNode::getApiId, aopId);
        List<ProjectApiNode> projectApiNodes = projectApiNodeMapper.selectList(projectApiNodeParams);
        if (projectApiNodes.size() == 0) {
            throw new BusinessException("当前aop 没有节点设计");
        }
        LambdaQueryWrapper<ProjectApiNodeRelation> projectApiNodeRelationParams = new LambdaQueryWrapper<>();
        projectApiNodeRelationParams.eq(ProjectApiNodeRelation::getApiId, aopId);
        List<ProjectApiNodeRelation> projectApiNodeRelations = projectApiNodeRelationMapper.selectList(projectApiNodeRelationParams);

        List<ProjectApiNodeRelationExecDto> projectApiNodesRelationExec = projectApiNodeBeanConvert.doRelation2ExecVos(projectApiNodeRelations);
        List<ProjectApiNodeExecDto> projectApiNodesExec = projectApiNodeBeanConvert.do2ExecVos(projectApiNodes);

        String el = ApiDesignUtils.getEl(projectApiNodesExec, projectApiNodesRelationExec);
        boolean isValid = LiteFlowChainELBuilder.validate(el);
        return isValid;
    }


    public void exportProjectAopByAopId(HttpServletResponse response, String aopId) {
        JSONObject vo = new JSONObject();
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(aopId);
        if (projectAopInfoPo == null) {
            throw new BusinessException("传入参数错误");
        }
        vo.put("aopInfo", projectAopInfoPo);

        LambdaQueryWrapper<ProjectAopRulePo> paramsProjectAopRule = new LambdaQueryWrapper<>();
        paramsProjectAopRule.eq(ProjectAopRulePo::getAopId, aopId);
        List<ProjectAopRulePo> projectAopRulePos = projectAopRuleMapper.selectList(paramsProjectAopRule);
        vo.put("aopRules", projectAopRulePos);

        List<String> groupIds = new ArrayList<>();
        LambdaQueryWrapper<ProjectApiNode> params = new LambdaQueryWrapper<>();
        params.eq(ProjectApiNode::getApiId, aopId);
        List<ProjectApiNode> projectApiNodeList = projectApiNodeMapper.selectList(params);
        List<String> nodeIds = projectApiNodeList.stream().map(ProjectApiNode::getNodeId).collect(Collectors.toList());

        List<NodeInfo> nodeInfos = nodeInfoMapper.selectBatchIds(nodeIds);
        List<String> nodeIcoIds = nodeInfos.stream().map(NodeInfo::getNodeIcoId).collect(Collectors.toList());
        List<String> groupInfos2 = nodeInfos.stream().map(NodeInfo::getNodeGroupId).collect(Collectors.toList());
        groupIds.addAll(groupInfos2);

        // 图标信息、节点信息、jar依赖、脚本数据
        vo.put("nodes", nodeInfos);

        List<SysIcon> sysIcons = sysIconMapper.selectBatchIds(nodeIcoIds);
        vo.put("sysIcons", sysIcons);

        List<GroupInfo> groupInfos = groupInfoService.selectBatchIds(groupIds);
        vo.put("groupInfos", groupInfos);

        // 查询输入输出参数
        LambdaQueryWrapper<NodeParams> nodeParams = new LambdaQueryWrapper<>();
        nodeParams.in(NodeParams::getNodeId, nodeIds);
        List<NodeParams> nodeParamsList = nodeParamsMapper.selectList(nodeParams);
        vo.put("nodeParams", nodeParamsList);

        LambdaQueryWrapper<NodeJarFile> deleteJarParams = new LambdaQueryWrapper<>();
        deleteJarParams.in(NodeJarFile::getNodeId, nodeIds);
        List<NodeJarFile> nodeJarFiles = nodeJarFileMapper.selectList(deleteJarParams);

        vo.put("nodeJars", nodeJarFiles);

        String basicPath = ApplicationContextUtil.getTmpPath() + File.separatorChar + UUID.uuid();
        String filePath = basicPath + File.separatorChar + "node.json";
        FileUtil.writeToFile(filePath, vo);
        List<String> filePathList = new ArrayList<>();
        if (nodeJarFiles.size() > 0) {
            List<String> fileIds = nodeJarFiles.stream().map(NodeJarFile::getJarFileId).collect(Collectors.toList());
            List<SysFile> sysFiles = sysFileMapper.selectBatchIds(fileIds);
            // 复制jar依赖
            for (SysFile sysFile : sysFiles) {
                String path = basicPath + File.separatorChar + sysFile.getFileName();
                try {
                    FileUtils.copyFile(new File(sysFile.getPath()), new File(path));
                } catch (IOException e) {
                }
                filePathList.add(path);
            }
        }
        // 压缩
        filePathList.add(filePath);
        String zipFile = ZipUtil.toZip(filePathList);
        // 导出
        FileUtil.downLoadFile(zipFile, "aop_" + projectAopInfoPo.getAopName() + ".zip", response);
        // 删除缓存文件
        filePathList.add(zipFile);
        for (String s : filePathList) {
            FileUtil.deleteFile(s);
        }
    }


    public List<ProjectAopFitterApiVo> getFitterApiListByAopId(String aopId) {
        List<ProjectAopFitterApiVo> resules = new ArrayList<>();
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(aopId);
        if (projectAopInfoPo == null) {
            throw new BusinessException("传入参数错误");
        }
        ProjectInfo projectInfo = projectInfoMapper.selectById(projectAopInfoPo.getProjectId());
        // 查询规则
        LambdaQueryWrapper<ProjectAopRulePo> ruleParams = new LambdaQueryWrapper<>();
        ruleParams.eq(ProjectAopRulePo::getProjectId, projectAopInfoPo.getProjectId());
        ruleParams.eq(ProjectAopRulePo::getAopId, aopId);
        List<ProjectAopRulePo> projectAopRulePos = projectAopRuleMapper.selectList(ruleParams);
        List<ProjectAopRuleExecVo> ruleExecs = projectAopRuleBeanConvert.do2execVos(projectAopRulePos);

        LambdaQueryWrapper<ProjectApiInfo> paramsApi = new LambdaQueryWrapper<>();
        paramsApi.eq(ProjectApiInfo::getProjectId, projectAopInfoPo.getProjectId());
        paramsApi.orderByAsc(ProjectApiInfo::getSortIndex);
        List<ProjectApiInfo> projectApiInfos = projectApiInfoMapper.selectList(paramsApi);

        for (ProjectApiInfo projectApiInfo : projectApiInfos) {
            Boolean success = false;
            String urlKey = ApiDesignUtils.getUrlKey(projectInfo.getProjectCode(), projectApiInfo.getApiCode());
            for (ProjectAopRuleExecVo rule : ruleExecs) {
                success = rule.checkRule(urlKey);
                if (!success) {
                    break;
                }
            }
            if (success) {
                ProjectAopFitterApiVo vo = new ProjectAopFitterApiVo();
                vo.setUuid(projectApiInfo.getUuid());
                vo.setNodeName(projectApiInfo.getApiName());
                vo.setNodeType(1);
                vo.setUrlKey(urlKey);
                vo.setApiType(projectApiInfo.getApiType());
                vo.setParentId(projectApiInfo.getGroupId());
                vo.setServiceType(projectApiInfo.getServiceType());
                resules.add(vo);
            }
        }
        // 查询所属分组
        if (resules.size() > 0) {
            List<String> apiGroupIds = resules.stream().map(ProjectAopFitterApiVo::getParentId).collect(Collectors.toList());
            LambdaQueryWrapper<GroupInfo> paramsGroup = new LambdaQueryWrapper<>();
            paramsGroup.eq(GroupInfo::getGroupType, 2);
            paramsGroup.in(GroupInfo::getUuid, apiGroupIds);
            paramsGroup.orderByAsc(GroupInfo::getSortIndex);
            List<GroupInfo> groupInfos = groupInfoService.selectList(paramsGroup);
            for (GroupInfo groupInfo : groupInfos) {
                ProjectAopFitterApiVo vo = new ProjectAopFitterApiVo();
                vo.setUuid(groupInfo.getUuid());
                vo.setNodeName(groupInfo.getName());
                vo.setNodeType(0);
                vo.setParentId("");
                resules.add(vo);
            }
        }
        return resules;
    }


    public String insertProjectAopInfoByAopId(ProjectAopInfoInsertByAopDto dto) {
        String projectId = dto.getProjectId();
        String aopId = dto.getAopId();
        UserJwt loginUser = UserRequest.getLoginUser();
        Map<String, String> map = new HashMap<>();
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(aopId);
        String apiJson = projectAopInfoPo.getDesignJson();

        List<String> jsonIdList = ApiDesignUtils.getJsonIdList(apiJson);
        jsonIdList = new ArrayList<>(new HashSet<>(jsonIdList));
        for (String s : jsonIdList) {
            map.put(s, UUID.uuid());
        }
        for (String s : jsonIdList) {
            String newId = map.get(s);
            apiJson = apiJson.replaceAll(s, newId);
        }
        String uuid = UUID.uuid();
        projectAopInfoPo.setUuid(uuid);
        projectAopInfoPo.setProjectId(projectId);
        projectAopInfoPo.setAopName(projectAopInfoPo.getAopName() + " 副本");
        projectAopInfoPo.setAopCode(projectAopInfoPo.getAopCode() + "repeat");
        projectAopInfoPo.setCreateTime(new Date());
        projectAopInfoPo.setCreateBy(loginUser.getUuid());
        projectAopInfoPo.setAopStatus(0);
        projectAopInfoPo.setDesignJson(apiJson);
        // 查询aop规则
        LambdaQueryWrapper<ProjectAopRulePo> ruleParams = new LambdaQueryWrapper<>();
        ruleParams.eq(ProjectAopRulePo::getProjectId, projectAopInfoPo.getProjectId());
        ruleParams.eq(ProjectAopRulePo::getAopId, aopId);
        List<ProjectAopRulePo> projectAopRulePos = projectAopRuleMapper.selectList(ruleParams);
        for (ProjectAopRulePo projectAopRulePo : projectAopRulePos) {
            projectAopRulePo.setUuid(UUID.uuid());
            projectAopRulePo.setProjectId(projectId);
            projectAopRulePo.setAopId(projectAopInfoPo.getUuid());
        }
        List<ProjectApiNodeRelation> addRelateList = new ArrayList<>();
        List<ProjectApiNode> addNodeList = new ArrayList<>();
        List<ProjectApiNodeParams> addNodeParamsList = new ArrayList<>();
        // 获取数据
        ApiDesignUtils.dealJson2List(apiJson, projectId, projectAopInfoPo.getUuid(), loginUser.getUuid(), addRelateList, addNodeList, addNodeParamsList);
        // 保存数据
        projectAopInfoMapper.insert(projectAopInfoPo);
        if (projectAopRulePos.size() > 0) {
            projectAopRuleService.saveBatch(projectAopRulePos);
        }
        if (addNodeList.size() > 0) {
            projectApiNodeService.saveBatch(addNodeList);
        }
        if (addRelateList.size() > 0) {
            projectApiNodeRelationService.saveBatch(addRelateList);
        }
        if (addNodeParamsList.size() > 0) {
            projectApiNodeParamsService.saveBatch(addNodeParamsList);
        }
        return projectAopInfoPo.getUuid();
    }

    public void uploadAopInfo(MultipartFile file, String projectId) {
        String zipPath = ApplicationContextUtil.getTmpPath() + File.separator + UUID.getSerializNo() + ".zip";
        String zipUnPath = ApplicationContextUtil.getTmpPath() + File.separator + UUID.getSerializNo();
        Boolean b = FileUtil.uploadFile(file, zipPath);
        // 解压zip
        try {
            ZipUtil.unzip(zipPath, zipUnPath);
        } catch (IOException e) {
            throw new BusinessException("解压失败");
        }
        File file1 = new File(zipUnPath);
        File[] files = file1.listFiles();
        for (File file2 : files) {
            String name = file2.getName();
            if (name.endsWith(".json")) {
                // 获取json文件，
                String fileContent = FileUtil.readFileContent(file2.getAbsolutePath());
                JSONObject jsonObject = JSON.parseObject(fileContent);

                JSONObject aopInfo = jsonObject.getJSONObject("aopInfo");
                JSONArray aopRules = jsonObject.getJSONArray("aopRules");
                JSONArray nodeInfos = jsonObject.getJSONArray("nodes");
                JSONArray groupInfos = jsonObject.getJSONArray("groupInfos");
                JSONArray sysIcons = jsonObject.getJSONArray("sysIcons");
                JSONArray nodeParams = jsonObject.getJSONArray("nodeParams");
                JSONArray nodeJars = jsonObject.getJSONArray("nodeJars");

                ProjectAopInfoPo aopInfo2 = aopInfo.toJavaObject(ProjectAopInfoPo.class);
                aopInfo2.setAopStatus(0);
                aopInfo2.setProjectId(projectId);
                ProjectAopInfoPo projectAopInfoPo1 = projectAopInfoMapper.selectById(aopInfo2.getUuid());
                if (projectAopInfoPo1 == null) {
                    projectAopInfoMapper.insert(aopInfo2);
                } else {
                    projectAopInfoMapper.updateById(aopInfo2);
                }

                for (Object aopRule : aopRules) {
                    JSONObject aopRule2 = (JSONObject) aopRule;
                    ProjectAopRulePo aopRule3 = aopRule2.toJavaObject(ProjectAopRulePo.class);
                    aopRule3.setProjectId(projectId);
                    ProjectAopRulePo aopRule1 = projectAopRuleMapper.selectById(aopRule3.getUuid());
                    if (aopRule1 == null) {
                        projectAopRuleMapper.insert(aopRule3);
                    } else {
                        projectAopRuleMapper.updateById(aopRule3);
                    }
                }

                // 更新设计数据
                if (StringUtils.isNotBlank(aopInfo2.getDesignJson())) {
                    ProjectAopDesignUpdateDto designDto = new ProjectAopDesignUpdateDto();
                    designDto.setApiJson(aopInfo2.getDesignJson());
                    updateProjectAopDesignInfoById(aopInfo2.getUuid(), designDto);
                }

                for (Object nodeInfo : nodeInfos) {
                    JSONObject nodeInfo2 = (JSONObject) nodeInfo;
                    NodeInfo nodeInfo3 = nodeInfo2.toJavaObject(NodeInfo.class);
                    NodeInfo nodeInfo1 = nodeInfoMapper.selectById(nodeInfo3.getUuid());
                    if (nodeInfo1 == null) {
                        nodeInfoMapper.insert(nodeInfo3);
                    } else {
                        nodeInfoMapper.updateById(nodeInfo3);
                    }
                }

                for (Object groupInfo : groupInfos) {
                    JSONObject groupInfo2 = (JSONObject) groupInfo;
                    GroupInfo groupInfo3 = groupInfo2.toJavaObject(GroupInfo.class);
                    GroupInfo groupInfo1 = groupInfoService.selectById(groupInfo3.getUuid());
                    if (groupInfo1 == null) {
                        groupInfoService.insert(groupInfo3);
                    } else {
                        groupInfoService.updateById(groupInfo3);
                    }
                }

                for (Object sysIcon : sysIcons) {
                    JSONObject sysIcon2 = (JSONObject) sysIcon;
                    SysIcon sysIcon3 = sysIcon2.toJavaObject(SysIcon.class);
                    SysIcon sysIcon1 = sysIconMapper.selectById(sysIcon3.getUuid());
                    if (sysIcon1 == null) {
                        sysIconMapper.insert(sysIcon3);
                    } else {
                        sysIconMapper.updateById(sysIcon3);
                    }
                }

                for (Object nodeParam3 : nodeParams) {
                    JSONObject nodeParam2 = (JSONObject) nodeParam3;
                    NodeParams nodeParams1 = nodeParam2.toJavaObject(NodeParams.class);
                    NodeParams nodeParams2 = nodeParamsMapper.selectById(nodeParams1.getUuid());
                    if (nodeParams2 == null) {
                        nodeParamsMapper.insert(nodeParams1);
                    } else {
                        nodeParamsMapper.updateById(nodeParams1);
                    }
                }

                for (Object nodeParam3 : nodeJars) {
                    JSONObject nodeJar2 = (JSONObject) nodeParam3;
                    NodeJarFile nodeJar1 = nodeJar2.toJavaObject(NodeJarFile.class);
                    NodeJarFile nodeJars2 = nodeJarFileMapper.selectById(nodeJar1.getUuid());
                    // 获取jar
                    String jarFileId = nodeJar1.getJarFileId();
                    // 上传jar
                    String fileId = null;
                    for (File file3 : files) {
                        String name1 = file3.getName();
                        if (name1.endsWith(".jar") && name1.contains(jarFileId)) {
                            try {
                                SysFileUploadDto dto = new SysFileUploadDto();
                                dto.setBusinessId(nodeJar1.getUuid());
                                byte[] content = Files.readAllBytes(file3.toPath());
                                MultipartFile multipartFile = FileUtil.getMultipartFile(file3.getName(), Files.probeContentType(file3.toPath()), content);
                                SysFileUploadVo sysFileUploadVo = sysFileService.uploadFile(multipartFile, dto);
                                fileId = sysFileUploadVo.getUuid();
                            } catch (Exception e) {
                                log.error("转换文件失败", e);
                            }
                            break;
                        }
                    }
                    nodeJar1.setJarFileId(fileId);
                    if (nodeJars2 == null) {
                        nodeJarFileMapper.insert(nodeJar1);
                    } else {
                        // 删除文件
                        sysFileService.deleteFileById(nodeJars2.getJarFileId());
                        nodeJarFileMapper.updateById(nodeJar1);
                    }
                }
            }
        }
        FileUtil.delFile(zipPath);
        FileUtil.delFile(zipUnPath);
    }


    public String getProjectAopDesignEl(String aopId) {
        ProjectAopInfoPo projectAopInfoPo = projectAopInfoMapper.selectById(aopId);
        String projectId = projectAopInfoPo.getProjectId();

        LambdaQueryWrapper<ProjectApiNode> projectApiNodeParams = new LambdaQueryWrapper<>();
        projectApiNodeParams.eq(ProjectApiNode::getProjectId, projectId);
        projectApiNodeParams.eq(ProjectApiNode::getApiId, aopId);
        List<ProjectApiNode> projectApiNodes = projectApiNodeMapper.selectList(projectApiNodeParams);


        LambdaQueryWrapper<ProjectApiNodeRelation> projectApiNodeRelationParams = new LambdaQueryWrapper<>();
        projectApiNodeRelationParams.eq(ProjectApiNodeRelation::getProjectId, projectId);
        projectApiNodeRelationParams.eq(ProjectApiNodeRelation::getApiId, aopId);
        List<ProjectApiNodeRelation> projectApiNodeRelations = projectApiNodeRelationMapper.selectList(projectApiNodeRelationParams);

        List<ProjectApiNodeExecDto> projectApiNodesExec = projectApiNodeBeanConvert.do2ExecVos(projectApiNodes);
        List<ProjectApiNodeRelationExecDto> projectApiNodesRelationExec = projectApiNodeBeanConvert.doRelation2ExecVos(projectApiNodeRelations);

        String el = ApiDesignUtils.getEl(projectApiNodesExec, projectApiNodesRelationExec);
        return el;
    }
}
