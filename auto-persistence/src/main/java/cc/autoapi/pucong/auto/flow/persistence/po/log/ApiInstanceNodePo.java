package cc.autoapi.pucong.auto.flow.persistence.po.log;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 项目接口实例节点日志 po
 * @create 2024-10-07
 */
@Data
public class ApiInstanceNodePo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String uuid;

    /**
     * api id
     */
    private String apiId;

    /**
     * api node id
     */
    private String apiNodeId;

    /**
     * api 实例 id
     */
    private String apiInstanceId;

    /**
     * 节点名称
     */
    private String nodeName;

    /**
     * 节点标签
     */
    private String nodeTag;

    /**
     * 子流程实例id
     */
    private String processInstanceId;

    /**
     * 日志内容
     */
    private String logContent;

    /**
     * 节点源码
     */
    private String nodeScript;

    /**
     * 入参
     */
    private String paramsIn;

    /**
     * 出参
     */
    private String paramsOut;

    /**
     * 执行状态 0失败 1成功 2进行中 3未执行 4已跳过
     */
    private Integer exeStatus;

    /**
     * 开始执行时间
     */
    private Date exeStartTime;

    /**
     * 结束执行时间
     */
    private Date exeEndTime;

    /**
     * 创建时间
     */
    private Date createTime;

}
