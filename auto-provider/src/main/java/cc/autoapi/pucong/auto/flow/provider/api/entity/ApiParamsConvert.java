package cc.autoapi.pucong.auto.flow.provider.api.entity;

import cc.autoapi.pucong.auto.flow.persistence.po.api.ApiParamsPo;
import cc.autoapi.pucong.auto.flow.provider.api.entity.vo.ApiParamsVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author pucong
 * @description api参数信息 cover
 * @create 2024-09-24
 */
@Mapper(componentModel = "spring")
public interface ApiParamsConvert {

    ApiParamsConvert INSTANCE = Mappers.getMapper(ApiParamsConvert.class);

    List<ApiParamsVo> po2vos(List<ApiParamsPo> apiParamss);
}
