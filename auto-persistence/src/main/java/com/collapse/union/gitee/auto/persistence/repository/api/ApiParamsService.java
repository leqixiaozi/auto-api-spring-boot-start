package com.collapse.union.gitee.auto.persistence.repository.api;

import com.collapse.union.gitee.auto.persistence.po.api.ApiParamsPo;

import java.util.List;

/**
 * @author pucong
 * @description api参数信息 service接口
 * @create 2024-09-24
 */
public interface ApiParamsService {

    void remove(String apiId);

    List<ApiParamsPo> list(String apiId);
    List<ApiParamsPo> list(String apiId, Integer paramType);

    void saveBatch(List<ApiParamsPo> list);
}
