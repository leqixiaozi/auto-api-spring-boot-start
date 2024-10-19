package com.collapse.union.gitee.auto.provider.log.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api实例 节点参数信息 updateDto
 * @create 2024-10-07
 */
@Data
@Schema(name = "api实例 节点参数信息 修改 Dto")
public class ApiInstanceNodeParamsUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "主键")
    private String uuid;

    @SchemaProperty(name = "api id")
    private String apiId;

    @SchemaProperty(name = "项目api的节点 id")
    private String apiNodeId;

    @SchemaProperty(name = "api 实例 id")
    private String apiInstanceId;

    @SchemaProperty(name = "参数编码")
    private String paramCode;

    @SchemaProperty(name = "参数值")
    private String paramValue;

    @SchemaProperty(name = "是否是流程返回值")
    private Integer returnValue;

    @SchemaProperty(name = "数据类型 0数字 1字符串 2布尔 3时间")
    private Integer dateType;

    @SchemaProperty(name = "类型 0输入参数 1输出参数")
    private Integer paramType;

    @SchemaProperty(name = "是否必填")
    private Integer needValue;

    @SchemaProperty(name = "描述")
    private String paramDesc;

}
