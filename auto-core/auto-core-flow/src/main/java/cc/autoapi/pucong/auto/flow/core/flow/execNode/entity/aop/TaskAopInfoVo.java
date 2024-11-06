package cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.aop;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class TaskAopInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String aopName;

    /**
     * api id
     */
    private String apiId;

    /**
     * 类型 0前置执行 1后置执行
     */
    private Integer aopPosition;
}
