package com.collapse.union.gitee.auto.provider.api.entity.qo;

import lombok.Data;

import java.io.Serializable;

/**
 * api 关联节点信息 查询 qo
 *
 * @author pucong
 * @description api 关联节点信息 qo
 * @create 2024-09-24
 */
@Data
public class ApiNodeQo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nodeName;
}
