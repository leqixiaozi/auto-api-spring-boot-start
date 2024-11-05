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
@Schema(name = "项目AOP信息 修改json Dto")
public class ProjectAopDesignUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="json配置")
    private String apiJson;

}
