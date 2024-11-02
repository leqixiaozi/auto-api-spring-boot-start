package cc.autoapi.pucong.auto.flow.persistence.po.properties;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pucong
 * @description 全局参数信息 po
 * @create 2024-10-06
 */
@Data
public class PropertiesInfoPo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String uuid;

    /**
     * 所属分类id
     */
    private String groupId;

    /**
     * 属性编码
     */
    private String propertiesCode;

    /**
     * 属性类型 0数字 1字符串 2布尔 3时间
     */
    private Integer propertiesType;

    /**
     * 属性值
     */
    private String propertiesValue;

    private Integer needEncryption;

    /**
     * 描述
     */
    private String propertiesDesc;

    /**
     * 创建时间
     */
    private Date createTime;

}
