# 使用Apifox进行数据字典接口测试指南

## 一、Apifox项目初始化

### 1.1 创建项目
1. 打开Apifox客户端
2. 点击"新建项目"
3. 项目名称：`数据字典管理系统`
4. 选择协议：`HTTP`

### 1.2 配置环境变量
在Apifox中创建以下环境：

#### 开发环境 (dev)
```
baseUrl: http://localhost:8080
```

#### 测试环境 (test)
```
baseUrl: http://your-test-server:8080
```

#### 生产环境 (prod)
```
baseUrl: http://your-prod-server:8080
```

### 1.3 设置全局前置脚本（可选）
在项目设置中添加全局前置脚本，用于统一处理请求头等：
```javascript
// 设置Content-Type
pm.request.headers.add({
    key: 'Content-Type',
    value: 'application/json'
});
```

### 1.4 设置全局后置脚本（可选）
用于统一验证响应格式：
```javascript
// 验证响应状态码
pm.test("状态码为200", function () {
    pm.response.to.have.status(200);
});

// 验证响应格式
pm.test("响应包含code字段", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData).to.have.property('code');
    pm.expect(jsonData).to.have.property('msg');
    pm.expect(jsonData).to.have.property('data');
});

// 验证业务成功
pm.test("业务执行成功", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData.code).to.eql(1);
});
```

## 二、接口导入与配置

### 2.1 创建接口分组
创建分组：`数据字典管理`

### 2.2 添加接口

#### 接口1：查询字典列表（分页）
- **接口名称**: 查询字典列表
- **请求方式**: GET
- **接口路径**: `{{baseUrl}}/system/dicts`
- **Query参数**:
  - `dictType` (string, 可选): 字典类型
  - `dictCode` (string, 可选): 字典编码
  - `dictValue` (string, 可选): 字典值
  - `page` (integer, 可选): 页码，默认1
  - `size` (integer, 可选): 每页大小，默认10

**返回示例**:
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
    "size": 10,
    "pages": 1
  }
}
```

#### 接口2：根据ID查询字典详情
- **接口名称**: 查询字典详情
- **请求方式**: GET
- **接口路径**: `{{baseUrl}}/system/dicts/{id}`
- **Path参数**:
  - `id` (integer, 必填): 字典ID

**返回示例**:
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

#### 接口3：新增字典
- **接口名称**: 新增字典
- **请求方式**: POST
- **接口路径**: `{{baseUrl}}/system/dicts`
- **Content-Type**: application/json
- **Body (JSON)**:
```json
{
  "dictType": "tree_species",
  "dictCode": "oak",
  "dictValue": "橡树",
  "sortOrder": 2
}
```

**返回示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": 2
}
```

**后置脚本（保存新增的ID）**:
```javascript
// 保存新增的字典ID到环境变量
var jsonData = pm.response.json();
if (jsonData.code === 1 && jsonData.data) {
    pm.environment.set("newDictId", jsonData.data);
    console.log("保存新增字典ID: " + jsonData.data);
}
```

#### 接口4：修改字典
- **接口名称**: 修改字典
- **请求方式**: PUT
- **接口路径**: `{{baseUrl}}/system/dicts`
- **Content-Type**: application/json
- **Body (JSON)**:
```json
{
  "dictId": 1,
  "dictType": "tree_species",
  "dictCode": "pine",
  "dictValue": "松树(更新)",
  "sortOrder": 1
}
```

**返回示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": true
}
```

#### 接口5：删除字典
- **接口名称**: 删除字典
- **请求方式**: DELETE
- **接口路径**: `{{baseUrl}}/system/dicts/{id}`
- **Path参数**:
  - `id` (integer, 必填): 字典ID

**返回示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": true
}
```

#### 接口6：根据类型查询字典列表
- **接口名称**: 根据类型查询字典
- **请求方式**: GET
- **接口路径**: `{{baseUrl}}/system/dicts/type/{dictType}`
- **Path参数**:
  - `dictType` (string, 必填): 字典类型

**返回示例**:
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
    }
  ]
}
```

#### 接口7：获取所有字典类型
- **接口名称**: 获取所有字典类型
- **请求方式**: GET
- **接口路径**: `{{baseUrl}}/system/dicts/types`

**返回示例**:
```json
{
  "code": 1,
  "msg": "success",
  "data": [
    "tree_species",
    "pest_type",
    "issue_type"
  ]
}
```

## 三、测试用例设计

### 3.1 创建测试用例集
在Apifox中创建测试用例集：`数据字典完整测试流程`

### 3.2 测试场景1：完整CRUD流程

#### 用例1.1：新增字典
1. 选择"新增字典"接口
2. 填写Body参数：
```json
{
  "dictType": "test_type",
  "dictCode": "test_001",
  "dictValue": "测试字典1",
  "sortOrder": 1
}
```
3. 添加断言：
   - 响应状态码为200
   - `code`字段等于1
   - `data`字段不为空（返回新增的ID）

#### 用例1.2：查询新增的字典
1. 选择"查询字典详情"接口
2. Path参数使用环境变量：`{{newDictId}}`
3. 添加断言：
   - `dictType`等于"test_type"
   - `dictCode`等于"test_001"
   - `dictValue`等于"测试字典1"

#### 用例1.3：修改字典
1. 选择"修改字典"接口
2. 填写Body参数：
```json
{
  "dictId": {{newDictId}},
  "dictType": "test_type",
  "dictCode": "test_001",
  "dictValue": "测试字典1（已修改）",
  "sortOrder": 2
}
```
3. 添加断言：
   - `code`等于1
   - `data`等于true

#### 用例1.4：查询修改后的字典
1. 选择"查询字典详情"接口
2. 验证`dictValue`已更新为"测试字典1（已修改）"
3. 验证`sortOrder`已更新为2

#### 用例1.5：删除字典
1. 选择"删除字典"接口
2. Path参数：`{{newDictId}}`
3. 添加断言：`data`等于true

#### 用例1.6：验证删除成功
1. 选择"查询字典详情"接口
2. 预期返回错误或空结果

### 3.3 测试场景2：分页查询测试

#### 用例2.1：查询第一页
- page=1, size=10
- 验证返回的数据条数 ≤ 10
- 验证分页信息正确

#### 用例2.2：查询第二页
- page=2, size=10
- 验证分页信息正确

#### 用例2.3：大分页数测试
- page=1, size=100
- 验证系统能正常处理大数量请求

### 3.4 测试场景3：条件查询测试

#### 用例3.1：按类型查询
- dictType="tree_species"
- 验证返回结果的dictType都是"tree_species"

#### 用例3.2：按编码模糊查询
- dictCode="pine"
- 验证返回结果包含"pine"相关的记录

#### 用例3.3：组合查询
- dictType="tree_species" + dictCode="pine"
- 验证返回结果同时满足两个条件

### 3.5 测试场景4：异常场景测试

#### 用例4.1：新增重复字典
1. 新增一个字典
2. 再次新增相同的dictType和dictCode
3. 预期返回错误（唯一索引冲突）

#### 用例4.2：查询不存在的ID
- 使用不存在的ID（如999999）查询
- 验证返回适当的错误信息

#### 用例4.3：删除不存在的字典
- 删除已不存在的ID
- 验证返回适当的错误信息

#### 用例4.4：参数验证测试
测试缺少必填参数的情况：
```json
{
  "dictType": "",
  "dictCode": "",
  "dictValue": "",
  "sortOrder": null
}
```
预期返回参数校验错误

## 四、自动化测试脚本

### 4.1 快速运行测试
在Apifox中，可以使用"测试套件"功能：
1. 创建测试套件
2. 添加所有测试用例
3. 设置运行顺序
4. 点击"运行"执行所有测试

### 4.2 数据驱动测试
对于需要多组数据测试的场景，可以使用Apifox的数据驱动功能：

**示例：批量测试不同类型的字典**
创建CSV文件：
```csv
dictType,dictCode,dictValue,sortOrder
tree_species,pine,松树,1
tree_species,oak,橡树,2
pest_type,aphid,蚜虫,1
pest_type,beetle,甲虫,2
```

在Apifox中：
1. 选择"新增字典"接口
2. 开启"数据驱动测试"
3. 导入CSV文件
4. 运行测试，Apifox会自动遍历所有数据行

### 4.3 定时任务（持续集成）
1. 在Apifox中创建"自动化测试"
2. 配置定时运行（如每天早上9点）
3. 配置失败通知（邮件、钉钉、企业微信等）

## 五、测试报告

### 5.1 查看测试结果
Apifox会自动生成测试报告，包括：
- 总请求数
- 成功/失败数
- 响应时间统计
- 详细的错误日志

### 5.2 导出测试报告
1. 点击"导出报告"
2. 选择格式（HTML/PDF）
3. 分享给团队成员

## 六、最佳实践

### 6.1 使用环境变量
- 使用`{{baseUrl}}`代替硬编码的URL
- 使用变量存储测试数据ID，便于测试用例之间传递数据

### 6.2 编写可复用的脚本
在接口的"前置脚本"或"后置脚本"中，编写可复用的逻辑：
```javascript
// 生成随机字典编码
pm.environment.set("randomCode", "test_" + Date.now());

// 保存响应数据供后续使用
var jsonData = pm.response.json();
if (jsonData.code === 1 && jsonData.data) {
    pm.environment.set("latestDictId", jsonData.data);
}
```

### 6.3 分组管理接口
按模块分组：
- 数据字典管理
  - 查询相关
  - 新增修改删除
  - 高级查询

### 6.4 添加详细的接口说明
为每个接口添加：
- 功能描述
- 参数说明
- 响应示例
- 注意事项

### 6.5 版本管理
使用Apifox的版本管理功能：
- 为不同版本的API创建分支
- 记录API变更历史

## 七、常见问题处理

### 7.1 连接失败
- 检查后端服务是否启动（默认端口8080）
- 检查防火墙设置
- 验证baseUrl是否正确

### 7.2 数据库连接问题
确保MySQL服务已启动，配置正确：
- 数据库：smart_tree_management
- 端口：3306
- 用户名/密码：root/123456

### 7.3 测试数据清理
建议在测试完成后清理测试数据：
1. 创建专门的清理脚本
2. 或使用测试数据库

## 八、进阶技巧

### 8.1 Mock服务
在后端开发前，可以使用Apifox的Mock功能：
1. 定义接口返回数据结构
2. 启用Mock服务
3. 前端可以直接对接Mock服务开发

### 8.2 性能测试
使用Apifox的性能测试功能：
1. 设置并发数（如100）
2. 设置持续时间（如1分钟）
3. 运行性能测试
4. 查看响应时间、吞吐量等指标

### 8.3 团队协作
1. 将Apifox项目同步到云端
2. 邀请团队成员加入
3. 共享接口文档和测试用例
4. 实时协作，变更自动同步

## 九、快速开始检查清单

在开始测试前，请确认：

- [ ] 后端服务已启动（http://localhost:8080）
- [ ] MySQL数据库已创建并初始化
- [ ] Apifox已安装并创建项目
- [ ] 环境变量已配置（baseUrl）
- [ ] 所有7个接口已添加到Apifox
- [ ] 全局脚本已配置（可选）
- [ ] 测试用例已创建

## 十、测试执行步骤

### 快速测试流程：
1. **启动后端服务**
   ```bash
   cd cursor1
   mvn spring-boot:run
   ```

2. **打开Apifox**
   - 切换到开发环境(dev)

3. **执行基础测试**
   - 测试"获取所有字典类型"接口（验证服务可用）
   - 测试"查询字典列表"接口（验证基础查询）

4. **执行CRUD测试**
   - 按顺序执行：新增 → 查询 → 修改 → 查询 → 删除

5. **执行高级查询测试**
   - 分页查询测试
   - 条件查询测试
   - 按类型查询测试

6. **查看测试报告**
   - 检查所有测试是否通过
   - 分析失败原因（如有）

---

完成以上配置后，你就可以使用Apifox高效地测试数据字典的所有接口了！
