package cc.autoapi.pucong.auto.flow.persistence.po.aop;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * AOP信息
 *
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class ProjectAopInfoPo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String aopName;

    /**
     * api id
     */
    private String apiId;

    private String aopDesc;
    /**
     * 类型 0前置执行 1后置执行
     */
    private Integer aopPosition;
    /**
     * 状态 0禁用 1启用
     */
    private Integer aopStatus;

    private Integer sortIndex;

    private String createBy;

    private Date createTime;

}
