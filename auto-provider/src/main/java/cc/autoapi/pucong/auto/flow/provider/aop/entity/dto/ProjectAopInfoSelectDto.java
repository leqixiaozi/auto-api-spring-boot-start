package cc.autoapi.pucong.auto.flow.provider.aop.entity.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class ProjectAopInfoSelectDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String keywords;
    /**
     * 类型 0前置执行 1后置执行
     */
    private Integer aopPosition;
    /**
     * 状态 0禁用 1启用
     */
    private Integer aopStatus;

}
