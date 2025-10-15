# Apifox测试快速开始指南

## 🚀 5分钟快速开始

### 第一步：启动后端服务
```bash
cd cursor1
mvn spring-boot:run
```
等待服务启动完成，访问 http://localhost:8080 确认服务正常。

### 第二步：安装Apifox
1. 访问 [Apifox官网](https://www.apifox.cn/) 下载客户端
2. 安装并启动Apifox
3. 注册/登录账号（可选，本地使用无需注册）

### 第三步：导入接口配置

#### 方式1：使用JSON配置文件（推荐）
1. 在Apifox中点击"新建项目" → "导入数据"
2. 选择"导入文件" → 选择 `docs/apifox-collection.json`
3. 导入完成后，所有接口自动创建

#### 方式2：手动创建（如果导入失败）
1. 新建项目：`数据字典管理系统`
2. 创建环境变量：
   - 环境名：`开发环境`
   - 变量：`baseUrl` = `http://localhost:8080`
3. 按照 `docs/apifox-testing-guide.md` 手动添加7个接口

### 第四步：执行第一个测试
1. 在Apifox中选择"获取所有字典类型"接口
2. 点击"发送"按钮
3. 查看响应结果，应该返回：
```json
{
  "code": 1,
  "msg": "success",
  "data": []
}
```

### 第五步：执行完整CRUD测试

#### 1. 新增字典
- 接口：POST `/system/dicts`
- Body：
```json
{
  "dictType": "tree_species",
  "dictCode": "pine",
  "dictValue": "松树",
  "sortOrder": 1
}
```
- 预期响应：返回新增的ID（如：1）

#### 2. 查询字典
- 接口：GET `/system/dicts/1`
- 预期响应：返回刚才新增的数据

#### 3. 修改字典
- 接口：PUT `/system/dicts`
- Body：
```json
{
  "dictId": 1,
  "dictType": "tree_species",
  "dictCode": "pine",
  "dictValue": "松树（已更新）",
  "sortOrder": 2
}
```
- 预期响应：返回 `true`

#### 4. 查询列表
- 接口：GET `/system/dicts?page=1&size=10`
- 预期响应：返回包含刚才数据的列表

#### 5. 删除字典
- 接口：DELETE `/system/dicts/1`
- 预期响应：返回 `true`

### 第六步：批量测试（可选）
1. 在Apifox中创建"测试套件"
2. 添加上述5个测试步骤
3. 点击"运行"，自动执行全部测试
4. 查看测试报告

## 📚 进阶学习

完成快速开始后，你可以：

1. **学习完整指南**
   - 阅读 `docs/apifox-testing-guide.md` 了解所有功能

2. **使用测试数据**
   - 查看 `docs/test-data-samples.md` 获取更多测试数据

3. **自动化测试**
   - 创建测试套件
   - 配置持续集成
   - 设置定时任务

4. **团队协作**
   - 邀请团队成员
   - 共享接口文档
   - 同步测试用例

## 🔧 常见问题

### 1. 连接失败？
- 确认后端服务是否启动：`curl http://localhost:8080/system/dicts/types`
- 检查端口是否被占用：`lsof -i :8080`
- 检查防火墙设置

### 2. 数据库错误？
- 确认MySQL是否运行：`systemctl status mysql`
- 检查数据库是否创建：`smart_tree_management`
- 验证数据库连接配置：`cursor1/src/main/resources/application.yml`

### 3. 接口返回错误？
- 查看后端日志，定位具体错误
- 检查请求参数是否正确
- 验证数据格式是否符合要求

### 4. Apifox导入失败？
- 尝试手动创建接口
- 检查JSON文件格式
- 使用Postman格式导入（如果有）

## 📞 获取帮助

- 查看完整文档：`docs/apifox-testing-guide.md`
- 查看API文档：`docs/dict-api-usage.md`
- Apifox官方文档：https://www.apifox.cn/help/

## ✅ 测试检查清单

完成测试前，确认以下事项：

- [ ] 后端服务已启动
- [ ] MySQL数据库已创建
- [ ] Apifox已安装
- [ ] 接口已导入或手动创建
- [ ] 环境变量已配置
- [ ] 能成功调用第一个接口

开始测试：

- [ ] 新增字典测试通过
- [ ] 查询字典测试通过
- [ ] 修改字典测试通过
- [ ] 删除字典测试通过
- [ ] 列表查询测试通过
- [ ] 类型查询测试通过
- [ ] 获取类型测试通过

恭喜！你已经完成了数据字典接口的基础测试！🎉

---

**下一步建议**：
1. 尝试使用测试套件进行自动化测试
2. 添加更多测试数据进行压力测试
3. 配置Mock服务用于前端开发
4. 生成并分享API文档给团队成员
