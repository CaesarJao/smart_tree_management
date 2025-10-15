# Apifox接口测试文档索引

欢迎使用Apifox对数据字典管理系统进行接口测试！

## 📖 文档导航

### 1️⃣ 快速开始（推荐从这里开始）
**文件：** [apifox-quick-start.md](./apifox-quick-start.md)

**适合人群：** 新手、快速上手

**内容简介：**
- 5分钟快速开始指南
- 环境配置步骤
- 第一个接口测试
- 完整CRUD测试示例
- 常见问题解决

**预计时间：** 10-15分钟

---

### 2️⃣ 完整测试指南
**文件：** [apifox-testing-guide.md](./apifox-testing-guide.md)

**适合人群：** 需要深入学习的测试人员

**内容简介：**
- Apifox项目完整配置
- 7个API接口详细说明
- 测试用例设计方法
- 自动化测试脚本
- 数据驱动测试
- 性能测试方法
- 团队协作指南
- 最佳实践建议

**预计时间：** 30-60分钟

---

### 3️⃣ 接口配置文件
**文件：** [apifox-collection.json](./apifox-collection.json)

**用途：** 直接导入Apifox使用

**使用方法：**
1. 打开Apifox
2. 点击"导入" → "导入文件"
3. 选择此JSON文件
4. 自动创建所有接口配置

**内容：**
- 7个API接口定义
- 环境变量配置
- 请求/响应示例
- 测试脚本

---

### 4️⃣ 测试数据示例
**文件：** [test-data-samples.md](./test-data-samples.md)

**适合人群：** 需要丰富测试数据的测试人员

**内容简介：**
- 4种字典类型的测试数据
- 各种测试场景的数据
- CSV批量测试数据
- 查询参数组合示例
- 性能测试建议
- 测试数据清理方法

**预计时间：** 20分钟

---

### 5️⃣ API接口文档
**文件：** [dict-api-usage.md](./dict-api-usage.md)

**适合人群：** 需要了解API详细规范的开发/测试人员

**内容简介：**
- 数据库表结构
- 7个API接口详细说明
- 请求/响应格式
- 错误处理说明
- 部署说明

---

## 🎯 根据你的需求选择

### 场景1：我是新手，第一次使用Apifox
**推荐阅读顺序：**
1. ⭐ [apifox-quick-start.md](./apifox-quick-start.md) - 快速上手
2. [dict-api-usage.md](./dict-api-usage.md) - 了解API
3. [test-data-samples.md](./test-data-samples.md) - 获取测试数据

### 场景2：我需要进行完整的测试
**推荐阅读顺序：**
1. [apifox-quick-start.md](./apifox-quick-start.md) - 快速配置
2. ⭐ [apifox-testing-guide.md](./apifox-testing-guide.md) - 完整指南
3. [test-data-samples.md](./test-data-samples.md) - 测试数据

### 场景3：我要快速导入接口开始测试
**推荐步骤：**
1. 导入 [apifox-collection.json](./apifox-collection.json)
2. 配置环境变量（baseUrl）
3. 参考 [apifox-quick-start.md](./apifox-quick-start.md) 开始测试

### 场景4：我需要自动化测试和性能测试
**推荐阅读顺序：**
1. [apifox-testing-guide.md](./apifox-testing-guide.md) - 第四、八章
2. [test-data-samples.md](./test-data-samples.md) - 第五、六章

### 场景5：我需要团队协作
**推荐阅读：**
1. [apifox-testing-guide.md](./apifox-testing-guide.md) - 第六、八章
2. 分享 [apifox-collection.json](./apifox-collection.json) 给团队

---

## 🔍 快速查找

### 接口列表
| 序号 | 接口名称 | 方法 | 路径 | 说明 |
|------|---------|------|------|------|
| 1 | 查询字典列表 | GET | `/system/dicts` | 分页查询 |
| 2 | 查询字典详情 | GET | `/system/dicts/{id}` | 根据ID查询 |
| 3 | 新增字典 | POST | `/system/dicts` | 创建新字典 |
| 4 | 修改字典 | PUT | `/system/dicts` | 更新字典 |
| 5 | 删除字典 | DELETE | `/system/dicts/{id}` | 删除字典 |
| 6 | 按类型查询 | GET | `/system/dicts/type/{dictType}` | 查询指定类型 |
| 7 | 获取所有类型 | GET | `/system/dicts/types` | 类型列表 |

### 环境配置
- **开发环境：** http://localhost:8080
- **端口：** 8080
- **数据库：** smart_tree_management
- **启动命令：** `mvn spring-boot:run`

### 快捷命令
```bash
# 启动服务
cd cursor1 && mvn spring-boot:run

# 测试服务是否启动
curl http://localhost:8080/system/dicts/types

# 查看服务日志
tail -f cursor1/logs/application.log
```

---

## 📞 需要帮助？

### 常见问题
1. **如何启动后端服务？**
   - 参考 [apifox-quick-start.md](./apifox-quick-start.md) 第一步

2. **接口配置导入失败？**
   - 参考 [apifox-testing-guide.md](./apifox-testing-guide.md) 第二章

3. **需要测试数据？**
   - 查看 [test-data-samples.md](./test-data-samples.md)

4. **如何编写测试脚本？**
   - 参考 [apifox-testing-guide.md](./apifox-testing-guide.md) 第四章

### 其他资源
- Apifox官方文档：https://www.apifox.cn/help/
- Apifox教程视频：https://www.apifox.cn/help/video-tutorials/
- 本项目主文档：[../README.md](../README.md)

---

## 📝 文档更新日志

| 日期 | 版本 | 更新内容 |
|------|------|---------|
| 2025-10-15 | v1.0 | 创建完整的Apifox测试文档套件 |

---

## 💡 温馨提示

1. **推荐从快速开始文档入手**，可以在10分钟内完成第一次测试
2. **导入JSON配置文件**可以节省大量手动配置时间
3. **使用测试套件功能**可以实现自动化测试
4. **配置环境变量**可以轻松切换不同环境
5. **查看测试报告**可以追踪测试历史和结果

---

祝测试顺利！🎉

如有疑问，请查阅相关文档或联系开发团队。
