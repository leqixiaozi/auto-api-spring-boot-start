package com.collapse.union.gitee.auto.provider.log.entity;

import com.collapse.union.gitee.auto.persistence.po.log.ApiInstancePo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceDetailVo;
import com.collapse.union.gitee.auto.provider.log.entity.vo.ApiInstanceVo;
import com.collapse.union.gitee.auto.provider.log.entity.dto.ApiInstanceUpdateDto;
import com.collapse.union.gitee.auto.provider.log.entity.qo.ApiInstanceQo;
import com.collapse.union.gitee.auto.provider.log.entity.dto.ApiInstanceAddDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author pucong
 * @description 项目api实例 cover
 * @create 2024-10-07
 */
@Mapper(componentModel = "spring")
public interface ApiInstanceConvert {

    ApiInstanceConvert INSTANCE = Mappers.getMapper(ApiInstanceConvert.class);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ApiInstancePo dto2po(ApiInstanceUpdateDto dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ApiInstancePo dto2po(ApiInstanceQo dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ApiInstancePo dto2po(ApiInstanceAddDto dto);


    /**
     * do转dto
     * @param apiInstance
     * @return
     */
    ApiInstanceVo po2vo(ApiInstancePo apiInstance);


    /**
     * list<po>转list<vo>
     * @param apiInstances
     * @return
     */
    List<ApiInstanceVo> po2vos(List<ApiInstancePo> apiInstances);

    ApiInstanceDetailVo po2Detailvo(ApiInstancePo apiInstance);
}
