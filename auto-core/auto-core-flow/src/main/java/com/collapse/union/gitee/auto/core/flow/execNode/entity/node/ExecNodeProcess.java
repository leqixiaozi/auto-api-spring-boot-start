package com.collapse.union.gitee.auto.core.flow.execNode.entity.node;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author pucong
 * @description 执行node信息
 * @create 2024-09-24
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class ExecNodeProcess extends ExecNode {

    private static final long serialVersionUID = 1L;

    private String processId;

    public ExecNodeProcess(TaskNode taskNode) {
        super(taskNode);
        this.processId = taskNode.getProcessId();
    }

}
