package com.collapse.union.gitee.auto.persistence.po.api;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author pucong
 * @description 接口信息 cover
 * @create 2024-09-24
 */
@Mapper(componentModel = "spring")
public interface ApiExecConvert {

    ApiExecConvert INSTANCE = Mappers.getMapper(ApiExecConvert.class);
}
