# PathKit

> 多层目录递归扫描

## 项目简介

PathKit 是一个用于多层目录递归扫描的工具，旨在帮助用户识别和分析 API 路径及其潜在的安全漏洞。该工具集成了多种功能，包括指纹识别、API 文档解析和问题导出等。

## 功能特性

- **多层目录扫描**：支持对 URL 的多层路径进行扫描，识别潜在的 API 端点。
- **指纹识别**：通过定义的指纹规则，自动识别 API 的类型和特征。
- **API 文档解析**：能够解析 API 文档，提取出可用的 API 端点。
- **问题导出**：将识别到的安全问题导出，便于后续分析和处理。


## 使用说明

1. **安装依赖**：确保已安装 Maven 和 JDK。
2. **构建项目**：在项目根目录下运行以下命令以构建项目：
   ```bash
   mvn clean install
   ```
3. **运行工具**：构建完成后，可以通过 Burp Suite 插件的方式加载并运行 PathKit。

![CleanShot2025-07-05at00.11.35@2x](./assets/CleanShot2025-07-05at00.11.35@2x.png)

## 内置规则

```
fingerprints:
  - name: nacos
    paths: ["/nacos", "/config/nacos"]
    conditions:
      any_of:
        - status: "!404"
          body_match_expr: "(body.contains('nacos.console.mode') && body.contains('standalone')) || body.contains('Nacos')"
        - headers:
            Location: ".*nacos.*"

  - name: geoserver
    paths: ["/geoserver"]
    conditions:
      any_of:
      - status: "!404"
        body_match_expr: 'body.contains("GeoServer: 欢迎") || body.contains("/org.geoserver.web.geoserverbasepage/") || body.contains("class=\\"geoserver lebeg") || body.contains("/org.geoserver.web.GeoServerBasePage/") || body.contains("\\\\webapps\\\\geoserver") || body.contains("geoserver")'
      - headers:
          Location: ".*geoserver.*"

  - name: xxl-job
    paths: ["/xxl-job-admin", "/toLogin", "/xxl-job-admin/toLogin"]
    conditions:
      any_of:
        - status: "!404"
          body_match_expr: "(body.contains('/static/adminlte/dist/css/AdminLTE.min.css') && body.contains('bower_components/PACE/pace.min.js')) || body.contains('分布式任务调度平台XXL-JOB') || body.contains('任务调度中心')"
        - headers:
            Location: ".*xxl-job-admin.*"

  - name: finereport
    paths: ["/report/ReportServer", "/ReportServer", "/WebReport/decision/remote/design/channel", "/webroot/decision/login", "/webroot"]
    conditions:
      status: "!404"
      body_match_expr: "body.contains('down.download?FM_SYS_ID') || body.contains('isSupportForgetPwd') || (body.contains('ReportServer') && body.contains('=fs')) || (body.contains('>数据决策系统') && body.contains('ReportServer?op'))"

  - name: solr
    paths: ["/solr"]
    conditions:
      any_of:
        - status: "!404"
          body_match_expr: "body.contains('solrcore initialization failures') || body.contains('app_config.solr_path') || body.contains('SolrCore Initialization Failures') || body.contains('ng-app=\"solrAdminApp\"')"
        - headers:
            Location: ".*solr.*"

  - name: ureport
    paths: ["/sys/ureport", "/ureport"]
    conditions:
      status: "!404"
      body_match_expr: "body.contains('ureport') || body.contains('UReport')"

  - name: jmreport
    paths: ["/jeecg-boot/jmreport", "/jmreport", "/jmreport/list", "/jeecg-boot/jmreport/list"]
    conditions:
      status: "!404"
      body_match_expr: "body.contains('jmreport') || body.contains('在线设计')"

  - name: jeecg
    paths: ["/jeecg-boot"]
    conditions:
      status: "!404"
      body_match_expr: "(body.contains('var htmlRoot = document.getElementById(\\'htmlRoot\\')') && body.contains('var theme = window.localStorage.getItem(\\'__APP__DARK__MODE__\\');')) || (body.contains('href=/logo.png>') && body.contains('src=/cdn/babel-polyfill/polyfill_7_2_5.js')) || body.contains('JeecgBoot 企业级低代码平台') || body.contains('jeecg-boot') || (body.contains('color: #222222;') && body.contains('lang=zh-cmn-Hans') && body.contains('loader-')) || body.contains('onlinePreviewDomainURL\\'] = \\'http://fileview.jeecg.com')"
```



## 贡献

欢迎任何形式的贡献！请提交问题或拉取请求。

## 许可证

本项目采用 MIT 许可证，详细信息请查看 LICENSE 文件。