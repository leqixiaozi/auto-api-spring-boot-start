package cc.autoapi.pucong.auto.flow.spring.boot.start.config;

import cc.autoapi.pucong.auto.flow.core.flow.execNode.ai.send.AbstractAiSendSendTool;
import org.apache.commons.lang3.StringUtils;

import java.util.Optional;

public class AutoFlowDesignConfiguration {

    /**
     * 是否装配liteflow design
     */
    private Boolean enable = true;

    private AbstractAiSendSendTool aiSendSendTool;

    /**
     * web页面入口
     */
    private String web = "/auto-flow-web";


    /**
     * 是否启用跨域支持
     *
     * @since 1.0.0
     */
    private boolean supportCrossDomain = true;

    public boolean isSupportCrossDomain() {
        return supportCrossDomain;
    }

    public void setSupportCrossDomain(boolean supportCrossDomain) {
        this.supportCrossDomain = supportCrossDomain;
    }

    public String getWeb() {
        return web;
    }

    public String getWebPath() {
        if (StringUtils.isBlank(web)) {
            return null;
        }
        if (web.endsWith("/**")) {
            return web.substring(0, web.length() - 3);
        }
        if (web.endsWith("/*")) {
            return web.substring(0, web.length() - 2);
        }
        if (web.endsWith("/")) {
            return web.substring(0, web.length() - 1);
        }
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public AbstractAiSendSendTool getAiSendSendTool() {
        return aiSendSendTool;
    }

    public void setAiSendSendTool(AbstractAiSendSendTool aiSendSendTool) {
        this.aiSendSendTool = aiSendSendTool;
    }

    /**
     * 打印banner
     */
    public void printBanner(String systemPath, Integer systemPort) {
        System.out.println(String.format("" +
                "                  _           __ _              " +
                "                 | |         / _| |             " +
                "       __ _ _   _| |_ ___   | |_| | _____      __     __" +
                "      / _` | | | | __/ _ \\  |  _| |/ _ \\ \\ /\\ / /  /" +
                "     | (_| | |_| | || (_) | | | | | (_) \\ V  V / V   /" +
                "      \\__,_|\\__,_|\\__\\___/  |_| |_|\\___/ \\_/\\_/ " +
                "", getVersion(), getUrl(systemPath, systemPort)));
    }

    private String getUrl(String systemPath, Integer systemPort) {
        return String.format("http://127.0.0.1:%d%s/auto-flow-web/index.html", systemPort, systemPath);
    }

    private String getVersion() {
        return Optional.ofNullable(AutoFlowDesignConfiguration.class.getPackage()).map(Package::getImplementationVersion).orElse("DEV");
    }
}
