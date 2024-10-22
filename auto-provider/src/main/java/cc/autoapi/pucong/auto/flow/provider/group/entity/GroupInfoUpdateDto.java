package cc.autoapi.pucong.auto.flow.provider.group.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-05-31
 */
@Data
public class GroupInfoUpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String name;

    @NotNull
    private Integer sortIndex;
}
