package com.collapse.union.gitee.auto.provider.api.entity.vo;

import com.alibaba.fastjson2.JSONArray;
import lombok.Data;

import java.io.Serializable;

/**
 * ai 设计 tools call vo
 * @author pucong
 * @description 接口信息 vo
 * @create 2024-09-24
 */
@Data
public class ApiDesignAiVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private JSONArray callTools;

    private Boolean finish;

}
