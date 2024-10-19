package com.collapse.union.gitee.auto.provider.log.entity;

import com.collapse.union.gitee.auto.persistence.po.log.ApiInstanceNodePo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceNodeDetailVo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceNodeVo;
import com.collapse.union.gitee.auto.provider.log.entity.dto.ApiInstanceNodeUpdateDto;
import com.collapse.union.gitee.auto.provider.log.entity.qo.ApiInstanceNodeQo;
import com.collapse.union.gitee.auto.provider.log.entity.dto.ApiInstanceNodeAddDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author pucong
 * @description 项目接口实例节点日志 cover
 * @create 2024-10-07
 */
@Mapper(componentModel = "spring")
public interface ApiInstanceNodeConvert {

    ApiInstanceNodeConvert INSTANCE = Mappers.getMapper(ApiInstanceNodeConvert.class);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ApiInstanceNodePo dto2po(ApiInstanceNodeUpdateDto dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ApiInstanceNodePo dto2po(ApiInstanceNodeQo dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ApiInstanceNodePo dto2po(ApiInstanceNodeAddDto dto);


    /**
     * do转dto
     * @param apiInstanceNode
     * @return
     */
    ApiInstanceNodeVo po2vo(ApiInstanceNodePo apiInstanceNode);


    /**
     * list<po>转list<vo>
     * @param apiInstanceNodes
     * @return
     */
    List<ApiInstanceNodeVo> po2vos(List<ApiInstanceNodePo> apiInstanceNodes);

    ApiInstanceNodeDetailVo po2Detailvo(ApiInstanceNodePo apiInstanceNode);
}
