package cc.autoapi.pucong.auto.flow.spring.boot.start.config;


import cc.autoapi.pucong.auto.flow.core.flow.execNode.exec.AutoFlow;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.task.TaskFactory;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.task.extend.HttpTask;
import cc.autoapi.pucong.auto.flow.persistence.repository.api.ApiInfoService;
import cc.autoapi.pucong.auto.flow.persistence.repository.properties.PropertiesInfoService;
import cc.autoapi.pucong.auto.flow.provider.api.manager.ApiHandler;
import cc.autoapi.pucong.auto.flow.provider.api.manager.ApiNodeLogHandler;
import cc.autoapi.pucong.auto.flow.provider.log.manager.LogManager;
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
