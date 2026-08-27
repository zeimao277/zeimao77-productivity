# zeimao77-productivity

**它想要干什么？**

- 快速的构建一个可执行的JAR包，收集依赖包;
- 初始化最小的环境(<a href="#5ad276d9-622e-4383-a552-0a15e71d0239">日志</a>、<a href="#57e1d183-a4fd-4832-aa15-664ccd559961">配置</a>境等)，快速开启业务功能编程;
- 提供常用工具等的支持;

## 快速开始一个jar

1. 导入一个工程
> 如果您希望用maven管理您的项目，可以使用`app-main-mvn`项目导入;  
> 如果您希望用gradle管理您的项目，可以使用`app-main`项目导入;  
> 如果想了解详细信息请移步项目README;  

2. 如果您想依赖<a id="bd99e813-7894-4bc6-a502-f8932db31ebf">在docker容器中执行</a>

```bash
## 前台执行
docker run --rm -it -v /home/docker/app-main/libs:/home/user0 openjdk:17.0.2-jdk-oraclelinux8\
 -w /home/user0 java -Dlog.level=INFO -Dlog.file=/home/user0/app.log -jar app-main.jar
## 守护进程执行
docker run -d -v /home/docker/app-main/libs:/home/user0 -w /home/user0 openjdk:17.0.2-jdk-oraclelinux8\
 java -Dlog.level=INFO -Dlog.file=/home/user0/app.log -jar app-main.jar
```

## 环境及配置

`top.zeimao77.product.main.BaseMain`类提供了日志及配置环境，您只需要让主函数类继承它就可以使用它了;

### <a id="5ad276d9-622e-4383-a552-0a15e71d0239">日志</a>

`BaseMain`提供了log4j2的日志支持，您可以使用环境变量或者命令行参数来简单配置它;
- `log.level` : 日志级别,缺省为`DEBUG`;
- `log.file` : 指定日志文件路径以开启文件日志功能;
- `log.rolling` : TRUE:开启滚动日志，缺省为`FALSE`;
- `log.stdout.enable` : FALSE 关闭终端log日志输出 缺少为TRUE;
- `log.rolloverStrategyMax` : 最多保留几个历史日志,缺省值`10`;


当然它仅仅是一个默认的实现，其优先值为3，如果您觉得它很烂完全可以自己通过`log4j2.xml`等文件重新配置,配置文件有较高的优先级;

### <a id="57e1d183-a4fd-4832-aa15-664ccd559961">配置</a>

`BaseMain`提供了默认的环境配置，您只需要在classpath或者用户目录下放置一个`localcontext.properties`文件即可;  

如果在程序中显式读取配置，调用`LocalContext.get***()`方法就可以;  
如果您需要在执行时指定该配置，您也可以通过环境变量或者命令行参数来指定它;  
- `local.context.file` 支持您通过一个路径来指定一个配置文件;
- `local.context.active` 如果有多个环境需要区分，可以提前将配置放置到classpath下，然后通过参数指定它;例如:`-Dlocal.context.active=dev`将加载`localcontext-dev.properties`配置文件;


配置的主要作用还是通过`ComponentFactory`类来初始化配置常用组件，使用它可以简化代码;
