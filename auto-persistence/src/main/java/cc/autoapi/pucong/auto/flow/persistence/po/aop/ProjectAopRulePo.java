package cc.autoapi.pucong.auto.flow.persistence.po.aop;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * aop 关联规则信息
 *
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class ProjectAopRulePo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String aopId;
    /**
     * 类型 0:url正则匹配，1:选定匹配，2:排除匹配
     */
    private Integer aopType;
    /**
     * 匹配值
     */
    private String aopValue;

    private Date createTime;
}
