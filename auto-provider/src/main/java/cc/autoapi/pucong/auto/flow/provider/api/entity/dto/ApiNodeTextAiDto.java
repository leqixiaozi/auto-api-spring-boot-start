package cc.autoapi.pucong.auto.flow.provider.api.entity.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * 组件脚本 ai生成 dto
 *
 * @author pucong
 * @description 接口信息 addDto
 * @create 2024-09-24
 */
@Data
public class ApiNodeTextAiDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String content;

    @NotBlank
    private String desc;
}
