package com.collapse.union.gitee.auto.persistence.bo.log;


import lombok.Data;

import java.io.Serializable;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-10-11 13:39
 **/
@Data
public class LogInsertDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String apiInstanceId;

    private String apiNodeInstanceId;

    private String msg;
}
