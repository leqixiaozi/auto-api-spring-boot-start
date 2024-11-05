package cc.autoapi.pucong.auto.flow.provider.aop.entity.vo;

import com.collapse.union.gitee.auto.api.common.selfenum.ApiTypeEnum;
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
@Schema(name = "项目AOP 符合规则服务 vo")
public class ProjectAopFitterApiVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="主键")
    private String uuid;

    @SchemaProperty(name ="名称")
    private String nodeName;

    @SchemaProperty(name ="父id")
    private String parentId;

    @SchemaProperty(name ="路径")
    private String urlKey;

    @SchemaProperty(name ="类型 0分类 1项目api")
    private Integer nodeType;

    @SchemaProperty(name = "服务类型 0api 1webservice 2websocket 3cron")
    private Integer serviceType;

    @SchemaProperty(name = "类型 0post 1get 2delete 3put")
    private ApiTypeEnum apiType;
}
