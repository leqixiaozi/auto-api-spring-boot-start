package com.collapse.union.gitee.auto.core.root.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class BatchDeleteIdDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<String> idList;
}
