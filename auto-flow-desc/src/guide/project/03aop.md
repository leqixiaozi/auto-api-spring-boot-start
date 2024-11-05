---
title: AOP配置
---

## 介绍

相同的功能没有必要重复出现在需要执行的服务中，所以需要进行切面执行，即可划分为前置执行和后置执行，可以使用在以下场景：登录校验、操作记录等等。

在项目详情页面，点击右侧的AOP配置按钮，进入AOP管理页面。

![aop](/guild/project/projectAop.png)

在AOP管理页面，左侧是本项目的所有AOP卡片信息；点击卡片，右侧展示AOP详情，右上是匹配规则，右下是已匹配的服务。

![aop管理](/guild/project/projectAop1.png)

## 创建AOP

AOP分为前置执行和后置执行，比如登录校验需要在执行前执行，那么就创建一个前置执行的AOP即可；

::: warning 注意
如果AOP执行报错，则不会执行后续程序。
:::

![aop创建](/guild/project/projectAopAdd.png)

## 设置拦截规则

我们的项目在发布后，会产生很多服务，比如登录接口服务、文件上传接口服务，每个服务都有自己的url，AOP也是根据url和拦截规则判断是否需要执行。

拦截规则分为正则匹配、包含匹配、不包含匹配，一般正则匹配用的多点。

![aop拦截规则](/guild/project/projectAopRulePo.png)