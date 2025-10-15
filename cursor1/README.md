# 部门管理功能接口（Spring Boot + MyBatis + PageHelper，JDK17）

运行环境：JDK 17、Maven 3.8+、MySQL 8+

数据库：jdbc:mysql://localhost:3306/sys，root/123456。确保存在表 `sys_user` 与 `sys_role`（含 `role_id`, `role_name`）。

启动：
```bash
mvn spring-boot:run
```

接口：
- GET `/system/users`（username, realName, roleId, isActive, page, size）
- POST `/system/users`
```json
{"username":"inspector3","password":"123456","realName":"孙巡检","phone":"13500135001","roleId":3}
```
- PUT `/system/users`
```json
{"userId":2,"realName":"李任务管理员","phone":"13900139001","roleId":2,"isActive":1}
```
- DELETE `/system/users/{id}`

返回包装：Result

成功：`{"code":1,"msg":"success","data":{}}`
失败：`{"code":0,"msg":"错误信息"}`

说明：
- 新增密码使用 BCrypt 存入 `password_hash`
- 列表联表 `sys_role` 返回 `roleName`，时间格式 `yyyy-MM-dd'T'HH:mm:ss`

快速上手：
1) 配置数据库：修改 `application.yml` 中 `spring.datasource.*`
2) 启动：`mvn spring-boot:run`
3) 示例请求：
   - 查询：GET `/system/users?page=1&size=10`
   - 新增：POST `/system/users`（见上方示例 body）
   - 修改：PUT `/system/users`
   - 删除：DELETE `/system/users/{id}`
