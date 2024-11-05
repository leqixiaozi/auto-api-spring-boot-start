package cc.autoapi.pucong.auto.flow.provider.aop.entity.dto;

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
@Schema(name = "项目aop 关联规则信息 查询 dto")
public class ProjectAopRuleSelectDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="项目id")
    private String projectId;

    @SchemaProperty(name ="aop id")
    private String aopId;
}
