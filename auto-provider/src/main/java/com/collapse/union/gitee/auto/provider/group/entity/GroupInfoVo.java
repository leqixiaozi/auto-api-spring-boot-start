package com.collapse.union.gitee.auto.provider.group.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-05-31
*/
@Data
public class GroupInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String name;

    /**
     * 类型 0节点 1api接口 3全局参数
     */
    private Integer groupType;

    private Integer sortIndex;

    private String createBy;

    private Date createTime;

}
