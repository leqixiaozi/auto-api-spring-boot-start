package cc.autoapi.pucong.auto.flow.provider.properties.entity.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 全局参数信息 updateDto
 * @create 2024-10-06
 */
@Data
public class PropertiesInfoUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String groupId;

    @NotBlank
    private String propertiesCode;

    @NotNull
    private Integer propertiesType;

    @NotBlank
    private String propertiesValue;

    // 是否需要加密存储
    @NotNull
    private Integer needEncryption;

    private String propertiesDesc;

}
