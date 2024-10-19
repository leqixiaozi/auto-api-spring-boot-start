package com.collapse.union.gitee.auto.provider.api.entity;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author pucong
 * @description api节点参数信息 cover
 * @create 2024-09-24
 */
@Mapper(componentModel = "spring")
public interface ApiNodeParamsConvert {

    ApiNodeParamsConvert INSTANCE = Mappers.getMapper(ApiNodeParamsConvert.class);

}
