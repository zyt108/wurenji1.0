> 2.0

# Drone API

## 概述
- 基础路径：`/drones`
- 认证方式：Shiro Session 登录
- 版本：v1

## 接口列表
- `GET /drones` 页面查询
- `GET /drones/new` 新增页
- `GET /drones/{id}/edit` 修改页（表单预填）
- `GET /drones/api` 列表 API
- `POST /drones` 新增
- `POST /drones/{id}` 修改
- `DELETE /drones/{id}` 删除

## 接口详情

### GET /drones/api
- 描述：按关键字查询无人机列表
- Query：`keyword`（可选）
- 成功响应：
```json
{
  "success": true,
  "message": "OK",
  "data": [
    {
      "id": 1,
      "code": "D-001",
      "model": "M1",
      "manufacturer": "DJI",
      "maxPayload": 10.5,
      "maxFlightMinutes": 45,
      "status": "READY",
      "aiTags": "基础巡检,通用任务",
      "aiRiskLevel": "LOW"
    }
  ]
}
```

### POST /drones
- 描述：新增无人机并触发 AI 属性生成
- Form：`code/model/manufacturer/maxPayload/maxFlightMinutes/status/remark`
- 成功响应：302 重定向到 `/drones`

### GET /drones/new
- 描述：进入新增无人机页面（独立表单页）
- 成功响应：Thymeleaf 模板 `drones/create`

### GET /drones/{id}/edit
- 描述：进入修改页，加载当前无人机字段

### POST /drones/{id}
- 描述：提交修改并触发 AI 属性刷新；校验失败时仍停留在修改页

### DELETE /drones/{id}
- 描述：删除无人机
- 成功响应：
```json
{
  "success": true,
  "message": "OK",
  "data": null
}
```

## 错误码
- `success=false`：业务失败
- 常见信息：`无人机不存在`、参数校验错误

## 变更记录
- `v1`：初版无人机管理接口，包含 CRUD 与 AI 属性增强。
