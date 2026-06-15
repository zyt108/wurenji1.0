> 2.0

# 无人机管理系统（wurenji 1.0 / Cursor Harness 版）

基于 Spring Boot 2.2 + Shiro + MyBatis + Thymeleaf 的无人机管理系统。

## 快速开始（Windows）

```bat
fix-cmd-crlf.ps1
run-spring-boot.cmd
```

浏览器访问：http://localhost:8081/login

| 账号 | 密码 |
|------|------|
| admin | admin123 |
| operator | operator123 |

## 主要功能

- 用户登录（Shiro）
- 无人机增删改查、关键字搜索
- 独立新增页 `/drones/new`
- AI 属性增强（无 API Key 时模板降级）

## 测试

```bat
mvnw.cmd clean verify -Pharness-new
```

## 文档

- 需求 / 设计 / API：`harness-collab/`
- AI 协作协议：`AGENTS.md`
