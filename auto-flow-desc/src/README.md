---
home: true
icon: home
title: 首页
heroImage: /logo2.png
bgImage: /background-1.png
bgImageDark: /background-1.png
heroImageStyle:
  margin-top: 100px;
  margin-bottom: 300px;
bgImageStyle:
  background-attachment: fixed
heroText: 拱匠
tagline: 一个快速生成服务端接口，模块化开发的系统。
actions:
  - text: 快速使用 💡
    link: ./start/quick-start
    type: primary

  - text: 文档
    link: ./guide/

  - text: 在线Demo
    link: http://pucong.natapp1.cc/auto-api-service/views/index.html#/login
    type: primary

highlights:
  - header: 易于安装
    image: /assets/image/install.svg
    bgImage: ./background-1.png
    bgImageDark: ./background-1.png
    highlights:
      - title: 运行 <code>java -Dfile.encoding=utf-8 -jar auto-api-service.jar --server.port=8081</code> 即可直接启动项目。
      - title: 只有一个jar包，轻量简单。

  - header: 特性
    description: 一个快速生成服务端接口，可视化编排设计的后端服务生成器。
    image: /assets/image/advanced.svg
    bgImage: ./background-1.png
    bgImageDark: ./background-1.png
    highlights:
      - title: 可视化编排
        icon: object-group
        details: 提供动态脚本组件，可视化拖拽处理业务逻辑。
        link: /guide/service/02design

      - title: 操作简单
        icon: circle-half-stroke
        details: 使用简单，10分钟即可上手
        link: /start/quick-start

      - title: 设计优美
        icon: palette
        details: 强大UI设计，经久耐看。
        link: /start/quick-start

      - title: 全局参数
        icon: person-chalkboard
        details: 系统项目全局参数，包含静态参数和组件参数，快速实现线程池和多数据源池。
        link: /guide/project/02global

      - title: 更多
        icon: ellipsis
        details: AOP实现，Webservice服务，Websocket服务
        link: /advanced/

  - header: 亮点功能
    image: /assets/image/features.svg
    bgImage: ./background-1.png
    bgImageDark: ./background-1.png
    features:
      - title: 快速开发
        icon: clipboard-check
        details: 配合 可视化拖拽 ，快速处理业务逻辑，清晰透明。
        link: /start/quick-start

      - title: 源码导出
        icon: code
        details: 可以导出源码，也可以自定义导出模版。
        link: /guide/project/06download

      - title: 自由度高
        icon: align-center
        details: 组件不合心意？完全可以自己开发组件，可以上传依赖的jar，也可以写组件代码。
        link: /advanced/

      - title: 永久免费使用
        icon: search
        details: 开发组承诺，永久免费使用（在996ICU名单上的公司除外），只有提高生产力，才能更快到达理想社会。
        link: /issue/

      - title: 脚本组件
        icon: box-archive
        details: 显示查看组件源码，对不放心的组件say no！
        link: /advanced/plugin-development

      - title: 组件更新
        icon: align-center
        details: 自愿更新组件，获取最新一手的方发布的组件。
        link: /advanced/

copyright: false
footer: 使用 <span style="font-weight:700;">VuePress Theme Hope</span> 主题 | MIT 协议, 版权所有 © 2023-present Mr.Pucong
---