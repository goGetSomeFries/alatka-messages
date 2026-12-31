# Changelog

## [v3.25.0-jdk17] - 2026-12-31

### Changed

- **alatka-rule-spring-boot-starter** 报文「部署」/「回退」接口，需依赖 **alatka-admin-common**（已设为 optional），
  并配置`alatka.rule.controller.enabled=true`（默认开启）后生效
- **alatka-messages-admin** HTTP 客户端功能重构到 **alatka-admin-common** 模块

### Build

- 新增 GitHub Actions 单元测试覆盖率 Workflow，集成 JaCoCo 和 Codecov

[v3.25.0-jdk17]: https://gitee.com/asuka2001/alatka-messages/compare/v3.24.0-jdk17...v3.25.0-jdk17

## [v3.24.0-jdk17] - 2026-12-28

### Added

- **版本回退功能**：新增 `MessageDefinitionBuilder#fallback()`，按报文构建次序内部维护两套版本，多次调用可在两个版本间来回切换
- **alatka-messages-spring-boot-starter** 新增报文 部署/回退 接口（`/message/deploy`、`/message/fallback`），可通过
  `alatka.messages.controller.enabled=false` 关闭
- **alatka-messages-admin** 模块增加 favicon.ico

### Changed

- **alatka-messages-admin** 模块公共功能（异常处理、前端基础设施等）迁移至 **alatka-admin-common** 模块，并引入其 POM 依赖
- **BREAKING:** **alatka-messages-admin** 模块远程调用报文部署接口规范变更
    - **迁移说明**：请改用 **alatka-messages-spring-boot-starter** 提供的部署/回退接口；如无需暴露该接口，可通过配置关闭

### Security

- **alatka-messages-admin** 部署与回退功能移除「路径」参数，不再支持用户自定义路径输入，降低安全风险
  ![message.html 回退功能](assets/images/v3_24_0/1.png)

### Fixed

- 修复 **alatka-messages-admin** `message.html` 页面回退功能实现

[v3.24.0-jdk17]: https://gitee.com/asuka2001/alatka-messages/compare/v3.23.0-jdk17...v3.24.0-jdk17

## [v3.23.0-jdk17] - 2026-12-17

### Added

- 新增 Github Actions 自动发布功能

### Changed

- 优化 README 内容，并提供英文版本

[v3.23.0-jdk17]: https://gitee.com/asuka2001/alatka-messages/compare/v3.22.0-jdk17...v3.23.0-jdk17

## [v3.22.0-jdk17] - 2026-12-14

### Added

- 热更新支持一致性保障：默认保证写一致性（原子发布），可通过配置`alatka.messages.refresh-consistency.enabled`设置为`true`(默认
  `false`)
  开启读写一致性，参考[ :point_right: 报文配置在线刷新](https://gitee.com/asuka2001/alatka-messages/wikis/%E4%BA%94%E3%80%81%E8%BF%9B%E9%98%B6%E7%9F%A5%E8%AF%86/2.%E6%8A%A5%E6%96%87%E9%85%8D%E7%BD%AE%E5%9C%A8%E7%BA%BF%E5%88%B7%E6%96%B0)
    - **alatka-messages-spring-boot-starter** 模块 **application.yaml** 文件支持
      `alatka.messages.refresh-consistency.enabled`配置

### Changed

- **BREAKING:** `MessageHolderUtil`重构为 `MessageValueAccessor`
    - 调用`MessageHolderUtil`静态方法改为实现`MessageValueAccessor`接口，继承其 **default** 方法
    - 删除`MessageHolderUtil#getByDomainNo(MessageDefinition, Object, Integer)`方法
- **BREAKING:** 多种 `MessageDefinitionBuilder` 同时调用 `build()` / `refresh()` 时的覆盖策略调整：
    - 原行为：以单个报文定义（`MessageDefinition`）为单元进行覆盖更新
    - 新行为：以 `MessageDefinitionBuilder` 实例为单元进行整体覆盖更新
    - **迁移说明**：如需对报文项做增量新增或局部替换，请改用 `CompositeMessageDefinitionBuilder` 进行组合管理
- `ExecutionContext.Wrapper` 从静态内部类（nested static class）改为内部类（nested class）
- 优化 `MessageDefinitionContext`，引入 `MessageDefinitionSnapshot` 机制，提升热更新时的原子性与稳定性

### Fixed

- 若干单元测试类加载报文配置路径问题修复

[v3.22.0-jdk17]: https://gitee.com/asuka2001/alatka-messages/compare/v3.21.0-jdk17...v3.22.0-jdk17

## [v3.21.0-jdk17] - 2026-12-08

### Fixed

- 修复 Windows 系统下不支持带冒号（`:`）文件名导致的基准测试数据加载问题
- 增强字节数组范围拷贝的边界校验（`BytesUtil#copyOfRange(byte[], int, int)`），避免报文数据不完整时出现越界拷贝

### Changed

- 回退 `AbstractMessageDefinitionBuilder#refresh()` 中的清理逻辑（移除对上下文的强制 clear()），避免
  `CompositeMessageDefinitionBuilder`热更新过程中出现配置数据覆盖

[v3.21.0-jdk17]: https://gitee.com/asuka2001/alatka-messages/compare/v3.20.0-jdk17...v3.21.0-jdk17
