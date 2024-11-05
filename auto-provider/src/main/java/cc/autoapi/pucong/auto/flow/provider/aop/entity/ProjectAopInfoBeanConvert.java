package cc.autoapi.pucong.auto.flow.provider.aop.entity;

import cc.autoapi.pucong.auto.flow.persistence.po.aop.ProjectAopInfo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopInfoInsertDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopInfoSelectDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.dto.ProjectAopInfoUpdateDto;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopExecVo;
import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopInfoVo;
import org.mapstruct.Mapper;

import java.util.List;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-11-21
*/
@Mapper(componentModel = "spring")
public interface ProjectAopInfoBeanConvert {

    /**
     * dto转do
     * @param projectAopInfoDto
     * @return
     */
    ProjectAopInfo dto2do(ProjectAopInfoUpdateDto projectAopInfoDto);

    /**
     * dto转do
     * @param projectAopInfoDto
     * @return
     */
    ProjectAopInfo dto2do(ProjectAopInfoSelectDto projectAopInfoDto);

    /**
     * dto转do
     * @param projectAopInfoDto
     * @return
     */
    ProjectAopInfo dto2do(ProjectAopInfoInsertDto projectAopInfoDto);


    /**
     * do转dto
     * @param projectAopInfo
     * @return
     */
    ProjectAopInfoVo do2vo(ProjectAopInfo projectAopInfo);


    /**
     * list<do>转list<vo>
     * @param projectAopInfos
     * @return
     */
    List<ProjectAopInfoVo> do2vos(List<ProjectAopInfo> projectAopInfos);

    ProjectAopExecVo dto2ExecVo(ProjectAopInfo projectAopInfo);
}
