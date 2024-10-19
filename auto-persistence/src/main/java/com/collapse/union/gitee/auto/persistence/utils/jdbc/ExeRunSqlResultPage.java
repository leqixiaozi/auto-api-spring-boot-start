package com.collapse.union.gitee.auto.persistence.utils.jdbc;


import java.io.Serializable;

/**
 * @author pucong
 */
public class ExeRunSqlResultPage<T>  implements Serializable {

    private static final long serialVersionUID = 1L;

    private BasePageVo<T> execResultMapPage;

    /**
     * 执行耗时 秒
     */
    private Double execTime;

    /**
     * 执行信息
     */
    private String execMsg;

    /**
     * 执行code:0失败1成功
     */
    private Integer execStatus;

    public BasePageVo<T> getExecResultMapPage() {
        return execResultMapPage;
    }

    public void setExecResultMapPage(BasePageVo<T> execResultMapPage) {
        this.execResultMapPage = execResultMapPage;
    }

    public Double getExecTime() {
        return execTime;
    }

    public void setExecTime(Double execTime) {
        this.execTime = execTime;
    }

    public String getExecMsg() {
        return execMsg;
    }

    public void setExecMsg(String execMsg) {
        this.execMsg = execMsg;
    }

    public Integer getExecStatus() {
        return execStatus;
    }

    public void setExecStatus(Integer execStatus) {
        this.execStatus = execStatus;
    }
}
