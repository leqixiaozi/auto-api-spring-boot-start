package com.collapse.union.gitee.auto.core.flow.execNode.entity.task;

import com.collapse.union.gitee.auto.core.flow.execNode.selfenum.RunStatusEnum;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
public class ApiExecResult implements Serializable {

    private static final long serialVersionUID = 1L;

    private String errorLog;

    private Object data;

    private RunStatusEnum runStatus;
}
