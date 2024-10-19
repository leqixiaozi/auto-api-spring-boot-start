package com.collapse.union.gitee.auto.provider.log.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import java.util.Date;

/**
 * @author pucong
 * @description 项目接口实例节点日志 updateDto
 * @create 2024-10-07
 */
@Data
@Schema(name = "项目接口实例节点日志 修改 Dto")
public class ApiInstanceNodeUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "主键")
    private String uuid;

    @SchemaProperty(name = "api id")
    private String apiId;

    @SchemaProperty(name = "api node id")
    private String apiNodeId;

    @SchemaProperty(name = "api 实例 id")
    private String apiInstanceId;

    @SchemaProperty(name = "节点名称")
    private String nodeName;

    @SchemaProperty(name = "节点标签")
    private String nodeTag;

    @SchemaProperty(name = "子流程实例id")
    private String processInstanceId;

    @SchemaProperty(name = "日志内容")
    private String logContent;

    @SchemaProperty(name = "节点源码")
    private String nodeScript;

    @SchemaProperty(name = "入参")
    private String paramsIn;

    @SchemaProperty(name = "出参")
    private String paramsOut;

    @SchemaProperty(name = "执行状态 0失败 1成功 2进行中")
    private Integer exeStatus;

    @SchemaProperty(name = "开始执行时间")
    private Date exeStartTime;

    @SchemaProperty(name = "结束执行时间")
    private Date exeEndTime;

    @SchemaProperty(name = "创建时间")
    private Date createTime;

}
