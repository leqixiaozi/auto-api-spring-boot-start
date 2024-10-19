package com.collapse.union.gitee.auto.persistence.po.sys;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-05-31
*/
@Data
public class GroupInfoPo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String name;

    private Integer groupType;

    private Integer sortIndex;

    private String createBy;

    private Date createTime;

}
