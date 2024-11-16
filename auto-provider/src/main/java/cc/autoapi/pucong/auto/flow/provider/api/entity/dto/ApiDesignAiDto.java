package cc.autoapi.pucong.auto.flow.provider.api.entity.dto;

import com.alibaba.fastjson2.JSONArray;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 接口信息 addDto
 * @create 2024-09-24
 */
@Data
public class ApiDesignAiDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String apiJson;

    private String question;

    /**
     * 执行后的tools
     */
    private JSONArray callTools;

}
