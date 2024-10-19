package com.collapse.union.gitee.auto.provider.log.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 项目api实例 vo
 * @create 2024-10-07
 */
@Data
@Schema(name = "项目api实例 详情vo")
public class ApiInstanceDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name = "主键")
    private String uuid;

    @SchemaProperty(name = "api id")
    private String apiId;

    @SchemaProperty(name = "入参")
    private String apiParamsIn;

    @SchemaProperty(name = "出参")
    private String apiParamsOut;

    @SchemaProperty(name = "json 设计信息")
    private String valueJson;

    @SchemaProperty(name = "日志内容")
    private String logContent;

    @SchemaProperty(name = "结束执行时间")
    private Date exeStartTime;

    @SchemaProperty(name = "开始执行时间")
    private Date exeEndTime;

    @SchemaProperty(name = "执行时差")
    private String exeTime;

    @SchemaProperty(name = "执行状态 0失败 1成功 2进行中")
    private Integer exeStatus;

    @SchemaProperty(name = "创建时间")
    private Date createTime;

}
