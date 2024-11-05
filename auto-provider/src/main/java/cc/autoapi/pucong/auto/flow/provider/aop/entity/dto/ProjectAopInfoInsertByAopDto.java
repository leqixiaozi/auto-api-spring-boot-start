package cc.autoapi.pucong.auto.flow.provider.aop.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
@Schema(name = "项目AOP信息 引入aop dto")
public class ProjectAopInfoInsertByAopDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    @SchemaProperty(name ="引用的服务id")
    private String aopId;

    @NotBlank
    @SchemaProperty(name ="目标项目id")
    private String projectId;
}
