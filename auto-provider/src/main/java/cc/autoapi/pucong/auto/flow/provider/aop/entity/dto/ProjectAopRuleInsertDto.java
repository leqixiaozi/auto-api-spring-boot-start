package cc.autoapi.pucong.auto.flow.provider.aop.entity.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
public class ProjectAopRuleInsertDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String aopId;

    @NotNull
    private Integer aopType;

    @NotBlank
    private String aopValue;
}
