# Java EE 课程设计：简易网络商城（MallDemo）

- 课程：JAVA EE 课程设计
- 作者：杨志诚
- 学号：24110741030
- 班级：24 级软件工程
- 仓库命名：`javaee-cd-2026-24110741030-yangzhicheng`

## 项目简介

本项目是一个基于 Java Web 的简易网络商城，采用 Servlet + JSP + JSTL 实现 MVC 分层，Maven 构建为 WAR 包，部署到 Tomcat 9 运行；商品数据通过 JDBC 存入 MySQL 8，用户、订单与收货地址在本演示版本中以内存集合方式暂存。

## 技术栈

| 层 | 技术 |
|---|---|
| 语言 | Java 8 |
| Web 层 | Servlet 4.0、JSP、JSTL 1.2 |
| 构建 | Maven 3.8+（WAR 打包） |
| 运行容器 | Apache Tomcat 9（javax.* 命名空间，勿用 Tomcat 10+） |
| 数据库 | MySQL 8.0，JDBC（mysql-connector-j 8.0.33） |
| 配置外置 | `src/main/resources/db.properties` |

## 功能模块

- 用户注册、登录、退出、个人中心与修改密码
- 商品列表浏览、商品详情查看（按分类）
- 购物车：加入、增减数量、查看
- 结算下单：选择收货地址、提交订单、下单成功页
- 我的订单：查看本人历史订单
- 收货地址：新增、编辑、删除、设为默认

## 目录结构

```
javaee-cd-2026-24110741030-yangzhicheng/
├── pom.xml                     # Maven 依赖与打包配置
├── README.md                   # 本说明文件
├── AI_LOG.md                   # AI 协助开发日志
├── DEPLOY.md                   # 部署与排错说明
├── docs/
│   ├── 需求文档.md
│   └── 架构与数据库文档.md
├── sql/
│   └── init.sql                # 数据库初始化脚本（MySQL 8 / utf8mb4）
├── src/main/java/com/mall/
│   ├── entity/                 # 实体类
│   ├── dao/                    # 数据访问层（DAO）
│   ├── util/                   # DBUtil 数据库工具
│   └── web/                    # Servlet 控制器与 Filter
├── src/main/resources/
│   └── db.properties           # 数据库连接配置（上线前改为占位）
├── src/main/webapp/            # JSP 页面与 WEB-INF/web.xml
└── 实验报告/                    # 8 份 Java EE 实验报告（Word）
```

## 快速运行

1. 初始化数据库：在 MySQL 8 中执行 `sql/init.sql`，库名 `mall_db`。
2. 修改 `src/main/resources/db.properties` 为本机 MySQL 的账号、密码。
3. 构建：

   ```bash
   mvn clean package
   ```

4. 将 `target/MallDemo.war` 放入 Tomcat 9 的 `webapps` 目录，启动 Tomcat。
5. 浏览器访问 `http://localhost:8080/MallDemo/`，测试账号 `admin / 123456`（演示账号，仅用于本机演示）。

详细步骤与故障分支见 `DEPLOY.md`。

## 文档索引

| 文档 | 位置 |
|---|---|
| 需求文档 | `docs/需求文档.md` |
| 架构与数据库文档 | `docs/架构与数据库文档.md` |
| 部署说明 | `DEPLOY.md` |
| 数据库脚本 | `sql/init.sql` |
| AI 协助日志 | `AI_LOG.md` |

## 实验报告

`实验报告/` 目录下共 8 份 Word 报告，文件名格式为 `杨志诚+24110741030+实验X.docx`。
