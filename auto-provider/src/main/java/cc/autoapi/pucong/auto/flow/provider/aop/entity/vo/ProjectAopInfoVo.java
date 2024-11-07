package cc.autoapi.pucong.auto.flow.provider.aop.entity.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class ProjectAopInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String aopName;

    private String aopDesc;

    /**
     * api id
     */
    private String apiId;

    private String apiName;

    private Integer aopPosition;

    private Integer aopStatus;

    private String createBy;

    private Date createTime;
}
