# alatka-messages

> **固定格式** / **ISO 8583** 报文解析工具，支持 **Visa**、**万事达**、**Jcb**、**美运**、**银联**、**连通**、**网联**
> 等卡组织报文规范，支持子域嵌套解析、Java 类型映射、热更新。

[![License](https://img.shields.io/badge/License-MIT-blue?style=flat&logo=mit&logoColor=white)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-17+-orange?style=flat)]()
[![Version](https://img.shields.io/badge/version-3.23.0-brightgreen?style=flat)](https://github.com/goGetSomeFries/alatka-messages/releases/tag/v3.23.0)
[![Stars](https://img.shields.io/github/stars/goGetSomeFries/alatka-messages?style=flat&logo=github)](https://github.com/goGetSomeFries/alatka-messages/stargazers)
[![Gitee Stars](https://gitee.com/asuka2001/alatka-messages/badge/star.svg?theme=dark)](https://gitee.com/asuka2001/alatka-messages/stargazers)
<br>
[![Alatka Messages Release](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-release.yml/badge.svg)](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-release.yml)
[![Alatka Messages Snapshot](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-snapshot.yml/badge.svg)](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-snapshot.yml)
[![Aliyun Repository](https://img.shields.io/badge/Maven%20Repository-阿里云制品仓库-orange?logo=alibabacloud)](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/9.maven%E5%BC%95%E5%85%A5%E7%9B%B8%E5%85%B3%E4%BE%9D%E8%B5%96)
[![GitHub Packages](https://img.shields.io/badge/Maven%20Repository-Github%20Packages-2dba4e?logo=github)](https://github.com/goGetSomeFries?tab=packages&repo_name=alatka-messages)

## 功能特性

- **固定格式** 与 **ISO 8583** 报文统一处理
- 支持 **Visa**、**万事达**、**Jcb**、**美运**、**银联**、**连通**、**网联** 等卡组织报文规范
- 支持 **ISO 8583 子域** 及其 **嵌套子域** 解析
- 报文域值自动映射为 Java 类型对象（`String` / `Boolean` / `Integer` / `BigDecimal` / `LocalDate` / `List` / `Map` /
  `POJO` 等）
- 支持 **YAML**、**XML**、**注解**、**数据库表** 四种报文配置方式
- **YAML** / **XML** / **数据库表**支持动态配置与热更新

<img src="assets/images/1.zh-CN.png" width=60%>

## 项目结构

| 模块                                      | 说明                                            |
|-----------------------------------------|-----------------------------------------------|
| **alatka-messages-core**                | 核心模块，包含报文的配置解析与执行逻辑                           |
| **alatka-messages-spring-boot-starter** | Spring Boot 对 **alatka-messages-core** 自动装配支持 |
| **alatka-messages-admin**               | 后台管理模块，提供报文维护及在线测试验证等功能                       |
| **alatka-messages-example**             | 使用示例（Spring Boot Web 项目，可以直接运行）               |

## 版本对应关系

| alatka-messages | alatka-dependencies             | alatka                          |
|-----------------|---------------------------------|---------------------------------|
| `3.23.0`        | `1.92.0`                        | `1.92.0`                        |
| `3.22.0`        | `1.91.0`                        | `1.91.0`                        |
| `3.21.0`        | `1.90.0`                        | `1.90.0`                        |
| `3.20.0`        | `1.89.0`                        | `1.89.0`                        |
| `3.19.0`        | `1.88.0`                        | `1.88.0`                        |
| `3.18.0`        | `1.87.0`                        | `1.87.0`                        |
| `3.17.0`        | `1.86.0`                        | `1.86.0`                        |
| `3.16.0`        | `1.82.0`~`1.85.0`               | `1.82.0`~`1.85.0`               |
| `3.15.0`        | `1.81.0`                        | `1.81.0`                        |
| `3.14.0`        | `1.73.0`~`1.80.0`               | `1.73.0`~`1.80.0`               |
| `3.13.0`        | `1.69.0`~`1.72.0`               | `1.69.0`~`1.72.0`               |
| `3.12.0`        | `1.68.0`                        | `1.68.0`                        |
| `3.11.0`        | `1.67.0`                        | `1.67.0`                        |
| `3.10.0`        | `1.65.0`~`1.66.0`               | `1.65.0`~`1.66.0`               |
| `3.9.0`         | `1.62.0`~`1.64.0`               | `1.62.0`~`1.64.0`               |
| `3.8.0`         | `1.60.0`~`1.61.0`               | `1.60.0`~`1.61.0`               |
| `3.7.1`         | `1.58.0`~`1.59.0`               | `1.58.0`~`1.59.0`               |
| `3.7.0`         | `1.56.0`~`1.57.0`               | `1.56.0`~`1.57.0`               |
| `3.6.0`         | `1.55.0`                        | `1.55.0`                        |
| `3.5.0`         | `1.52.0`~`1.54.0`               | `1.52.0`~`1.54.0`               |
| `3.4.0`         | `1.47.0`~`1.51.0`               | `1.47.0`~`1.51.0`               |
| `3.3.0`         | `1.45.0`~`1.46.0`               | `1.45.0`~`1.46.0`               |
| `3.2.0`         | `1.43.0`~`1.44.0`               | `1.43.0`~`1.44.0`               |
| `3.1.0`         | `1.42.0`                        | `1.42.0`                        |
| `3.0.0`         | `1.40.0`~`1.41.0`               | `1.40.0`~`1.41.0`               |
| `2.6.0`         | `1.39.0`                        | `1.39.0`                        |
| `2.5.1`         | `1.31.0`~`1.38.0`               | `1.31.0`~`1.38.0`               |
| `2.5.0`         | `1.29.0`~`1.30.0`               | `1.29.0`~`1.30.0`               |
| `2.4.0`         | `1.28.0`                        | `1.28.0`                        |
| `2.3.0`         | `1.26.0`~`1.27.0`               | `1.26.0`~`1.27.0`               |
| `2.2.0`         | `1.25.0`                        | `1.25.0`                        |
| `2.1.0`         | `1.18.0`~`1.24.0`               | `1.18.0`~`1.24.0`               |
| `2.0.0`         | `1.16.0`~`1.17.0`               | `1.16.0`~`1.17.0`               |
| `1.2.0`         | `1.15.0`                        | `1.15.0`                        |
| `1.1.0`         | `1.7.0`~`1.14.0`                | `1.7.0`~`1.14.0`                |
| `1.0.3`         | `1.0.7`~`1.0.8`&`1.1.0`~`1.6.0` | `1.0.7`~`1.0.8`&`1.1.0`~`1.6.0` |
| `1.0.2`         | `1.0.2`~`1.0.6`                 | `1.0.2`~`1.0.6`                 |
| `1.0.1`         | `1.0.1`                         | `1.0.1`                         |
| `1.0.0`         | `1.0.0`                         | `1.0.0`                         |
| `0.2.3`         | `0.2.3`                         | `0.2.3`                         |
| `0.2.2`         | `0.2.2`                         | `0.2.2`                         |
| `0.2.1`         | `0.2.1`                         | `0.2.1`                         |
| `0.2.0`         | `0.2.0`                         | `0.2.0`                         |
| `0.1.5`         | `0.1.5`                         | `0.1.5`                         |
| `0.1.4`         | `0.1.4`                         | `0.1.4`                         |
| `0.1.3`         | `0.1.3`                         | `0.1.3`                         |
| `0.1.2`         | `0.1.2`                         | `0.1.2`                         |
| `0.1.1`         | `0.1.1`                         | `0.1.1`                         |
| `0.1.0`         | `0.1.0`                         | `0.1.0`                         |

### 制品依赖配置

`alatka-messages`、`alatka-dependencies`、`alatka`相关制品已上传至 **阿里云制品仓库** 和 **Github Packages**，
**构建或依赖`alatka-messages`需进行如下配置**：
[ 👉 Maven 引入相关依赖](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/9.maven%E5%BC%95%E5%85%A5%E7%9B%B8%E5%85%B3%E4%BE%9D%E8%B5%96)

### JDK 版本说明

> 本项目同时提供 **[JDK 8](https://gitee.com/asuka2001/alatka-messages/tree/master)** 与
> **[JDK 17](https://gitee.com/asuka2001/alatka-messages/tree/master-jdk17)** 两个版本，两个版本功能一致，仅编译目标不同；
> 请根据你的运行环境选择对应版本。具体参考
> [ 👉 Spring Boot 3.x支持](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/16.Spring%20Boot%203.x%E6%94%AF%E6%8C%81)

## 入门示例

### 1.maven 引入坐标

```xml

<dependencies>
    <dependency>
        <groupId>com.alatka.messages</groupId>
        <artifactId>alatka-messages-core</artifactId>
        <version>3.23.0</version>
    </dependency>
    <!-- Xml 配置方式 -->
    <dependency>
        <groupId>com.fasterxml.jackson.dataformat</groupId>
        <artifactId>jackson-dataformat-xml</artifactId>
        <version>2.13.5</version>
    </dependency>
</dependencies>
```

### 2.报文配置（以 XML 方式为例）

#### XML 文件内容

```xml
<?xml version="1.0" encoding="UTF-8" ?>
<alatka-messages xmlns="http://messages.alatka.com" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                 xsi:schemaLocation="http://messages.alatka.com alatka-messages.xsd">
    <message type="fixed" group="0601" code="9008" remark="客户查询交易">
        <request>
            <field domainNo="1" name="trxType" length="4" remark="交易代码" className="String"/>
            <field domainNo="2" name="retCode" length="6" remark="响应码" className="String"/>
            <field domainNo="3" name="bnkNbr" length="4" remark="银行代号" className="String"/>
            <field domainNo="4" name="source" length="2" remark="交易来源" className="String"/>
            <field domainNo="5" name="brnNo" length="6" remark="网点代号" className="String"/>
            <field domainNo="6" name="opeNo" length="6" remark="操作员号" className="String"/>
            <field domainNo="7" name="seqNo" length="6" remark="流水号" className="Integer"/>
            <field domainNo="8" name="option" length="8" remark="标志位" className="String"/>
            <field domainNo="9" name="custNbr" length="19" remark="证件号码" className="String"/>
            <field domainNo="10" name="cardNbr" length="19" remark="卡号" className="String"/>
            <field domainNo="11" name="tagType" length="5" remark="标签类型" className="String"/>
            <field domainNo="12" name="tagCode" length="4" remark="标签代码" className="String"/>
            <field domainNo="13" name="tagInfo" length="20" remark="标签内容" className="String"/>
            <field domainNo="14" name="resvd" length="200" remark="保留域" className="String"/>
        </request>
        <response>
            <field domainNo="1" name="trxType" length="4" remark="交易代码" className="String"/>
            <field domainNo="2" name="retCode" length="6" remark="响应码" className="String"/>
            <field domainNo="3" name="bnkNbr" length="4" remark="银行代号" className="String"/>
            <field domainNo="4" name="source" length="2" remark="交易来源" className="String"/>
            <field domainNo="5" name="brnNo" length="6" remark="网点代号" className="String"/>
            <field domainNo="6" name="opeNo" length="6" remark="操作员号" className="String"/>
            <field domainNo="7" name="seqNo" length="6" remark="流水号" className="Integer"/>
            <field domainNo="8" name="option" length="8" remark="标志位" className="String"/>
            <field domainNo="9" name="custNbr" length="19" remark="证件号码" className="String"/>
            <field domainNo="10" name="cardNbr" length="19" remark="卡号" className="String"/>
            <field domainNo="11" name="tagType" length="5" remark="标签类型" className="String"/>
            <field domainNo="12" name="tagCode" length="4" remark="标签代码" className="String"/>
            <field domainNo="13" name="tagInfo" length="20" remark="标签内容" className="String"/>
            <field domainNo="14" name="resvd" length="200" remark="保留域" className="String"/>
        </response>
    </message>
</alatka-messages>
```

#### XML 文件名

```
0601.9008.fixed.xml
```

### 3.加载配置文件

```
String classpath = "classpath:META-INF/messages"; // 0601.9008.fixed.xml 文件类路径
MessageDefinitionBuilder messageDefinitionBuilder = new FixedYamlMessageDefinitionBuilder(classpath);
messageDefinitionBuilder.build();
```

### 4.报文打包解包

```
String reqIdentity = "fixed:0601:9008:request";
String reqHexStr = "303630312020202020203930303839393939393050523030303030303234343830334331202020202020320"; // 请求报文 HEX 字符串
MessageHolder reqMessageHolder = MessageBuilder.init(reqIdentity).unpack(reqHexStr); // HEX 字符串解包为 MessageHolder 请求 实例
// reqMessageHolder 后续处理

String respIdentity = "fixed:0601:9008:response";
MessageHolder respMessageHolder = MessageHolder.newInstance(respIdentity);
respMessageHolder.put(1,"9008"); // 1域赋值
respMessageHolder.put("retCode","000000"); // 2域赋值
respMessageHolder.put(3,"06001"); // 3域赋值
// respMessageHolder 其他域赋值...
byte[] respBytes = MessageBuilder.init(respIdentity).pack(respMessageHolder); // MessageHolder 响应实例打包为 byte[]
// respBytes 后续处理
```

## 更多资源

### [📖 - Wiki 文档](https://gitee.com/asuka2001/alatka-messages/wikis)

### [🚀 - 一键快速试用](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%B8%80%E3%80%81%E4%B8%80%E9%94%AE%E8%AF%95%E7%94%A8)

### [📊 - 性能测试结果](https://gitee.com/asuka2001/alatka-messages/wikis/%E5%85%AB%E3%80%81%E6%80%A7%E8%83%BD%E6%B5%8B%E8%AF%95)

### [📋 - 版本变更说明](CHANGELOG.md)

### [🔗 - GitHub 仓库](https://github.com/goGetSomeFries/alatka-messages)

## 各卡组织支持情况

| 卡组织  | 基础域      | 子域       | 备注  |
|:----:|----------|----------|:---:|
|  银联  | **全部支持** | **全部支持** |  /  |
| Jcb  | **全部支持** | **全部支持** |  /  |
|  连通  | **全部支持** | **全部支持** |  /  |
| 万事网联 | **全部支持** | **全部支持** |  /  |
| 万事达  | **全部支持** | 部分支持     | 待验证 |
|  美运  | **全部支持** | 部分支持     | 待验证 |
| Visa | **全部支持** | 部分支持     | 待验证 |

### ISO 8583 测试报文收集

欢迎提供 ISO 8583 测试报文，用于优化完善各类子域解析功能，建议如下：

- 卡组织`visa`、`美运`、`万事达`含**各类子域**测试报文（`银联`、`Jcb`、`万事网联`、`连通`已测试通过，如有报文也欢迎提供）
- 提供原始报文**16进制字符串**、**Base64字符串**或其他格式
- 提供解析后各域的值，用于验证对比测试
- 如有条件可提供报文配置信息或相关接口文档

## 致谢

如果觉得好用，欢迎推荐给身边同事同学朋友；也欢迎各位的 Issue 和 star，问题会及时回复，再次感谢大家的支持！