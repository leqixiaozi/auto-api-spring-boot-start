package com.collapse.union.gitee.auto.core.codeHelper.task;


import java.util.Map;

/**
 * @description: 任务接口
 * @author: cong.pu
 * @create: 2024-08-20 13:48
 **/
public interface GenerateTask {
    /**
     * 初始化数据
     * @return
     */
    Map<String, Object> initData();

    /**
     * 生成代码
     */
    void generate();
}
