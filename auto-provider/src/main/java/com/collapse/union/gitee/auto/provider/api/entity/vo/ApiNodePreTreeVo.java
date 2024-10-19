package com.collapse.union.gitee.auto.provider.api.entity.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * api pre tree 关联节点信息vo
 * @author pucong
 * @description api 关联节点信息 vo
 * @create 2024-09-24
 */
@Data
public class ApiNodePreTreeVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String nodeName;

    private String nodeCode;

    private String parentId;

    private String desc;
    /**
     * 输入参数可自定义
     */
    private Boolean paramInAuto;
    /**
     * 类型 0参数 1节点
     */
    private Integer treeType;

    private List<ApiNodeParamsInVo> paramsInList;

    private List<ApiNodeParamsOutVo> paramsOutList;

}
