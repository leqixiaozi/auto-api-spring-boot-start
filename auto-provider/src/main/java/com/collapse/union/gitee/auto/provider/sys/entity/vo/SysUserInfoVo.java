package com.collapse.union.gitee.auto.provider.sys.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
* @author pucong
* @company gitee.com/pucong
* @create 2020-12-01
*/
@Data
@Schema(name = "用户基础信息 vo")
public class SysUserInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="主键")
    private String uuid;

    @SchemaProperty(name ="账号")
    private String loginName;

    @SchemaProperty(name ="姓名")
    private String userName;

    @SchemaProperty(name ="邮箱")
    private String userEmail;

    @SchemaProperty(name ="手机号")
    private String userPhone;

    @SchemaProperty(name ="状态")
    private UserStatusEnum status;

    @SchemaProperty(name ="注册日期")
    private Date createTime;

    @SchemaProperty(name ="创建人id")
    private String createBy;

    @SchemaProperty(name ="创建人id path")
    private String createByPath;

    @SchemaProperty(name ="创建人")
    private String createByName;
}
