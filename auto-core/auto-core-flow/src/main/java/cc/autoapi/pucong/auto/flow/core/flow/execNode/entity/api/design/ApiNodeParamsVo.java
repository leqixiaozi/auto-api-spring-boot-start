package cc.autoapi.pucong.auto.flow.core.flow.execNode.entity.api.design;

import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description api节点参数信息 vo
 * @create 2024-09-24
 */
@Data
public class ApiNodeParamsVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 项目api的节点 id
     */
    private String apiNodeId;

    /**
     * 参数编码
     */
    private String paramCode;

    /**
     * 参数类型 0静态值 1前置接口返回值 2全局参数
     */
    private Integer paramDataType;

    /**
     * 类型 0输入参数 1输出参数
     */
    private Integer paramType;

    /**
     * 数据类型 0数字 1字符串 2布尔 3时间
     */
    private Integer dateType;

    /**
     * 请求参数位置 0path 1query 2body 3header
     */
    private Integer paramPosition;

    /**
     * 参数值
     */
    private String paramValue;

    private Boolean returnValue;

    private Boolean isBreakParams;

    /**
     * 是否必填
     */
    private Boolean needValue;

    /**
     * 描述
     */
    private String paramDesc;

}
