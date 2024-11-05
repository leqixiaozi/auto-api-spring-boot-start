package cc.autoapi.pucong.auto.flow.provider.aop.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
* @author pucong
 * @url https://gitee.com/pucong
* @create 2023-11-21
*/
@Data
@Schema(name = "项目aop 关联规则信息 新增 dto")
public class ProjectAopRuleInsertDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    @SchemaProperty(name ="项目id")
    private String projectId;

    @NotBlank
    @SchemaProperty(name ="aop id")
    private String aopId;

    @NotNull
    @SchemaProperty(name = "类型 0:url正则匹配，1:选定匹配，2:排除匹配")
    private Integer aopType;

    @NotBlank
    @SchemaProperty(name ="匹配值")
    private String aopValue;

    @SchemaProperty(name = "排序号")
    private Integer sortIndex;
}
