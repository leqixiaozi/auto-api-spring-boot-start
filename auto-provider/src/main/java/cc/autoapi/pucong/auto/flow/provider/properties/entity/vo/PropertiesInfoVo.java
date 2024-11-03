package cc.autoapi.pucong.auto.flow.provider.properties.entity.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 全局参数信息 vo
 * @create 2024-10-06
 */
@Data
public class PropertiesInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;

    private String groupId;

    private String propertiesCode;
    /**
     * 属性类型 0数字 1字符串 2布尔 3时间
     */
    private Integer propertiesType;

    private String propertiesValue;

    private Integer needEncryption;

    private String propertiesDesc;

    private Date createTime;

}
