package cc.autoapi.pucong.auto.flow.provider.aop.entity;

import cc.autoapi.pucong.auto.flow.persistence.po.aop.ProjectAopRule;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopRuleInsertDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopRuleSelectDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopRuleUpdateDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopRuleExecVo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopRuleVo;
import org.mapstruct.Mapper;

import java.util.List;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-11-21
*/
@Mapper(componentModel = "spring")
public interface ProjectAopRuleBeanConvert {

    /**
     * dto转do
     * @param projectAopRuleDto
     * @return
     */
    ProjectAopRule dto2do(ProjectAopRuleUpdateDto projectAopRuleDto);

    /**
     * dto转do
     * @param projectAopRuleDto
     * @return
     */
    ProjectAopRule dto2do(ProjectAopRuleSelectDto projectAopRuleDto);

    /**
     * dto转do
     * @param projectAopRuleDto
     * @return
     */
    ProjectAopRule dto2do(ProjectAopRuleInsertDto projectAopRuleDto);


    /**
     * do转dto
     * @param projectAopRule
     * @return
     */
    ProjectAopRuleVo do2vo(ProjectAopRule projectAopRule);


    /**
     * list<do>转list<vo>
     * @param projectAopRules
     * @return
     */
    List<ProjectAopRuleVo> do2vos(List<ProjectAopRule> projectAopRules);

    List<ProjectAopRuleExecVo> do2execVos(List<ProjectAopRule> projectAopRules);
}
