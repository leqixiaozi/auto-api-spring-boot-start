package com.collapse.union.gitee.auto.provider.api.entity;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author pucong
 * @description api 关联节点信息 cover
 * @create 2024-09-24
 */
@Mapper(componentModel = "spring")
public interface ApiNodeConvert {

    ApiNodeConvert INSTANCE = Mappers.getMapper(ApiNodeConvert.class);

}
