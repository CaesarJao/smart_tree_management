# 数据字典API测试指南

## 启动应用
```bash
mvn spring-boot:run
```

## 测试步骤

### 1. 创建数据库表
首先需要在MySQL中执行以下SQL创建表：
```sql
-- 执行 src/main/resources/sql/create_sys_dict_table.sql 中的SQL语句
```

### 2. 测试API接口

#### 2.1 获取所有字典类型
```bash
curl -X GET "http://localhost:8080/system/dicts/types"
```

#### 2.2 查询字典列表（分页）
```bash
curl -X GET "http://localhost:8080/system/dicts?page=1&size=10"
```

#### 2.3 根据字典类型查询
```bash
curl -X GET "http://localhost:8080/system/dicts/type/tree_species"
```

#### 2.4 新增字典
```bash
curl -X POST "http://localhost:8080/system/dicts" \
  -H "Content-Type: application/json" \
  -d '{
    "dictType": "test_type",
    "dictCode": "test_code",
    "dictValue": "测试值",
    "sortOrder": 1
  }'
```

#### 2.5 根据ID查询字典详情
```bash
curl -X GET "http://localhost:8080/system/dicts/1"
```

#### 2.6 修改字典
```bash
curl -X PUT "http://localhost:8080/system/dicts" \
  -H "Content-Type: application/json" \
  -d '{
    "dictId": 1,
    "dictType": "tree_species",
    "dictCode": "pine",
    "dictValue": "松树(更新)",
    "sortOrder": 1
  }'
```

#### 2.7 删除字典
```bash
curl -X DELETE "http://localhost:8080/system/dicts/1"
```

## 预期结果
所有接口都应该返回统一的响应格式：
```json
{
  "code": 1,
  "msg": "success",
  "data": "具体数据"
}
```

错误时返回：
```json
{
  "code": 0,
  "msg": "错误信息",
  "data": null
}
```
