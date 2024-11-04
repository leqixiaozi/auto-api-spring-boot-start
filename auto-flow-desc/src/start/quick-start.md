---
title: 快速开始
---

## 前奏
我们将通过一个操作示例 来阐述 拱匠 的强大功能，也可是直接访问我们的 公开部署环境。

在此之前，我们假设您已经：

* 拥有java8环境，并能使用基础语法
* 拥有maven环境（打包使用）

也可以直接试用[在线demo](http://pucong.natapp1.cc/auto-api-service/views/index.html#/login)
用户名： `superadmin`
密码： `123456`


## 部署

有两种部署方式，归根结底都是jar包的部署，请自行选择。

[点击下载](https://gitee.com/pucong/auto-api-desc/releases/)最新发包系统jar包

### docker部署

1. 拉取镜像

```bash
docker pull pucong906886111/auto-api
```

2. 启动容器

```bash
docker run auto-api --restart=always \
-p 8088:8080  \
-v /data/auto-api-data:/auto-api/data \
pucong906886111/auto-api
```

3. 命令解释

```txt
--restart=always   自动启动

-p 8088:8080  系统端口号

-v /data/auto-api-data:/auto-api/data  数据存储路径
```

### jar部署

上传jar包后，确保存在jdk8环境，执行以下命令：

```bash
java -Dfile.encoding=utf-8 \
-Xmx512m -Xms256m -Xss64m \
-jar auto-api-service.jar  \
--server.port=8081
```

### docker file

上传jar包后， 创建"DockerFile"文件，并写入以下内容

```dockerFile
FROM java:8u111-jre
ADD auto-api-service.jar /auto-api/
MAINTAINER pucong
# 暴露端口
EXPOSE 8080
EXPOSE 5005
VOLUME ["/auto-api/data"]
## 运行命令组装一下
CMD cd /auto-api && java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005 -Dfile.encoding=utf-8 -Xmx512m -Xms256m -Xss64m -jar auto-api-service.jar --server.port=8080
```

执行以下命令，创建镜像和容器

```bash
docker build -f Dockerfile -t pucong906886111/auto-api:0.4 . && docker run -p 8088:8080 -p 5005:5005 -v /data/auto-api-data:/auto-api/data --name auto-api pucong906886111/auto-api:0.4 
```

## 访问
在浏览器输入 http://127.0.0.1:6666/auto-api-service/views/index.html

初始登录信息
用户名：superadmin
密码：123456

![登录页面](/start/login.png)

## 系统使用
拱匠 分为组件、项目、接口、日志，4个主要功能，项目启动后，系统会自动创建一个示例项目和接口，并且已经启动。

![项目管理](/start/project.png)

### 查看接口设计

点击项目名称，进入接口展示页面，在这个页面中，已经默认生成了多个接口设计。

![查看接口设计页面.png](/start/showServiceDesign.png)

在编排页面，可以通过拖拉拽编排设计，也可以使用脚本组件自定义脚本，包含有循环、异常、脚本、判断、数据源连接池、文件处理等系统默认组件，也可以在组件管理中，自定义创建组件。

![接口编排.png](/start/showServiceDesign2.png)

### 调用服务
我们使用APIpost工具测试接口，是否正常使用

![项目管理](/start/apiPost.png)

### 查看接口日志
在项目接口页面，点击如图所示

![进入接口日志页面](/start/serviceLog.png)

展示接口的执行日志：

![接口日志](/start/serviceLog4.png)

展示接口其中一个组件的执行日志：

![接口组件日志](/start/serviceLog2.png)

展示接口中组件的执行源码

![接口组件源码](/start/serviceLog3.png)

### 查看项目日志
在项目管理页面，点击如图所示

![进入项目日志](/start/projectLog.png)

日志是实时加载的，也可以按照日期下载日志文件

![项目日志](/start/projectLogDetail.png)
