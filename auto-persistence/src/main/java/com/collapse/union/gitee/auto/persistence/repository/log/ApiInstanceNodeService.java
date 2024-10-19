package com.collapse.union.gitee.auto.persistence.repository.log;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.RunStatusEnum;
import com.collapse.union.gitee.auto.persistence.po.log.ApiInstanceNodePo;

import java.util.Date;
import java.util.List;

/**
 * @author pucong
 * @description 项目接口实例节点日志 service接口
 * @create 2024-10-07
 */
public interface ApiInstanceNodeService {

    void updateNodeStatus(String apiId, String instanceId, String nodeId, RunStatusEnum runStatus, Date createTime);

    void appendApiNodeLog(String apiInstanceId, String apiNodeInstanceId, String logContent);

    void deleteByApiId(List<String> ids);

    List<ApiInstanceNodePo> list(String apiId, String apiNodeId, String apiInstanceId);

    ApiInstanceNodePo getOne(String instancesId, String apiNodeId);
}
