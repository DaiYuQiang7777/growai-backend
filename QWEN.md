# QWEN.md - growai-backend 项目开发文档

## 项目概述
growai-backend 是一个用于个人学习成长的 AI 应用后端系统，旨在提供学习记录、目标管理、数据分析和 AI 辅助等功能。项目基于 Spring Boot 3.3.x + Java 17 开发，使用 MySQL 作为数据库，通过 JWT 实现用户认证，集成了通义千问 AI 模型。

## 技术栈
- **后端语言**: Java 17
- **Web 框架**: Spring Boot 3.3.x
- **ORM 框架**: MyBatis-Plus 3.5.6
- **数据库**: MySQL 8.0+
- **数据库迁移**: Flyway 10.x
- **构建工具**: Maven 3.8+
- **安全认证**: JWT Token
- **AI 集成**: Spring AI Alibaba / 通义千问 SDK

## 项目结构
```
growai-backend/
├── src/main/java/com/growai
│   ├── common/          # 通用类 (Result 统一响应)
│   ├── config/          # 配置类 (JWT, Security, MyBatis Plus, AI等)
│   ├── controller/      # REST API 控制器
│   ├── service/         # 业务逻辑层接口与实现
│   │   └── impl/        # 业务逻辑实现类
│   ├── mapper/          # MyBatis-Plus Mapper 接口
│   ├── entity/          # 数据库实体类 (POJO)
│   ├── dto/             # 数据传输对象 (Request/Response)
│   ├── vo/              # 视图对象 (View Object)
│   ├── exception/       # 全局异常处理器
│   ├── util/            # 工具类 (JWT, Date, Security等)
│   └── GrowAiApplication.java # Spring Boot 启动类
├── src/main/resources
│   ├── application.yml  # 主配置文件
│   ├── db/migration/    # Flyway 数据库迁移脚本
│   └── mapper/          # MyBatis XML 映射文件 (可选)
└── pom.xml              # Maven 依赖配置
```

## 核心功能模块

### 1. 用户认证模块
- 用户注册与登录
- JWT 令牌管理
- 用户信息管理

### 2. 学习目标管理模块
- 学习目标的增删改查
- 目标状态管理 (ACTIVE, COMPLETED, ABANDONED)

### 3. 学习日志管理模块
- 学习内容记录
- 学习时长统计
- 日志查询与筛选

### 4. AI 助手模块
- 基于通义千问的智能问答
- 学习建议生成

### 5. 数据统计模块
- 学习数据统计
- 成长进度跟踪

## 开发状态
项目基础架构已搭建完成，包含：
- 完整的 MVC 架构
- JWT 认证体系
- 数据库访问层 (MyBatis-Plus)
- 数据库迁移 (Flyway)
- 统一异常处理
- 统一响应格式
- AI 集成配置框架
- RESTful API 接口设计

## API 接口设计

### 通用规范
- 协议: HTTPS (生产) / HTTP (开发)
- Content-Type: application/json
- 统一响应格式: {code, message, data}
- 错误码: 200(成功), 400(参数错误), 401(未授权), 403(禁止访问), 404(资源不存在), 500(服务器错误)

### 主要接口
1. **用户认证** (/api/v1/auth)
   - POST /register - 用户注册
   - POST /login - 用户登录
   - POST /logout - 用户登出

2. **学习目标** (/api/v1/goals)
   - GET / - 获取当前用户的所有目标
   - POST / - 创建新目标
   - GET /{id} - 获取单个目标详情
   - PUT /{id} - 更新目标
   - DELETE /{id} - 删除目标

3. **学习日志** (/api/v1/logs)
   - GET / - 获取当前用户的学习日志列表
   - POST / - 创建一条学习日志
   - GET /{id} - 获取单条日志详情
   - PUT /{id} - 更新日志
   - DELETE /{id} - 删除日志

4. **成长看板** (/api/v1/dashboard)
   - GET /stats - 获取用户学习统计数据
   - GET /progress - 获取目标完成进度

5. **AI 助手** (/api/v1/ai)
   - POST /ask - 向 AI 提问并获取回答

## 配置文件
application.yml 包含数据库连接、Flyway 配置、JWT 设置、AI 配置等。数据库使用 MySQL，字符集为 utf8mb4，时区设置为 Asia/Shanghai。

## 开发环境搭建
1. 安装 Java 17 (OpenJDK)
2. 安装 Maven 3.8+
3. 安装 MySQL 8.0+，创建数据库 growai_db
4. 克隆项目代码
5. 配置 application.yml 文件
6. 运行命令: `mvn spring-boot:run`

## 项目迭代计划
- v1.0: 用户系统、目标管理、日志记录、基础看板、AI 问答 (完成)
- v1.1: 学习提醒、成就系统 (规划中)
- v1.2: 数据导出、更丰富的图表 (规划中)
- v2.0: 引入向量数据库实现知识库问答 (规划中)