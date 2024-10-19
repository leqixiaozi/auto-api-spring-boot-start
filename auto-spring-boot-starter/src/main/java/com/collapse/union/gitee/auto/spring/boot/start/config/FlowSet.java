package com.collapse.union.gitee.auto.spring.boot.start.config;


import com.collapse.union.gitee.auto.core.flow.execNode.exec.AutoFlow;
import com.collapse.union.gitee.auto.core.flow.execNode.task.TaskFactory;
import com.collapse.union.gitee.auto.core.flow.execNode.task.extend.HttpTask;
import com.collapse.union.gitee.auto.persistence.repository.api.ApiInfoService;
import com.collapse.union.gitee.auto.persistence.repository.properties.PropertiesInfoService;
import com.collapse.union.gitee.auto.provider.api.manager.ApiHandler;
import com.collapse.union.gitee.auto.provider.api.manager.ApiNodeLogHandler;
import com.collapse.union.gitee.auto.provider.log.manager.LogManager;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-10-08 09:28
 **/
@Configuration
public class FlowSet {
    @Resource
    private ApiInfoService apiInfoService;

    @Resource
    private ApiHandler apiHandler;

    @Resource
    private ApiNodeLogHandler apiNodeLogHandler;

    @Resource
    private LogManager logManager;

    @Resource
    private PropertiesInfoService propertiesInfoService;

    public void initFlow() {
        // 初始化发布接口
        apiInfoService.initPublishApi();
        // 初始化执行处理器
        AutoFlow autoFlow = new AutoFlow();
        autoFlow.registry(apiHandler);
        autoFlow.registry(apiNodeLogHandler);

        TaskFactory.registerTask("HttpTask", HttpTask.class);
        propertiesInfoService.initCache();
        // 初始化日志处理
        logManager.initLogDeal();
    }
}
