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
@Schema(name = "项目AOP信息 查询 dto")
public class ProjectAopInfoSelectDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="项目id")
    private String projectId;

    @SchemaProperty(name ="查询关键词")
    private String keywords;

    @SchemaProperty(name = "类型 0前置执行 1后置执行")
    private Integer aopPosition;

    @SchemaProperty(name = "状态 0禁用 1启用")
    private Integer aopStatus;

}
