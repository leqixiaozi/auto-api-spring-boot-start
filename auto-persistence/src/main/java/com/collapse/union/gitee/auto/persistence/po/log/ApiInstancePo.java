package com.collapse.union.gitee.auto.persistence.po.log;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 项目api实例 po
 * @create 2024-10-07
 */
@Data
public class ApiInstancePo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String uuid;

    /**
     * api id
     */
    private String apiId;

    /**
     * 入参
     */
    private String apiParamsIn;

    /**
     * 出参
     */
    private String apiParamsOut;

    /**
     * json 设计信息
     */
    private String valueJson;

    /**
     * 日志内容
     */
    private String logContent;

    /**
     * 结束执行时间
     */
    private Date exeStartTime;

    /**
     * 开始执行时间
     */
    private Date exeEndTime;

    /**
     * 执行状态 0失败 1成功 2进行中 3未开始
     */
    private Integer exeStatus;

    /**
     * 创建时间
     */
    private Date createTime;

}
