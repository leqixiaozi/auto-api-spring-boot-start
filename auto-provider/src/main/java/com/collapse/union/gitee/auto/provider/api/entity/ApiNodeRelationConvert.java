package com.collapse.union.gitee.auto.provider.api.entity;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author pucong
 * @description api节点关系 cover
 * @create 2024-09-24
 */
@Mapper(componentModel = "spring")
public interface ApiNodeRelationConvert {

    ApiNodeRelationConvert INSTANCE = Mappers.getMapper(ApiNodeRelationConvert.class);

}
