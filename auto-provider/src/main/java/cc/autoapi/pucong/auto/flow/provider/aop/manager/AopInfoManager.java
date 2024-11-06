package cc.autoapi.pucong.auto.flow.provider.aop.manager;


import cc.autoapi.pucong.auto.flow.core.root.utils.ThreadPoolUtils;
import cc.autoapi.pucong.auto.flow.core.root.utils.UUID;
import cc.autoapi.pucong.auto.flow.persistence.po.aop.ProjectAopInfoPo;
import cc.autoapi.pucong.auto.flow.persistence.po.aop.ProjectAopRulePo;
import cc.autoapi.pucong.auto.flow.persistence.repository.node.NodeInfoService;
import cc.autoapi.pucong.auto.flow.persistence.utils.UserRequest;
import cc.autoapi.pucong.auto.flow.persistence.utils.jdbc.DatabaseUtils;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.ProjectAopInfoBeanConvert;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopInfoInsertDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopInfoSelectDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopInfoUpdateDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopFitterApiVo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopInfoVo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopRuleExecVo;
import cc.autoapi.pucong.auto.flow.provider.api.utils.ApiDesignUtils;
import cc.autoapi.pucong.auto.flow.provider.group.service.GroupInfoService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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


    public List<ProjectAopInfoVo> getProjectAopInfoList(ProjectAopInfoSelectDto dto) {
        List<Object> params = new ArrayList<>();
        StringBuffer sqlBf = new StringBuffer();
        sqlBf.append("select * from auto_flow_aop_info where 1=1 ");
        if (StringUtils.isNotBlank(dto.getKeywords())) {
            sqlBf.append(" and aop_name like ? ");
            params.add("%" + dto.getKeywords() + "%");
        }
        if (dto.getAopPosition() != null) {
            sqlBf.append(" and aop_position = ? ");
            params.add(dto.getAopPosition());
        }
        if (dto.getAopStatus() != null) {
            sqlBf.append(" and aop_status = ? ");
            params.add(dto.getAopStatus());
        }
        sqlBf.append(" order by create_time asc");
        List<ProjectAopInfoVo> projectAopInfos = DatabaseUtils.execQueryListSql(params, sqlBf.toString(), ProjectAopInfoVo.class);
        return projectAopInfos;
    }


    public ProjectAopInfoVo getProjectAopInfoById(String id) {
        List<Object> params = new ArrayList<>();
        StringBuffer sqlBf = new StringBuffer();
        sqlBf.append("select * from auto_flow_aop_info where 1=1 and uuid = ?");
        params.add(id);
        ProjectAopInfoVo aopInfoVo = DatabaseUtils.execQueryOneSql(params, sqlBf.toString(), ProjectAopInfoVo.class);
        return aopInfoVo;
    }


    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int insertProjectAopInfo(ProjectAopInfoInsertDto dto) {
        ProjectAopInfoPo projectAopInfoPo = ProjectAopInfoBeanConvert.INSTANCE.dto2do(dto);
        String uuid = UUID.uuid();
        projectAopInfoPo.setUuid(uuid);
        projectAopInfoPo.setAopStatus(0);
        projectAopInfoPo.setCreateBy(UserRequest.getLoginUser().getUuid());
        projectAopInfoPo.setCreateTime(new Date());
        Integer i = DatabaseUtils.saveAuto("auto_flow_aop_info", projectAopInfoPo);
        return i;
    }


    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int updateProjectAopInfoById(String id, ProjectAopInfoUpdateDto dto) {
        ProjectAopInfoPo projectAopInfoPoUpdate = ProjectAopInfoBeanConvert.INSTANCE.dto2do(dto);
        projectAopInfoPoUpdate.setUuid(id);
        Integer i = DatabaseUtils.updateAutoById("auto_flow_aop_info", projectAopInfoPoUpdate);

        StringBuffer sqlBf = new StringBuffer();
        sqlBf.append("delete from auto_flow_aop_rule where aop_id = ? ");
        List<Object> params = new ArrayList<>();
        params.add(id);
        DatabaseUtils.execSql(params, sqlBf.toString(), Integer.class);
        return i;
    }


    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int batchDeleteProjectAopInfoByIds(List<String> ids) {
        if (ids == null || ids.size() < 1) {
            return 0;
        }
        StringBuffer sqlBf = new StringBuffer();
        sqlBf.append("delete from auto_flow_aop_info where uuid in (");
        for (int i = 0; i < ids.size(); i++) {
            sqlBf.append("?,");
        }
        sqlBf.deleteCharAt(sqlBf.length() - 1);
        sqlBf.append(")");
        List<Object> params = new ArrayList<>();
        params.addAll(ids);

        DatabaseUtils.execSql(params, sqlBf.toString(), Integer.class);

        // 删除匹配规则
        StringBuffer sqlBf2 = new StringBuffer();
        sqlBf2.append("delete from auto_flow_aop_rule where aop_id in (");
        for (int i = 0; i < ids.size(); i++) {
            sqlBf.append("?,");
        }
        sqlBf2.deleteCharAt(sqlBf.length() - 1);
        sqlBf2.append(")");
        List<Object> params2 = new ArrayList<>();
        params2.addAll(ids);

        DatabaseUtils.execSql(params2, sqlBf2.toString(), Integer.class);
        return ids.size();
    }

    public int startProjectAopByAopId(String aopId) {
        ProjectAopInfoVo projectAopInfoById = getProjectAopInfoById(aopId);
        if (projectAopInfoById != null) {
            // 修改状态为启用
            StringBuffer sqlBf = new StringBuffer();
            sqlBf.append("update auto_flow_aop_rule  set aop_status = 1 where uuid = ? ");
            List<Object> params = new ArrayList<>();
            params.add(aopId);
            DatabaseUtils.execSql(params, sqlBf.toString(), Integer.class);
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
        ProjectAopInfoVo projectAopInfoById = getProjectAopInfoById(aopId);
        if (projectAopInfoById != null) {
            // 修改状态为禁用
            StringBuffer sqlBf = new StringBuffer();
            sqlBf.append("update auto_flow_aop_rule  set aop_status = 0 where uuid = ? ");
            List<Object> params = new ArrayList<>();
            params.add(aopId);
            DatabaseUtils.execSql(params, sqlBf.toString(), Integer.class);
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

}
