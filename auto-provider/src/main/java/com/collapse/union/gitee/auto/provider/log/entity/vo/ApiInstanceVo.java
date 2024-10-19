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
public class ApiInstanceVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String apiId;

    private Date exeStartTime;

    private Date exeEndTime;

    private Integer exeStatus;

    private Date createTime;

}
