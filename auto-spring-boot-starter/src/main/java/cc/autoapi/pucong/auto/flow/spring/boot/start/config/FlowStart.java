package cc.autoapi.pucong.auto.flow.spring.boot.start.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@ComponentScan("cc.autoapi.pucong.auto.flow")
@EnableScheduling
@EnableAsync
@Slf4j
public class FlowStart implements ApplicationRunner, DisposableBean {

    @Autowired
    private DataSourceInitializer dataSourceInitializer;

    @Autowired
    private FlowSet flowSet;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 数据源初始化
        dataSourceInitializer.startDbInitializer();
        // 流程初始化
        flowSet.initFlow();
    }

    @Override
    public void destroy() throws Exception {

    }
}
