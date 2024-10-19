package cc.autoapi.pucong.auto.flow.provider.api.entity.qo;

import cc.autoapi.pucong.auto.flow.core.root.selfenum.CommonBoolenEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * @author pucong
 * @description 接口信息 qo
 * @create 2024-09-24
 */
@Data
public class ApiInfoQo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String apiName;

    private String groupId;

    private CommonBoolenEnum apiStatus;
}
