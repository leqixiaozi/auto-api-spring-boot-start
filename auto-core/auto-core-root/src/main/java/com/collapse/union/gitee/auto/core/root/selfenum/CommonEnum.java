package com.collapse.union.gitee.auto.core.root.selfenum;


import java.io.Serializable;

/**
 * 自定义枚举接口
 *
 * @author pucong
 * @since 2019-04-06
 */
public interface CommonEnum<T extends Serializable> {

    /**
     * 枚举的名称
     *
     * @return
     */
    String getName();

    Integer getValue();
}
