package com.collapse.union.gitee.auto.provider.log.entity.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 项目接口实例节点日志 vo
 * @create 2024-10-07
 */
@Data
public class ApiInstanceNodeDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String apiId;

    private String apiNodeId;

    private String apiInstanceId;

    private String nodeName;

    private String nodeTag;

    private String processInstanceId;

    private String logContent;

    private String nodeScript;

    private String paramsIn;

    private String paramsOut;

    private Integer exeStatus;

    private Date exeStartTime;

    private Date exeEndTime;

    private String exeTime;

    private Date createTime;


}
