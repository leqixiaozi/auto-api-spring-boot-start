package com.collapse.union.gitee.auto.provider.log.entity.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 项目api实例 vo
 * @create 2024-10-07
 */
@Data
public class ApiInstanceDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String apiId;

    private String apiParamsIn;

    private String apiParamsOut;

    private String valueJson;

    private String logContent;

    private Date exeStartTime;

    private Date exeEndTime;
    /**
     * 执行时差
     */
    private String exeTime;
    /**
     * 执行状态 0失败 1成功 2进行中
     */
    private Integer exeStatus;

    private Date createTime;

}
