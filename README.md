# 固定格式/8583报文解析工具

### 写在开头

目前市面上的固定格式/8583解析工具存在以下问题：

- 不支持子域解析；
- 报文域只支持String类型映射，类型转换需手动进行二次处理；
- 大部分通过java注解方式进行配置，无法做热部署；

该工具包对以上不足进行了优化升级，完美解决以上问题。

### 功能概述

- 支持固定格式和8583报文解析，配置方式和解析方式做到处理统一；
- 支持各卡组织（visa/万事达/美运/jcb/银联/连通/网联）报文规范；
- 支持8583**子域**及其**嵌套子域**解析；
- 支持报文域值类型**映射java类型**（Boolean/Integer/String/LocalDate/BigDecimal/List/Map/POJO...）；
- 支持**YAML**、**XML**、**注解**、**数据库表**四种配置形式；
- **YAML**、**XML**、**数据库表**支持动态配置，可做热更新；

<img src="https://foruda.gitee.com/images/1716735852853560264/590b6fd0_2152177.png" width=60%>

### 项目结构

| 模块                                  | 描述                                                             |
|-------------------------------------|----------------------------------------------------------------|
| alatka-messages-core                | 核心模块，包括报文配置解析和执行                                               |
| alatka-messages-spring-boot-starter | alatka-messages-core模块包装的SpringBoot Starter，支持自动装配             |
| alatka-messages-admin               | 后台管理模块                                                         |
| alatka-messages-example             | alatka-messages-admin & alatka-messages-spring-boot-starter 示例 |

### 版本对应关系

| alatka-messages | alatka-dependencies       | alatka                    |
|-----------------|---------------------------|---------------------------|
| 3.22.0-jdk17    | 1.91.0-jdk17              | 1.91.0-jdk17              |
| 3.21.0-jdk17    | 1.90.0-jdk17              | 1.90.0-jdk17              |
| 3.20.0-jdk17    | 1.89.0-jdk17              | 1.89.0-jdk17              |
| 3.19.0-jdk17    | 1.88.0-jdk17              | 1.88.0-jdk17              |
| 3.18.0-jdk17    | 1.87.0-jdk17              | 1.87.0-jdk17              |
| 3.17.0-jdk17    | 1.86.0-jdk17              | 1.86.0-jdk17              |
| 3.16.0-jdk17    | 1.82.0-jdk17-1.85.0-jdk17 | 1.82.0-jdk17-1.85.0-jdk17 |
| 3.15.0-jdk17    | 1.81.0-jdk17              | 1.81.0-jdk17              |
| 3.14.0-jdk17    | 1.73.0-jdk17-1.80.0-jdk17 | 1.73.0-jdk17-1.80.0-jdk17 |
| 3.13.0-jdk17    | 1.69.0-jdk17-1.72.0-jdk17 | 1.69.0-jdk17-1.72.0-jdk17 |
| 3.12.0-jdk17    | 1.68.0-jdk17              | 1.68.0-jdk17              |
| 3.11.0-jdk17    | 1.67.0-jdk17              | 1.67.0-jdk17              |
| 3.10.0-jdk17    | 1.65.0-jdk17-1.66.0-jdk17 | 1.65.0-jdk17-1.66.0-jdk17 |
| 3.9.0-jdk17     | 1.62.0-jdk17-1.64.0-jdk17 | 1.62.0-jdk17-1.64.0-jdk17 |
| 3.8.0-jdk17     | 1.60.0-jdk17-1.61.0-jdk17 | 1.60.0-jdk17-1.61.0-jdk17 |
| 3.7.1-jdk17     | 1.58.0-jdk17-1.59.0-jdk17 | 1.58.0-jdk17-1.59.0-jdk17 |
| 3.7.0-jdk17     | 1.56.0-jdk17-1.57.0-jdk17 | 1.56.0-jdk17-1.57.0-jdk17 |
| 3.6.0-jdk17     | 1.55.0-jdk17              | 1.55.0-jdk17              |

`alatka-messages`、`alatka-dependencies`、`alatka`
相关制品已上传至阿里云仓库，如需下载可进行如下配置：[ :point_right: maven引入相关依赖](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/9.maven%E5%BC%95%E5%85%A5%E7%9B%B8%E5%85%B3%E4%BE%9D%E8%B5%96)

### [ :point_right: 访问wiki查看更多教程](https://gitee.com/asuka2001/alatka-messages/wikis)

### [ :point_right: 点击我一键快速试用](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%B8%80%E3%80%81%E4%B8%80%E9%94%AE%E8%AF%95%E7%94%A8)

### [ :point_right: 性能测试情况](https://gitee.com/asuka2001/alatka-messages/wikis/%E5%85%AB%E3%80%81%E6%80%A7%E8%83%BD%E6%B5%8B%E8%AF%95)

### [ :point_right: 版本变更说明](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%B9%9D%E3%80%81%E7%89%88%E6%9C%AC%E5%8F%98%E6%9B%B4%E8%AF%B4%E6%98%8E)

### github地址

项目同步更新在 github；如有需要，[ :point_right: 点击我访问](https://github.com/goGetSomeFries/alatka-messages)

### 感谢支持

如果觉得好用，欢迎推荐给身边同事同学朋友；也欢迎各位的issues和star，问题会及时回复，再次感谢大家的支持！