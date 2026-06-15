> 2.0

# 平台总体需求说明（源自 req1）

> Cursor / Harness 正式需求文档。根目录 `req1.md` 仅作入口指针。

## 1. 技术栈

### 1.1 系统环境

- Java EE 8
- Servlet 3.0
- Apache Maven 3

### 1.2 主框架

- Spring Boot 2.2.x
- Spring Framework 5.2.x
- Apache Shiro 1.7

### 1.3 持久层

- Apache MyBatis 3.5.x
- Hibernate Validation 6.0.x
- Alibaba Druid 1.2.x

### 1.4 视图层

- Bootstrap 3.3.7
- Thymeleaf 3.0.x

## 2. 数据库

- 同时支持 **SQLite** 与 **MySQL**
- 通过 Spring Profile（如 `sqlite` / `mysql`）切换，默认 SQLite

## 3. 业务功能

- **无人机信息管理**：录入、查询、修改、删除
- **AI 扩展属性**：新增/更新时自动生成标签、维护建议、风险等级（无 API Key 时降级模板）
- 列表支持按编号/型号/厂商关键字检索

## 4. 架构与工程约束

- 基础功能设计参考 **RuoYi** 风格（登录、权限、列表页 CRUD）
- **Service、Repository**：接口与实现分属不同包（`service` + `service.impl`，`repository` + `repository.impl`）
- **拦截器**：独立 `interceptor` 包，记录请求方法、URI、耗时
- **注解优先**：减少 XML，MyBatis SQL 映射 XML 除外
- **四层架构**：`controller → service → domain ← repository`，禁止跨层

## 4.1 SQLite 编号唯一性

- `uav_code` 仅对 **未删除**（`deleted=0`）记录唯一
- 软删除后可 **重用同一编号**（部分唯一索引 `WHERE deleted=0`）
- 启动时 `SqliteUavCodeUniqueMigrator` 自动迁移旧库列级 UNIQUE

## 5. 关联文档

| 类型 | 路径 |
|------|------|
| 无人机需求 | [drone-management-spec.md](drone-management-spec.md) |
| 无人机设计 | [../02-design-docs/drone-management-design.md](../02-design-docs/drone-management-design.md) |
| API | [../04-api-docs/drone-api.md](../04-api-docs/drone-api.md) |
| 功能总表 | [../func.md](../func.md) |

## 6. 验收要点

- [x] Profile 切换 SQLite/MySQL 均可启动
- [x] Shiro 登录后可访问 `/drones`
- [x] CRUD + AI 字段写入正常
- [x] 删除后同编号可再次新增（SQLite）
- [x] Thymeleaf + Bootstrap 3.3.7 列表/编辑页
- [x] `mvn clean verify -Pharness-new` 通过（在 `baseplatform` 目录执行）
