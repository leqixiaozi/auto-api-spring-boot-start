package cc.autoapi.pucong.auto.flow.provider.aop.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-11-21
*/
@Data
@Schema(name = "项目AOP信息vo")
public class ProjectAopInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="主键")
    private String uuid;

    @SchemaProperty(name ="项目id")
    private String projectId;

    @SchemaProperty(name ="aop名称")
    private String aopName;

    @SchemaProperty(name ="aop编码")
    private String aopCode;

    @SchemaProperty(name ="描述")
    private String aopDesc;

    @SchemaProperty(name = "类型 0前置执行 1后置执行")
    private Integer aopPosition;

    @SchemaProperty(name = "状态 0禁用 1启用")
    private Integer aopStatus;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;

    @SchemaProperty(name ="创建人")
    private String createBy;

    @SchemaProperty(name ="创建时间")
    private Date createTime;
}
