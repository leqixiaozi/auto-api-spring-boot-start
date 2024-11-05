package cc.autoapi.pucong.auto.flow.provider.aop.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-11-21
*/
@Data
@Schema(name = "项目aop 关联规则信息vo")
public class ProjectAopRuleVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="主键")
    private String uuid;

    @SchemaProperty(name ="项目id")
    private String projectId;

    @SchemaProperty(name ="aop id")
    private String aopId;

    @SchemaProperty(name = "类型 0:url正则匹配，1:选定匹配，2:排除匹配")
    private Integer aopType;

    @SchemaProperty(name ="匹配值")
    private String aopValue;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;

}
