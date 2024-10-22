package cc.autoapi.pucong.auto.flow.core.root.properties;

import cn.hutool.core.util.StrUtil;

/**
 * 安全配置
 *
 * @author pucong
 */
public class AiConfig {

    private String kimiKey = "";

    private String tranAppid = "";

    private String tranAppkey = "";

    public String getKimiKey() {
        return kimiKey;
    }

    public void setKimiKey(String kimiKey) {
        this.kimiKey = kimiKey;
    }

    public String getTranAppid() {
        return tranAppid;
    }

    public void setTranAppid(String tranAppid) {
        this.tranAppid = tranAppid;
    }

    public String getTranAppkey() {
        return tranAppkey;
    }

    public void setTranAppkey(String tranAppkey) {
        this.tranAppkey = tranAppkey;
    }
}
