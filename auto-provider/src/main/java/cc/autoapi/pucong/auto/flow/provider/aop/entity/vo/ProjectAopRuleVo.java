package cc.autoapi.pucong.auto.flow.provider.aop.entity.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class ProjectAopRuleVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String aopId;
    /**
     * 类型 0:url正则匹配，1:选定匹配，2:排除匹配
     */
    private Integer aopType;

    private String aopValue;
}
