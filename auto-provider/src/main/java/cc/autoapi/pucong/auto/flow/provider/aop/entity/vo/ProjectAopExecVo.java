package cc.autoapi.pucong.auto.flow.provider.aop.entity.vo;

import cc.autoapi.pucong.auto.flow.provider.aop.entity.vo.ProjectAopRuleExecVo;
import com.collapse.union.gitee.auto.api.common.entity.business.projectApi.ProjectApiInstanceNodeParamsVo;
import com.collapse.union.gitee.auto.api.common.entity.business.projectApi.ProjectApiNodeExecDto;
import com.collapse.union.gitee.auto.api.common.entity.business.projectApi.ProjectApiNodeRelationExecDto;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-11-21
 */
@Data
@Schema(name = "项目AOP 执行vo")
public class ProjectAopExecVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @SchemaProperty(name ="主键")
    private String uuid;

    @SchemaProperty(name ="项目id")
    private String projectId;

    @SchemaProperty(name ="项目编码")
    private String projectCode;

    @SchemaProperty(name ="aop名称")
    private String aopName;

    @SchemaProperty(name ="aop编码")
    private String aopCode;

    @SchemaProperty(name ="设计json数据")
    private String designJson;

    @SchemaProperty(name = "类型 0前置执行 1后置执行")
    private Integer aopPosition;

    @SchemaProperty(name = "匹配规则")
    private List<ProjectAopRuleExecVo> rules;

    @SchemaProperty(name ="执行节点")
    private List<ProjectApiNodeExecDto> projectApiNodeList;

    @SchemaProperty(name ="执行节点关系")
    private List<ProjectApiNodeRelationExecDto> projectApiNodeRelationList;

    @SchemaProperty(name ="节点组件输入参数 key:apiNodeId")
    private Map<String, List<ProjectApiInstanceNodeParamsVo>> instanceNodeParamInsMap;

    @SchemaProperty(name ="节点组件输出参数 key:apiNodeId")
    private Map<String, List<ProjectApiInstanceNodeParamsVo>> instanceNodeParamOutsMap;

    public Boolean checkRunAopRule(String code) {
        if (null == rules || rules.isEmpty()) {
            return false;
        }
        boolean success = true;
        for (ProjectAopRuleExecVo rule : rules) {
            if (!rule.checkRule(code)) {
                success = false;
                break;
            }
        }
        return success;
    }
}
