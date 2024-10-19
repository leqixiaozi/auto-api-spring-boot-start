package com.collapse.union.gitee.auto.provider.log.entity.qo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import java.util.Date;

/**
 * @author pucong
 * @description 项目接口实例节点日志 qo
 * @create 2024-10-07
 */
@Data
@Schema(name = "项目接口实例节点日志 查询 qo")
public class ApiInstanceNodeQo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "api id")
    private String apiId;

    @SchemaProperty(name = "api node id")
    private String apiNodeId;

    @SchemaProperty(name = "api 实例 id")
    private String apiInstanceId;
}
