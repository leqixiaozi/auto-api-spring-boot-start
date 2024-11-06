package cc.autoapi.pucong.auto.flow.provider.aop.entity.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 项目AOP 符合规则服务 vo
 *
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class ProjectAopFitterApiVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String nodeName;

    private String parentId;
    /**
     * 类型 0分类 1项目api
     */
    private Integer nodeType;
}
