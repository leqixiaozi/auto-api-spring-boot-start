package com.collapse.union.gitee.auto.provider.log.entity.qo;


import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 项目api实例 qo
 * @create 2024-10-07
 */
@Data

public class ApiInstanceQo implements Serializable {

    private static final long serialVersionUID = 1L;

    
    private String apiId;

    
    private Date exeStartTime;

    
    private Date exeEndTime;

    
    private Integer exeStatus;
}
