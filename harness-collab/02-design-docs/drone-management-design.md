> 2.0

# 无人机管理设计说明

## 架构分层
- `controller -> service -> repository -> domain`
- Service、Repository 均采用接口与实现分离。

## 数据设计

- 表：`t_uav`（SQLite / MySQL 共用逻辑名）
- 主字段：`uav_code/model/manufacturer/max_payload/max_altitude/max_flight_time/.../status/deleted`
- AI 字段：`ai_generated` + `remark`（存 AI 建议 JSON 或降级文案）

### SQLite 编号唯一性

- **禁止**列级 `UNIQUE(uav_code)`（软删后无法复用编号）
- 使用部分唯一索引：`CREATE UNIQUE INDEX ... ON t_uav(uav_code) WHERE deleted = 0`
- 启动组件：`SqliteUavCodeUniqueMigrator` 自动检测旧库并迁移

## 技术要点
- MyBatis Mapper XML 实现 CRUD。
- Profile `sqlite/mysql` 切换 datasource。
- Shiro INI Realm 提供最小认证授权。
- 拦截器输出请求方法、URI、耗时日志。

## AI 方案
- 封装 `AiAttributeService`。
- 有 API Key 时调用外部 LLM，无 Key 时使用降级模板值。
