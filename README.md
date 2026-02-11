# 云餐引擎（CloudMeal Engine）

> 一个基于 Spring Boot 的餐饮点单与配送后端项目，支持管理端与用户端双端业务，包含购物车、下单支付、订单流转、WebSocket 消息通知、运营报表与 AI 点餐助手能力。

## 项目亮点

- 多模块 Maven 架构：`sky-common`、`sky-pojo`、`sky-server`
- 完整外卖业务链路：分类/菜品/套餐、地址簿、购物车、下单、支付、催单、历史订单
- 管理端能力：员工管理、菜品管理、套餐管理、订单管理、营业状态、工作台与报表
- WebSocket 实时消息：支持订单提醒等实时推送
- AOP 自动填充公共字段：统一处理创建时间、更新时间、创建人、更新人
- AI 助手增强：支持 AI 催单反馈、AI 菜品推荐（基于 LangChain4j + OpenAI 兼容模型）

## 技术栈

- Java 8
- Spring Boot 2.7.3
- Spring MVC / Spring Cache / Spring Scheduling / Spring WebSocket
- MyBatis + PageHelper
- MySQL + Redis
- Druid 连接池
- JWT 鉴权
- Knife4j（Swagger2）
- LangChain4j（0.29.1）
- Maven 多模块工程

## 项目结构

```text
sky-take-out
├── pom.xml                     # 父工程
├── sky-common                  # 公共模块：常量、工具类、上下文、异常、统一返回等
├── sky-pojo                    # 实体/DTO/VO 模块
└── sky-server                  # 应用服务模块（Controller/Service/Mapper/Config）
    ├── src/main/java/com/sky
    │   ├── controller          # admin/user/nofity
    │   ├── service             # 业务服务
    │   ├── mapper              # 数据访问层
    │   ├── config              # WebMvc/Redis/WebSocket/Oss 等配置
    │   ├── aspect              # AOP（自动填充）
    │   └── websocket           # WebSocket 服务
    └── src/main/resources
        ├── application.yml
        ├── application-dev.yml
        └── mapper/*.xml
```

## 核心业务能力

### 用户端（`/user/**`）

- 用户登录
- 店铺营业状态查询
- 分类与菜品/套餐浏览
- 地址簿管理
- 购物车：添加、查看、减少、清空
- 订单：提交、支付、历史查询、详情、取消、再来一单、催单
- AI 助手：
  - `POST /user/ai/reminder`：AI 催单反馈
  - `POST /user/ai/recommend`：AI 菜品推荐

### 管理端（`/admin/**`）

- 员工登录与管理
- 菜品/套餐/分类管理
- 订单处理与状态流转
- 营业状态设置
- 工作台统计、报表导出
- 文件上传（OSS）

### 实时通知

- WebSocket 端点：`/ws/{sid}`
- 用于订单相关实时消息推送（例如催单提醒等）

## 快速启动

### 1. 环境准备

- JDK 8
- Maven 3.6+
- MySQL 5.7+/8.x
- Redis 6.x+

### 2. 克隆项目

```bash
git clone https://github.com/kbob3687-hub/sky-take-out.git
cd sky-take-out
```

### 3. 初始化数据库

当前仓库未包含 SQL 初始化脚本，请使用你本地课程/资料中的数据库脚本导入以下业务库（默认名）：

- `sky_take_out`

### 4. 修改配置

重点检查并配置：

- `sky-server/src/main/resources/application-dev.yml`
- `sky-server/src/main/resources/application.yml`

至少要配置：

- MySQL：`sky.datasource.*`
- Redis：`sky.redis.*`
- JWT：`sky.jwt.*`
- OSS：`sky.alioss.*`
- 微信支付：`sky.wechat.*`（如果需要支付功能）
- AI 模型：`langchain4j.open-ai.chat-model.*`

> 建议把密钥改为环境变量读取，避免明文提交到 GitHub。

### 5. 启动服务

在项目根目录执行：

```bash
mvn clean install -DskipTests
mvn -pl sky-server spring-boot:run
```

或在 IDE 中直接运行：

- `com.sky.SkyApplication`

### 6. 访问地址

- 服务地址：`http://localhost:8080`
- 接口文档（Knife4j）：`http://localhost:8080/doc.html`

## AI 功能说明

项目已集成 LangChain4j，可对接 OpenAI 兼容接口（例如 DeepSeek OpenAI 兼容网关）。

- AI 催单：先复用真实催单业务（触发原有提醒流程），再生成更友好的用户反馈文案
- AI 推荐：读取在售菜品与套餐信息，结合用户偏好生成推荐结果

配置示例关键项：

- `langchain4j.open-ai.chat-model.api-key`
- `langchain4j.open-ai.chat-model.base-url`
- `langchain4j.open-ai.chat-model.model-name`

## 接口与鉴权说明

- 项目使用 JWT 拦截器区分管理端与用户端接口
- `application.yml` 中可配置 token 名称和过期时间
- 文档中可按分组查看：
  - 管理端接口
  - 用户端接口

## 开发建议

- 提交代码前先确认 `application*.yml` 中不包含真实密钥
- 按功能分批提交（如：AOP、购物车、AI 能力）
- 对新接口补充 DTO/VO 与 Swagger 注释，保持接口文档可读性

## 致谢

本项目为个人学习与功能扩展实践版本，在经典外卖业务流程基础上增加了 AI 能力与部分工程化优化。

---

如果这个项目对你有帮助，欢迎 Star 与交流。
