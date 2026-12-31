# alatka-messages

> **Fixed-format** / **ISO 8583** message parsing tool. Supports message specifications of **Visa**, **MasterCard**,
> **JCB**, **American Express**, **UnionPay**, **American Express Network**, **NetsUnion**, etc. Supports nested
> subfield parsing, Java type mapping, and hot reload.

[![JDK](https://img.shields.io/badge/JDK-17+-orange?style=flat)]()
[![Version](https://img.shields.io/badge/version-3.25.0--jdk17-brightgreen?style=flat)](https://github.com/goGetSomeFries/alatka-messages/releases/tag/v3.25.0-jdk17)
[![Stars](https://img.shields.io/github/stars/goGetSomeFries/alatka-messages?style=flat&logo=github)](https://github.com/goGetSomeFries/alatka-messages/stargazers)
[![Gitee Stars](https://gitee.com/asuka2001/alatka-messages/badge/star.svg?theme=dark)](https://gitee.com/asuka2001/alatka-messages/stargazers)
[![Aliyun Packages](https://img.shields.io/badge/Maven%20Repo-Aliyun%20Packages-orange?logo=alibabacloud)](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/9.maven%E5%BC%95%E5%85%A5%E7%9B%B8%E5%85%B3%E4%BE%9D%E8%B5%96)
[![GitHub Packages](https://img.shields.io/badge/Maven%20Repo-Github%20Packages-2dba4e?logo=github)](https://github.com/goGetSomeFries?tab=packages&repo_name=alatka-messages)
<br>
[![codecov](https://codecov.io/gh/goGetSomeFries/alatka-messages/graph/badge.svg?token=NMVSLIKMJV)](https://codecov.io/gh/goGetSomeFries/alatka-messages)
[![Test Coverage](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/test-coverage.yml/badge.svg)](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/test-coverage.yml)
[![Publish Release](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-release.yml/badge.svg)](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-release.yml)
[![Publish Snapshot](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-snapshot.yml/badge.svg)](https://github.com/goGetSomeFries/alatka-messages/actions/workflows/publish-snapshot.yml)

## Features

- Unified processing for **fixed-format** and **ISO 8583** messages
- Supports message specifications of **Visa**, **MasterCard**, **JCB**, **American Express**, **UnionPay**,
  **American Express Network**, **NetsUnion**, etc.
- Supports **ISO 8583 subfields** and **nested subfields** parsing
- Automatically maps message field values to Java types (`String` / `Boolean` / `Integer` / `BigDecimal` / `LocalDate` /
  `List` / `Map` / POJO, etc.)
- Supports four configuration methods: **YAML**, **XML**, **Annotation**, and **Database Table**
- **YAML** / **XML** / **Database Table** support dynamic configuration and hot reload

<img src="assets/images/main.en.png" width=60%>

## Project Structure

| Module                                  | Description                                                              |
|-----------------------------------------|--------------------------------------------------------------------------|
| **alatka-messages-core**                | Core module, including message configuration parsing and execution logic |
| **alatka-messages-spring-boot-starter** | Spring Boot auto-configuration support for **alatka-messages-core**      |
| **alatka-messages-admin**               | Admin module providing message maintenance and online testing features   |
| **alatka-messages-example**             | Usage examples (Spring Boot Web project, can be run directly)            |

## Version Correspondence

| alatka-messages | alatka / alatka-dependencies / alatka-admin-common |
|-----------------|----------------------------------------------------|
| `3.25.0-jdk17`  | `2.2.0-jdk17`                                      |
| `3.24.0-jdk17`  | `2.1.0-jdk17`                                      |
| `3.23.0-jdk17`  | `1.92.0-jdk17`&`2.0.0-jdk17`                       |
| `3.22.0-jdk17`  | `1.91.0-jdk17`                                     |
| `3.21.0-jdk17`  | `1.90.0-jdk17`                                     |
| `3.20.0-jdk17`  | `1.89.0-jdk17`                                     |
| `3.19.0-jdk17`  | `1.88.0-jdk17`                                     |
| `3.18.0-jdk17`  | `1.87.0-jdk17`                                     |
| `3.17.0-jdk17`  | `1.86.0-jdk17`                                     |
| `3.16.0-jdk17`  | `1.82.0-jdk17`~`1.85.0-jdk17`                      |
| `3.15.0-jdk17`  | `1.81.0-jdk17`                                     |
| `3.14.0-jdk17`  | `1.73.0-jdk17`~`1.80.0-jdk17`                      |
| `3.13.0-jdk17`  | `1.69.0-jdk17`~`1.72.0-jdk17`                      |
| `3.12.0-jdk17`  | `1.68.0-jdk17`                                     |
| `3.11.0-jdk17`  | `1.67.0-jdk17`                                     |
| `3.10.0-jdk17`  | `1.65.0-jdk17`~`1.66.0-jdk17`                      |
| `3.9.0-jdk17`   | `1.62.0-jdk17`~`1.64.0-jdk17`                      |
| `3.8.0-jdk17`   | `1.60.0-jdk17`~`1.61.0-jdk17`                      |
| `3.7.1-jdk17`   | `1.58.0-jdk17`~`1.59.0-jdk17`                      |
| `3.7.0-jdk17`   | `1.56.0-jdk17`~`1.57.0-jdk17`                      |
| `3.6.0-jdk17`   | `1.55.0-jdk17`                                     |

### Artifact Dependency Configuration

Artifacts of `alatka-messages` and `alatka` have been uploaded to both **Aliyun Packages** and
**GitHub Packages**. **To build or use `alatka-messages` as a dependency, the following configuration is required**:
[ 👉 Maven Dependency Introduction](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/9.maven%E5%BC%95%E5%85%A5%E7%9B%B8%E5%85%B3%E4%BE%9D%E8%B5%96)

### JDK Version Support

> This project provides both **[JDK 8](https://github.com/goGetSomeFries/alatka-messages/tree/master)** and
> **[JDK 17](https://github.com/goGetSomeFries/alatka-messages/tree/master-jdk17)** versions.
> The two versions have the same functionality and differ only in the compilation target.
> Please choose the version that matches your runtime environment. For details, see
> [👉 Spring Boot 3.x Support](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/16.Spring%20Boot%203.x%E6%94%AF%E6%8C%81).

## Getting Started

### 1. Maven Dependency

```xml

<dependencies>
    <dependency>
        <groupId>com.alatka.messages</groupId>
        <artifactId>alatka-messages-core</artifactId>
        <version>3.25.0-jdk17</version>
    </dependency>
    <!-- Required for XML configuration -->
    <dependency>
        <groupId>com.fasterxml.jackson.dataformat</groupId>
        <artifactId>jackson-dataformat-xml</artifactId>
        <version>2.19.2</version>
    </dependency>
</dependencies>
```

### 2. Message Configuration (XML Example)

#### XML File Content

```xml
<?xml version="1.0" encoding="UTF-8" ?>
<alatka-messages xmlns="http://messages.alatka.com" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                 xsi:schemaLocation="http://messages.alatka.com alatka-messages.xsd">
    <message type="fixed" group="0601" code="9008" remark="Customer Query Transaction">
        <request>
            <field domainNo="1" name="trxType" length="4" remark="Transaction Code" className="String"/>
            <field domainNo="2" name="retCode" length="6" remark="Response Code" className="String"/>
            <field domainNo="3" name="bnkNbr" length="4" remark="Bank Code" className="String"/>
            <field domainNo="4" name="source" length="2" remark="Transaction Source" className="String"/>
            <field domainNo="5" name="brnNo" length="6" remark="Branch Code" className="String"/>
            <field domainNo="6" name="opeNo" length="6" remark="Operator ID" className="String"/>
            <field domainNo="7" name="seqNo" length="6" remark="Sequence Number" className="Integer"/>
            <field domainNo="8" name="option" length="8" remark="Option Flag" className="String"/>
            <field domainNo="9" name="custNbr" length="19" remark="Customer ID Number" className="String"/>
            <field domainNo="10" name="cardNbr" length="19" remark="Card Number" className="String"/>
            <field domainNo="11" name="tagType" length="5" remark="Tag Type" className="String"/>
            <field domainNo="12" name="tagCode" length="4" remark="Tag Code" className="String"/>
            <field domainNo="13" name="tagInfo" length="20" remark="Tag Content" className="String"/>
            <field domainNo="14" name="resvd" length="200" remark="Reserved" className="String"/>
        </request>
        <response>
            <field domainNo="1" name="trxType" length="4" remark="Transaction Code" className="String"/>
            <field domainNo="2" name="retCode" length="6" remark="Response Code" className="String"/>
            <field domainNo="3" name="bnkNbr" length="4" remark="Bank Code" className="String"/>
            <field domainNo="4" name="source" length="2" remark="Transaction Source" className="String"/>
            <field domainNo="5" name="brnNo" length="6" remark="Branch Code" className="String"/>
            <field domainNo="6" name="opeNo" length="6" remark="Operator ID" className="String"/>
            <field domainNo="7" name="seqNo" length="6" remark="Sequence Number" className="Integer"/>
            <field domainNo="8" name="option" length="8" remark="Option Flag" className="String"/>
            <field domainNo="9" name="custNbr" length="19" remark="Customer ID Number" className="String"/>
            <field domainNo="10" name="cardNbr" length="19" remark="Card Number" className="String"/>
            <field domainNo="11" name="tagType" length="5" remark="Tag Type" className="String"/>
            <field domainNo="12" name="tagCode" length="4" remark="Tag Code" className="String"/>
            <field domainNo="13" name="tagInfo" length="20" remark="Tag Content" className="String"/>
            <field domainNo="14" name="resvd" length="200" remark="Reserved" className="String"/>
        </response>
    </message>
</alatka-messages>
```

#### XML File Name

```
0601.9008.fixed.xml
```

### 3. Load Configuration

```
String classpath= "classpath:META-INF/messages"; // Directory containing 0601.9008.fixed.xml
MessageDefinitionBuilder messageDefinitionBuilder = new FixedYamlMessageDefinitionBuilder(classpath);
messageDefinitionBuilder.build();
```

### 4. Message Pack / Unpack

```
// Unpack example
String reqIdentity = "fixed:0601:9008:request";
String reqHexStr = "303630312020202020203930303839393939393050523030303030303234343830334331202020202020320";
MessageHolder reqMessageHolder = MessageBuilder.init(reqIdentity).unpack(reqHexStr);
// Further processing of reqMessageHolder

// Pack example
String respIdentity = "fixed:0601:9008:response";
MessageHolder respMessageHolder = MessageHolder.newInstance(respIdentity);
respMessageHolder.put(1,"9008"); // field-1
respMessageHolder.put("retCode","000000"); // filed-2
respMessageHolder.put(3,"06001"); // field-3
// Set other fields...
byte[] respBytes = MessageBuilder.init(respIdentity).pack(respMessageHolder); // MessageHolder 响应实例打包为 byte[]
// Further processing of respBytes
```

## More Resources

### [📖 - Wiki Documentation](https://gitee.com/asuka2001/alatka-messages/wikis)

### [🚀 - Quick Start / Try Online](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%B8%80%E3%80%81%E4%B8%80%E9%94%AE%E8%AF%95%E7%94%A8)

### [📊 - Performance Test Results](https://gitee.com/asuka2001/alatka-messages/wikis/%E5%85%AB%E3%80%81%E6%80%A7%E8%83%BD%E6%B5%8B%E8%AF%95)

### [📋 - Changelog](CHANGELOG.md)

### [🔗 - Gitee](https://gitee.com/asuka2001/alatka-messages)

## Card Scheme Support Status

|       Card Scheme        |    Basic Fields     |      Subfields      |     Notes      |
|:------------------------:|:-------------------:|:-------------------:|:--------------:|
|         UnionPay         | **Fully Supported** | **Fully Supported** |       /        |
|           JCB            | **Fully Supported** | **Fully Supported** |       /        |
| American Express Network | **Fully Supported** | **Fully Supported** |       /        |
|        NetsUnion         | **Fully Supported** | **Fully Supported** |       /        |
|        MasterCard        | **Fully Supported** | Partially Supported | To be verified |
|     American Express     | **Fully Supported** | Partially Supported | To be verified |
|           Visa           | **Fully Supported** | Partially Supported | To be verified |

### ISO 8583 Test Message Collection

We welcome contributions of ISO 8583 test messages to help improve and complete subfield parsing support. Suggestions:

- Test messages from card schemes (`Visa` / `American Express` / `MasterCard`) that contain **various subfields** (
  `UnionPay` / `JCB` / `NetsUnion` have already been tested; additional messages are also welcome)
- Provide the original message in **hex string**, **Base64**, or other formats
- Provide the parsed field values for verification and comparison
- If possible, provide message configuration or related interface documentation

## Acknowledgments

If you find this project useful, please recommend it to your colleagues and friends. Issues and Stars are also welcome.
We will reply promptly. Thank you for your support!