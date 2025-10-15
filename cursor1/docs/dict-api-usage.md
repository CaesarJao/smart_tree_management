# 数据字典管理API使用说明

## 概述
数据字典管理功能提供了完整的CRUD操作，支持分页查询、条件查询、按类型查询等功能。

## 数据库表结构
```sql
CREATE TABLE `sys_dict` (
    `dict_id` INT AUTO_INCREMENT PRIMARY KEY,
    `dict_type` VARCHAR(50) NOT NULL COMMENT '字典类型，如tree_species, pest_type, issue_type',
    `dict_code` VARCHAR(50) NOT NULL COMMENT '字典编码',
    `dict_value` VARCHAR(100) NOT NULL COMMENT '字典显示值',
    `sort_order` INT DEFAULT 0 COMMENT '排序',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY `unique_dict` (`dict_type`, `dict_code`)
) COMMENT '系统字典表，存储：树木种类、病虫害类型、问题类型等';
```

## API接口说明

### 1. 查询字典列表（分页）
- **请求路径**: `/system/dicts`
- **请求方式**: `GET`
- **请求参数**:
  - `dictType` (可选): 字典类型
  - `dictCode` (可选): 字典编码（模糊查询）
  - `dictValue` (可选): 字典值（模糊查询）
  - `page` (可选): 页码，默认1
  - `size` (可选): 每页大小，默认10

**请求示例**:
```
GET /system/dicts?dictType=tree_species&page=1&size=20
```

**响应示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": {
    "total": 5,
    "list": [
      {
        "dictId": 1,
        "dictType": "tree_species",
        "dictCode": "pine",
        "dictValue": "松树",
        "sortOrder": 1,
        "createdAt": "2024-01-15 10:30:00"
      }
    ],
    "page": 1,
    "size": 20,
    "pages": 1
  }
}
```

### 2. 根据ID查询字典详情
- **请求路径**: `/system/dicts/{id}`
- **请求方式**: `GET`

**请求示例**:
```
GET /system/dicts/1
```

**响应示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": {
    "dictId": 1,
    "dictType": "tree_species",
    "dictCode": "pine",
    "dictValue": "松树",
    "sortOrder": 1,
    "createdAt": "2024-01-15 10:30:00"
  }
}
```

### 3. 新增字典
- **请求路径**: `/system/dicts`
- **请求方式**: `POST`

**请求示例**:
```json
{
  "dictType": "tree_species",
  "dictCode": "oak",
  "dictValue": "橡树",
  "sortOrder": 2
}
```

**响应示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": 2
}
```

### 4. 修改字典
- **请求路径**: `/system/dicts`
- **请求方式**: `PUT`

**请求示例**:
```json
{
  "dictId": 1,
  "dictType": "tree_species",
  "dictCode": "pine",
  "dictValue": "松树(更新)",
  "sortOrder": 1
}
```

**响应示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": true
}
```

### 5. 删除字典
- **请求路径**: `/system/dicts/{id}`
- **请求方式**: `DELETE`

**请求示例**:
```
DELETE /system/dicts/1
```

**响应示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": true
}
```

### 6. 根据字典类型查询字典列表
- **请求路径**: `/system/dicts/type/{dictType}`
- **请求方式**: `GET`

**请求示例**:
```
GET /system/dicts/type/tree_species
```

**响应示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": [
    {
      "dictId": 1,
      "dictType": "tree_species",
      "dictCode": "pine",
      "dictValue": "松树",
      "sortOrder": 1
    },
    {
      "dictId": 2,
      "dictType": "tree_species",
      "dictCode": "oak",
      "dictValue": "橡树",
      "sortOrder": 2
    }
  ]
}
```

### 7. 获取所有字典类型
- **请求路径**: `/system/dicts/types`
- **请求方式**: `GET`

**请求示例**:
```
GET /system/dicts/types
```

**响应示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": [
    "tree_species",
    "pest_type",
    "issue_type",
    "tree_status"
  ]
}
```

## 错误处理
所有接口都使用统一的错误响应格式：
```json
{
  "code": 0,
  "msg": "错误信息",
  "data": null
}
```

常见错误：
- 字典不存在
- 该字典类型下已存在相同编码的字典
- 参数验证失败

## 部署说明
1. 确保MySQL数据库已启动，端口3306
2. 执行 `src/main/resources/sql/create_sys_dict_table.sql` 创建表结构
3. 启动SpringBoot应用
4. 访问 `http://localhost:8080` 进行测试
