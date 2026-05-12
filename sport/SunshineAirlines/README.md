# 健身房会员管理系统

## 1. 开发环境
- JDK 8+
- Tomcat 8.5 / 9
- MySQL 8.x
- Eclipse：后端 Servlet 项目开发与部署
- VS Code：前端页面与 JavaScript 编写
- Navicat：数据库建库、导入 SQL 与可视化查看数据

## 2. 数据库导入
1. 在 Navicat 中新建 MySQL 连接。
2. 运行 `db/gym_management.sql`。
3. 根据本地数据库账号，修改 `src/edu/wtbu/helper/DBUtil.java` 中的连接用户名和密码。

## 3. Eclipse 部署后端
1. `File -> Import -> Existing Projects into Workspace` 导入项目。
2. 确保项目类型为 Dynamic Web Project。
3. 确认 `mysql-connector-java` 与 `fastjson` 已位于 `WEB-INF/lib`。
4. 将项目发布到 Tomcat 并启动。

## 4. 前端页面入口
- `Login.html`：身份选择页
- `AdminLogin.html`：管理员登录
- `MemberLogin.html`：会员登录
- `AdminHome.html`：管理员功能菜单
- `MemberHome.html`：会员功能菜单
- `AddUser.html`：会员信息录入
- `UserManagement.html`：会员浏览与删除不活跃会员
- `FlightScheduleManagement.html`：课程查询
- `TicketStatistics.html`：课程预约、预约记录查询与取消

## 5. 已实现功能
- 管理员登录与会员登录双入口
- 管理员示例账号：`admin` / `admin123`
- 会员示例登录：`M001` / `13911111111`
- 会员、教练、课程、预约信息存储于 MySQL 数据库
- 会员录入功能，支持基本信息、健身目标和身体状况录入
- 会员浏览和删除过期/注销会员
- 按课程名称或预约状态查询课程
- 课程预约、取消与预约记录展示
- 外键约束保证关联数据完整性
- 重复预约校验、课程容量校验、会员状态校验

## 6. 数据一致性
- `fitness_course.coach_id` 外键关联 `coach.coach_id`
- `booking.member_id` 外键关联 `member.member_id`
- `booking.course_id` 外键关联 `fitness_course.course_id`

## 7. 可扩展建议
- 增加管理员/会员登录鉴权与角色控制
- 增加分页查询和组合条件检索
- 增加密码加密、日志审计和数据脱敏
