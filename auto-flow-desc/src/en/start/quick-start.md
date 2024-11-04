---
title: Fast Start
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

点击下载最新发包系统jar包

### jar部署

```bash
java -Dfile.encoding=utf-8 -Xmx128m -Xms64m -Xss16m -jar auto-api-service.jar --server.port=8081
```

### docker部署

下载java8镜像，并需要包含有maven环境（打包使用）。

```bash
docker pull williamyeh/java8
```

上传jar到目录/data/auto-api

在linux上执行以下命令

```bash
cmd="cd /app && java -Dfile.encoding=utf-8 -Xmx128m -Xms64m -Xss16m -jar auto-api-service.jar --server.port=8081 "
echo cmd
docker run -d --name  auto-api-service -v /data/auto-api:/app/ \
-p 6666:8081 \
-v /sbin/dmidecode:/sbin/dmidecode -v /dev/mem:/dev/mem --privileged=true \
-e TZ=Asia/Shanghai --restart always \
williamyeh/java8 \
/bin/sh -c "${cmd}"
```

## 访问
在浏览器输入 http://127.0.0.1:6666/auto-api-service/views/index.html

初始登录信息
用户名：superadmin
密码：123456

![登录页面](/start/login.png)

## 系统使用
拱匠 分为组件、项目、接口、日志，4个主要功能，项目启动后，系统会自动创建一个示例项目和接口，只需要启动，就能使用。
### 启动项目
进入系统后，点击方块下方的启动按钮并确定启动，即可启动项目。

![项目管理](/start/projectStart.png)

![确认启动项目](/start/projectStart2.png)

### 查看接口设计

在这个页面中，已经默认生成了一个接口设计，先只需要了解查看即可，在后续的高级中会详细说明如何编排设计。

![查看接口设计页面.png](/start/showServiceDesign.png)

在编排页面，可以通过拖拉拽编排设计，也可以使用脚本组件自定义脚本，在后续的高级中会详细说明如何自定义脚本。

![接口编排.png](/start/showServiceDesign2.png)

### 启动接口
点击项目名称，进入项目的详情接口页面


![启动接口.png](/start/startService.png)


![确认启动接口.png](/start/startService2.png)

### 调用服务
我们使用APIpost工具测试接口，是否正常使用


### 查看项目日志
在项目管理页面，点击如图所示

![进入项目日志](/start/projectLog.png)

### 查看项目日志
在项目接口页面，点击如图所示

![进入接口日志页面](/start/serviceLog.png)

展示接口的执行日志：

![接口日志](/start/serviceLog3.png)

展示接口其中一个组件的执行日志：

![接口组件日志](/start/serviceLog2.png)

展示接口中组件的执行源码

![接口组件源码](/start/serviceLog4.png)