package com.collapse.union.gitee.auto.provider.api.entity.qo;

import com.collapse.union.gitee.auto.core.root.selfenum.CommonBoolenEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 接口信息 qo
 * @create 2024-09-24
 */
@Data
public class ApiInfoQo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String apiName;

    private String groupId;

    private CommonBoolenEnum apiStatus;
}
