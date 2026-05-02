# Vehicle API 使用说明

## 1. 启动顺序

1. 启动 PostgreSQL（docker compose）。
2. 启动应用：`./mvnw spring-boot:run`
3. 打开 Postman，导入集合文件：`docs/vehicle-api.postman_collection.json`

## 2. 如何在 Postman 调用

1. 打开集合 `Connected Car Backend Platform - Vehicle API`。
2. 先运行 `Create Vehicle`。
3. 成功后集合变量 `vehicleId` 会自动写入（脚本已配置）。
4. 运行 `Get Vehicle By Id` 或 `List Vehicles`。

## 3. 如何查看参数

### Create Vehicle (`POST /api/v1/vehicles`)

请求 JSON 字段：
- `vin`：必填，长度必须 17。
- `plateNumber`：必填，最大 20。
- `manufacturer`：必填，最大 100。
- `model`：必填，最大 100。

说明：
- `vin` 和 `plateNumber` 在服务层会做 `trim + upper-case` 规范化。
- `vin` 必须唯一，重复会返回 409。

### Get Vehicle By Id (`GET /api/v1/vehicles/{id}`)

路径参数：
- `id`：UUID。

### List Vehicles (`GET /api/v1/vehicles`)

- 当前版本无参数，直接返回全部车辆。

## 4. 返回结构

成功返回 `VehicleResponse` 字段：
- `id`
- `vin`
- `plateNumber`
- `manufacturer`
- `model`
- `status`（默认 `ACTIVE`）
- `createdAt`
- `updatedAt`

## 5. 错误返回结构

统一错误体 `ApiErrorResponse`：
- `timestamp`
- `status`
- `error`
- `message`
- `path`

常见状态码：
- `201`：创建成功。
- `200`：查询成功。
- `400`：参数校验失败。
- `404`：按 ID 查询不存在。
- `409`：VIN 冲突。
- `500`：服务端异常。

## 6. 常见排查

1. `Connection refused`：确认 PostgreSQL 和应用都已启动。
2. `404 /api/v1/vehicles/...`：确认请求路径前缀是 `/api/v1`。
3. `400 vin must be exactly 17 characters`：VIN 长度不符合要求。
4. `409 Vehicle vin already exists`：VIN 已存在，换一个 VIN 重试。
