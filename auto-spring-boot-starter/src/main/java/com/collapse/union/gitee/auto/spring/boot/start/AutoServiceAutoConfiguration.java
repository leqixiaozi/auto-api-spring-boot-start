package com.collapse.union.gitee.auto.spring.boot.start;

import com.collapse.union.gitee.auto.core.flow.execNode.ai.send.AbstractAiSendSendTool;
import com.collapse.union.gitee.auto.core.flow.execNode.streamBus.IStreamSubscriber;
import com.collapse.union.gitee.auto.core.root.exception.AutoFlowException;
import com.collapse.union.gitee.auto.core.root.properties.AutoFlowDesignProperties;
import com.collapse.union.gitee.auto.spring.boot.start.config.AutoFlowDesignConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@Configuration
@ComponentScan("com.collapse.union.gitee.auto")
@ConditionalOnClass({RequestMappingHandlerMapping.class})
@EnableConfigurationProperties(AutoFlowDesignProperties.class)
public class AutoServiceAutoConfiguration {
    private static final Logger logger = LoggerFactory.getLogger(AutoServiceAutoConfiguration.class);

    private final AutoFlowDesignProperties properties;

    private final Environment environment;

    private final ObjectProvider<AbstractAiSendSendTool> aiSendSendTools;

    private final ApplicationContext applicationContext;


    @Value("${server.servlet.context-path}")
    private String systemPath;

    @Value("${server.port}")
    private Integer systemPort;

    public AutoServiceAutoConfiguration(AutoFlowDesignProperties autoFlowDesignProperties,
                                        Environment environment,
                                        ObjectProvider<AbstractAiSendSendTool> aiSendSendTools,
                                        ApplicationContext applicationContext) {
        this.properties = autoFlowDesignProperties;
        this.environment = environment;
        this.aiSendSendTools = aiSendSendTools;
        this.applicationContext = applicationContext;
    }

    @Bean
    @ConditionalOnMissingBean
    public AutoFlowDesignConfiguration liteFlowDesignConfiguration() {
        AutoFlowDesignConfiguration configuration = new AutoFlowDesignConfiguration();
        configuration.setEnable(properties.isEnable());
        configuration.setWeb(properties.getWeb());
        configuration.setSupportCrossDomain(properties.isSupportCrossDomain());
        configuration.setAiSendSendTool(aiSendSendTools.getIfAvailable(this::createAiTool));
        // 打印banner
        if (properties.isBanner() && properties.isEnable()) {
            configuration.printBanner(systemPath, systemPort);
        }
        return configuration;
    }

    public AbstractAiSendSendTool createAiTool() {
        return new AbstractAiSendSendTool() {
            @Override
            public void initToken() {
                throw new AutoFlowException("尚未初始化AI工具");
            }

            @Override
            public String sendToAi(String question) {
                throw new AutoFlowException("尚未初始化AI工具");
            }

            @Override
            public IStreamSubscriber sendToAiStream(String question) {
                throw new AutoFlowException("尚未初始化AI工具");
            }
        };
    }

}
