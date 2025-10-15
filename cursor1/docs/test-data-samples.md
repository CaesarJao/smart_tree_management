# 数据字典测试数据示例

## 一、基础测试数据

### 1. 树木种类 (tree_species)
```json
[
  {
    "dictType": "tree_species",
    "dictCode": "pine",
    "dictValue": "松树",
    "sortOrder": 1
  },
  {
    "dictType": "tree_species",
    "dictCode": "oak",
    "dictValue": "橡树",
    "sortOrder": 2
  },
  {
    "dictType": "tree_species",
    "dictCode": "maple",
    "dictValue": "枫树",
    "sortOrder": 3
  },
  {
    "dictType": "tree_species",
    "dictCode": "willow",
    "dictValue": "柳树",
    "sortOrder": 4
  },
  {
    "dictType": "tree_species",
    "dictCode": "birch",
    "dictValue": "桦树",
    "sortOrder": 5
  }
]
```

### 2. 病虫害类型 (pest_type)
```json
[
  {
    "dictType": "pest_type",
    "dictCode": "aphid",
    "dictValue": "蚜虫",
    "sortOrder": 1
  },
  {
    "dictType": "pest_type",
    "dictCode": "beetle",
    "dictValue": "甲虫",
    "sortOrder": 2
  },
  {
    "dictType": "pest_type",
    "dictCode": "moth",
    "dictValue": "蛾类",
    "sortOrder": 3
  },
  {
    "dictType": "pest_type",
    "dictCode": "fungus",
    "dictValue": "真菌病害",
    "sortOrder": 4
  }
]
```

### 3. 问题类型 (issue_type)
```json
[
  {
    "dictType": "issue_type",
    "dictCode": "disease",
    "dictValue": "病害",
    "sortOrder": 1
  },
  {
    "dictType": "issue_type",
    "dictCode": "pest",
    "dictValue": "虫害",
    "sortOrder": 2
  },
  {
    "dictType": "issue_type",
    "dictCode": "damage",
    "dictValue": "机械损伤",
    "sortOrder": 3
  },
  {
    "dictType": "issue_type",
    "dictCode": "drought",
    "dictValue": "干旱",
    "sortOrder": 4
  },
  {
    "dictType": "issue_type",
    "dictCode": "waterlog",
    "dictValue": "水涝",
    "sortOrder": 5
  }
]
```

### 4. 树木状态 (tree_status)
```json
[
  {
    "dictType": "tree_status",
    "dictCode": "healthy",
    "dictValue": "健康",
    "sortOrder": 1
  },
  {
    "dictType": "tree_status",
    "dictCode": "sick",
    "dictValue": "病态",
    "sortOrder": 2
  },
  {
    "dictType": "tree_status",
    "dictCode": "dying",
    "dictValue": "濒危",
    "sortOrder": 3
  },
  {
    "dictType": "tree_status",
    "dictCode": "dead",
    "dictValue": "枯死",
    "sortOrder": 4
  }
]
```

## 二、Apifox测试场景数据

### 场景1：新增字典（正常情况）
```json
{
  "dictType": "maintenance_type",
  "dictCode": "watering",
  "dictValue": "浇水",
  "sortOrder": 1
}
```

### 场景2：新增字典（测试重复）
第一次请求：
```json
{
  "dictType": "test_type",
  "dictCode": "test_001",
  "dictValue": "测试数据1",
  "sortOrder": 1
}
```

第二次请求（应该失败）：
```json
{
  "dictType": "test_type",
  "dictCode": "test_001",
  "dictValue": "测试数据2",
  "sortOrder": 2
}
```

### 场景3：参数校验测试

#### 缺少必填字段
```json
{
  "dictType": "",
  "dictCode": "",
  "dictValue": "",
  "sortOrder": null
}
```
**预期结果**：返回错误，提示字段不能为空

#### 字段为null
```json
{
  "dictType": null,
  "dictCode": null,
  "dictValue": null,
  "sortOrder": null
}
```
**预期结果**：返回错误，提示字段不能为空

### 场景4：修改字典测试
```json
{
  "dictId": 1,
  "dictType": "tree_species",
  "dictCode": "pine",
  "dictValue": "松树（已更新）",
  "sortOrder": 10
}
```

### 场景5：边界值测试

#### 超长字符串
```json
{
  "dictType": "test_type_with_very_long_name_that_exceeds_normal_length",
  "dictCode": "test_code_with_very_long_name_that_exceeds_normal_length",
  "dictValue": "测试数据值超长字符串测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试测试",
  "sortOrder": 1
}
```

#### 负数排序
```json
{
  "dictType": "test_type",
  "dictCode": "test_negative",
  "dictValue": "负数排序测试",
  "sortOrder": -1
}
```

#### 极大排序值
```json
{
  "dictType": "test_type",
  "dictCode": "test_large",
  "dictValue": "极大排序值测试",
  "sortOrder": 999999
}
```

## 三、批量测试数据（CSV格式）

### 文件：dict_bulk_test.csv
```csv
dictType,dictCode,dictValue,sortOrder
tree_species,pine,松树,1
tree_species,oak,橡树,2
tree_species,maple,枫树,3
tree_species,willow,柳树,4
tree_species,birch,桦树,5
pest_type,aphid,蚜虫,1
pest_type,beetle,甲虫,2
pest_type,moth,蛾类,3
pest_type,fungus,真菌病害,4
issue_type,disease,病害,1
issue_type,pest,虫害,2
issue_type,damage,机械损伤,3
issue_type,drought,干旱,4
issue_type,waterlog,水涝,5
tree_status,healthy,健康,1
tree_status,sick,病态,2
tree_status,dying,濒危,3
tree_status,dead,枯死,4
```

## 四、查询测试参数组合

### 分页测试参数
```
1. page=1&size=10
2. page=1&size=20
3. page=2&size=10
4. page=1&size=100
5. page=999&size=10  (测试不存在的页码)
```

### 类型查询参数
```
1. dictType=tree_species
2. dictType=pest_type
3. dictType=issue_type
4. dictType=tree_status
5. dictType=non_existent_type  (测试不存在的类型)
```

### 组合查询参数
```
1. dictType=tree_species&dictCode=pine
2. dictType=tree_species&dictValue=松
3. dictType=pest_type&page=1&size=5
4. dictCode=oak&dictValue=橡
5. dictType=tree_species&dictCode=pine&dictValue=松树&page=1&size=10
```

### 模糊查询测试
```
1. dictCode=pi  (应该匹配pine)
2. dictValue=树  (应该匹配多个结果)
3. dictCode=e  (应该匹配oak, maple, beetle等)
```

## 五、性能测试数据

### 并发测试建议
- 并发用户数：10, 50, 100, 200
- 测试接口：查询字典列表（最常用接口）
- 测试时长：1分钟
- 预期响应时间：< 100ms (95%)

### 压力测试数据量
建议插入1000条测试数据进行压力测试：
```sql
-- 使用SQL批量插入测试数据
INSERT INTO sys_dict (dict_type, dict_code, dict_value, sort_order) VALUES
('test_type', 'test_001', '测试数据001', 1),
('test_type', 'test_002', '测试数据002', 2),
-- ... 继续到1000条
('test_type', 'test_1000', '测试数据1000', 1000);
```

## 六、Apifox中使用这些数据的步骤

### 方法1：手动复制粘贴
1. 打开Apifox相应接口
2. 复制上述JSON数据到Body中
3. 点击发送测试

### 方法2：使用环境变量
在Apifox环境变量中预设：
```
testDictType: tree_species
testDictCode: pine
testDictValue: 松树
testSortOrder: 1
```

然后在Body中使用：
```json
{
  "dictType": "{{testDictType}}",
  "dictCode": "{{testDictCode}}",
  "dictValue": "{{testDictValue}}",
  "sortOrder": {{testSortOrder}}
}
```

### 方法3：导入CSV文件
1. 将上面的CSV数据保存为文件
2. 在Apifox中选择"数据驱动测试"
3. 导入CSV文件
4. 自动运行所有测试用例

## 七、测试数据清理

测试完成后，使用以下接口清理测试数据：

### 清理test_type类型的所有数据
1. 查询test_type的所有字典：
   ```
   GET /system/dicts/type/test_type
   ```

2. 遍历返回结果，删除每一条：
   ```
   DELETE /system/dicts/{id}
   ```

### 或使用SQL直接清理（仅开发环境）
```sql
DELETE FROM sys_dict WHERE dict_type = 'test_type';
DELETE FROM sys_dict WHERE dict_code LIKE 'test_%';
```

## 八、推荐测试顺序

1. **基础功能测试**（5分钟）
   - 新增1条数据
   - 查询该数据
   - 修改该数据
   - 删除该数据

2. **批量数据测试**（10分钟）
   - 使用CSV批量导入20条数据
   - 测试分页查询
   - 测试类型查询
   - 测试组合查询

3. **异常场景测试**（10分钟）
   - 重复数据测试
   - 参数校验测试
   - 边界值测试
   - 不存在的ID测试

4. **性能测试**（10分钟）
   - 10并发用户测试
   - 50并发用户测试
   - 响应时间分析

总计：约35分钟完成全面测试

---

使用这些测试数据，你可以快速完成数据字典接口的全面测试！
