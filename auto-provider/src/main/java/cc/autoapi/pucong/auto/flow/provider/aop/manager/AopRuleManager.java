package cc.autoapi.pucong.auto.flow.provider.aop.manager;


import cc.autoapi.pucong.auto.flow.core.root.utils.UUID;
import cc.autoapi.pucong.auto.flow.persistence.po.aop.ProjectAopRule;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.ProjectAopRuleBeanConvert;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopRuleInsertDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopRuleSelectDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopRuleUpdateDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopRuleVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


/**
 * 项目aop 关联规则信息 service实现类
 *
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Service
@Slf4j
public class AopRuleManager {

    @Autowired
    private ProjectAopRuleBeanConvert projectAopRuleBeanConvert;

    public List<ProjectAopRuleVo> getProjectAopRuleList(ProjectAopRuleSelectDto dto) {
        LambdaQueryWrapper<ProjectAopRule> params = new LambdaQueryWrapper<>();
        //项目id
        params.eq(StringUtils.isNotBlank(dto.getProjectId()), ProjectAopRule::getProjectId, dto.getProjectId())
                //aop id
                .eq(StringUtils.isNotBlank(dto.getAopId()), ProjectAopRule::getAopId, dto.getAopId());

        params.orderByAsc(ProjectAopRule::getSortIndex);
        List<ProjectAopRule> projectAopRules = projectAopRuleMapper.selectList(params);
        List<ProjectAopRuleVo> projectAopRuleVos = projectAopRuleBeanConvert.do2vos(projectAopRules);
        return projectAopRuleVos;
    }

    public ProjectAopRuleVo getProjectAopRuleById(String id) {
        ProjectAopRule projectAopRule = projectAopRuleMapper.selectById(id);
        ProjectAopRuleVo projectAopRuleVo = projectAopRuleBeanConvert.do2vo(projectAopRule);
        return projectAopRuleVo;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int insertProjectAopRule(ProjectAopRuleInsertDto dto) {
        ProjectAopRule projectAopRule = projectAopRuleBeanConvert.dto2do(dto);
        String uuid = UUID.uuid();
        projectAopRule.setUuid(uuid);
        int i = projectAopRuleMapper.insert(projectAopRule);
        return i;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int updateProjectAopRuleById(String id, ProjectAopRuleUpdateDto dto) {
        ProjectAopRule projectAopRuleUpdate = projectAopRuleBeanConvert.dto2do(dto);
        projectAopRuleUpdate.setUuid(id);
        int i = projectAopRuleMapper.updateById(projectAopRuleUpdate);
        return i;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int batchDeleteProjectAopRuleByIds(List<String> ids) {
        int i = projectAopRuleMapper.deleteBatchIds(ids);
        return i;
    }
}
