package com.collapse.union.gitee.auto.core.flow.execNode.task;


import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.NodeTypeEnum;
import com.collapse.union.gitee.auto.core.flow.execNode.task.extend.AbstractExtendTask;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-09-25 16:32
 **/
@Slf4j
public class TaskFactory {
    private static Map<String, Class<? extends AbstractExtendTask>> taskMap = new HashMap<>(16);

    public static Set<String> getTaskMapKey() {
        return taskMap.keySet();
    }

    public static void registerTask(String taskCode, Class<? extends AbstractExtendTask> task) {
        taskMap.put(taskCode, task);
    }

    public static <T extends AbstractTask> T getTask(NodeTypeEnum nodeType) {
        T t = null;
        try {
            t = (T) Class.forName(nodeType.getTaskClass().getName()).newInstance();
        } catch (Exception e) {
            log.error("获取任务类型失败", e);
            throw new RuntimeException("获取任务类型失败");
        }
        return t;
    }

    public static <T extends AbstractTask> T getTask(String taskCode) {
        NodeTypeEnum itemByValue = NodeTypeEnum.getItemByValue(taskCode);
        if (itemByValue != null) {
            return getTask(itemByValue);
        }
        Class<? extends AbstractExtendTask> aClass = taskMap.get(taskCode);
        if (aClass == null) {
            throw new RuntimeException("任务类型不存在，找不到任务类");
        }
        T t = null;
        try {
            t = (T) aClass.newInstance();
        } catch (Exception e) {
            throw new RuntimeException("获取任务类型失败");
        }
        return t;
    }
}
