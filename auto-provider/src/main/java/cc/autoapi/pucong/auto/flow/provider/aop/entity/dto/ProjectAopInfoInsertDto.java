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
@Schema(name = "项目AOP信息 新增 dto")
public class ProjectAopInfoInsertDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    @SchemaProperty(name ="项目id")
    private String projectId;

    @NotBlank
    @SchemaProperty(name ="aop名称")
    private String aopName;

    @NotBlank
    @SchemaProperty(name ="aop编码")
    private String aopCode;

    @SchemaProperty(name ="描述")
    private String aopDesc;

    @NotNull
    @SchemaProperty(name = "类型 0前置执行 1后置执行")
    private Integer aopPosition;

    @NotNull
    @SchemaProperty(name = "排序号")
    private Integer sortIndex;
}
