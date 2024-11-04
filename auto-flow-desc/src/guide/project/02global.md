---
title: 全局参数
---

## 介绍

项目的运行，少不了一些全局配置，比如数据库用户名、密码等等，这类我们归为常量全局参数，还有一类就是组件全局参数，比如数据源连接池、MQ连接对象、redis连接对象等等。

在项目启动时，就会初始化这些全局参数,并保存在项目全局中，避免服务执行时，重复创建对象。

点击项目卡片的名称，进入项目详情页面，再点击全局配置按钮，进入全局配置页面。

![进入全局配置](/guild/project/projectGlobal.png)

![全局配置页面](/guild/project/projectGlobal2.png)

## 常量参数

常量参数比较简单，输入参数编码和参数值，选择参数值数据类型即可。

::: warning 注意
参数编码应为唯一值，方便后续使用。
:::

![新增常量参数](/guild/project/projectGlobalStatic.png)

## 组件参数

对于经常使用到的对象，我们可以使用全局组件参数。

- 第一步，选择要使用的组件
![新增组件参数1](/guild/project/projectGlobalNode.png)

- 第二步，设置组件运行的参数

输入参数可以填写静态值，也可以选择本项目的常量全局参数
![新增组件参数2](/guild/project/projectGlobalNode2.png)
