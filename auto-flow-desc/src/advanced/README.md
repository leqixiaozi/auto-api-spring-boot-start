---
title: 组件开发
---

## 介绍
系统默认提供的组件，只能提供通用场景的使用，要满足各种各种的业务，还需要自定义组件。

拱匠提供了java动态代码方案，开发个性化组件，并配合动态jar包依赖的方式，使用java生态上丰富的工具类。

组件的java编译环境使用class类加载器的沙箱隔离机制，每个项目都有独立的类加载器，互不影响。

## 新增组件

![新增组件](/advanced/nodeJava.png)

填写基本信息，很简单，不做多的解释。

![组件参数](/advanced/nodeJavaAdd.png)

## 维护组件参数

组件的参数分为入参和出参。

入参会在组件源码中使用，所以参数编码尽量通俗易懂。
出参不会在组件源码中使用，用来解释组件输出。

![组件参数](/advanced/nodeParams.png)

## 上传组件依赖jar包

在节点依赖处，点击新增按钮，弹框点击并上传依赖包，输入版本号，保存即可。

![组件依赖](/advanced/nodeJar2.png)

![组件依赖](/advanced/nodeJar.png)

## 维护组件动态代码

源码的基本结构不可改变，必须实现JaninoCommonScriptBody接口的run方法，执行时，入参和其他执行参数会传入到参数run（JSONObject params）中。

run方法的返回值就是组件返回值。

需要使用入参，比如入参编码为“format”的字符串，在源码中如下使用：

```java
String format = params.getString("format");
```
需要打印日志，如下使用：

```java
ApiExecContext context = (ApiExecContext) params.get("context");
context.logInfo(nodeId, nodeName + " ---> 打印日志");
```

公共参数，节点id和节点名称，如下使用：
```java
String nodeId = params.getString("nodeId");
String nodeName = params.getString("nodeName");
```

![组件代码](/advanced/nodeCode.png)

## 组件测试

设置好源码后，需要测试节点组件，则点击测试按钮，弹窗中输入测试入参，点击确定按钮，右侧展示执行结果，执行失败会显示响应执行错误信息。

![组件代码](/advanced/nodeTest.png)