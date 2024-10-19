package com.collapse.union.gitee.auto.persistence.bo.jwt;

import lombok.Data;

import java.io.Serializable;

/**
 * @author 效验结果集
 * @date 2020.08.21
 * @description
 */
@Data
public class CheckResult implements Serializable {

	private static final long serialVersionUID = 1L;

	public boolean success;

	public Claims claims;

	public String errCode;
}
