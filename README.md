# Java EE 课程设计：简易网络商城（MallDemo）

## 基本信息

| 项 | 内容 |
|---|---|
| 课程 | JAVA EE 及高级开发课程设计 |
| 题目 | 简易网络商城（电子商务与在线交易方向，课程演示题目） |
| 抽题编号 | 以课程平台登记的抽题记录为准 |
| 作者 / 学号 | 杨志诚 / 24110741030 |
| 班级 | 24 级软件工程 |
| 仓库名 | `javaee-cd-2026-24110741030-yangzhicheng` |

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
- 商品列表浏览、商品详情查看
- 购物车：加入、增减数量、移除、清空
- 结算下单：选择收货地址、支付方式、提交订单、下单成功页
- 我的订单：查看本人历史订单
- 收货地址：新增、编辑、删除、设为默认

## 目录结构

```
javaee-cd-2026-24110741030-yangzhicheng/
├── pom.xml                     # Maven 依赖与打包配置
├── README.md                   # 本说明文件
├── AI_LOG.md                   # AI 协作记录（时间/工具/目的/提示/产出/采纳修改）
├── DEPLOY.md                   # 部署与排错说明
├── db/
│   └── init.sql                # 建库脚本与初始化数据（MySQL 8 / utf8mb4）
├── docs/
│   ├── 需求/需求规格说明书.md
│   ├── 设计/架构设计说明书.md
│   ├── 设计/数据库设计说明书.md
│   ├── 设计/接口清单.md
│   ├── 测试/测试用例集.md
│   ├── 测试/测试报告.md
│   └── 测试/缺陷登记与回归记录.md
├── src/main/java/com/mall/
│   ├── web/                    # Servlet 控制器与 Filter
│   ├── dao/                    # 数据访问层
│   ├── entity/                 # 实体类
│   └── util/                   # DBUtil 数据库工具
├── src/main/resources/
│   └── db.properties           # 数据库连接配置（密码保留占位）
├── src/main/webapp/            # JSP 页面与 WEB-INF/web.xml
└── 实验报告/                    # 8 份 Java EE 实验报告（Word）
```

## 运行步骤

1. **初始化数据库**：在 MySQL 8 中执行 `db/init.sql`，库名 `mall_db`；执行后核对 `t_product` 为 15 条。
2. **修改连接配置**：编辑 `src/main/resources/db.properties`，填本机 MySQL 账号与密码。
3. **构建**：

   ```bash
   mvn clean package
   ```

4. **部署**：将 `target/MallDemo.war` 放入 Tomcat 9 的 `webapps` 目录，启动 Tomcat。
5. **访问**：浏览器打开 `http://localhost:8080/MallDemo/`，测试账号 `admin / 123456`（演示账号，仅用于本机演示）。

详细步骤、故障分支与环境版本见 `DEPLOY.md`。

## 文档索引

| 类别 | 文档 |
|---|---|
| 需求 | `docs/需求/需求规格说明书.md`（用例图、用例描述、功能/非功能清单、验收标准） |
| 设计 | `docs/设计/架构设计说明书.md`（分层/模块/部署图、ADR） |
| 设计 | `docs/设计/数据库设计说明书.md`（表结构、实体对照、SQL 对照） |
| 设计 | `docs/设计/接口清单.md`（Servlet 路径、参数、跳转与用途） |
| 测试 | `docs/测试/测试用例集.md` |
| 测试 | `docs/测试/测试报告.md` |
| 测试 | `docs/测试/缺陷登记与回归记录.md` |
| 答辩 | `docs/答辩/杨志诚-24110741030-课程设计答辩PPT.pptx` |
| 部署 | `DEPLOY.md` |

## AI 工具使用声明

- 本项目使用 AI 编程/文档助手辅助完成结构梳理、代码草稿、文档骨架与排错说明；关键设计取舍、需求边界、测试结论由本人核对确认。
- L2 级协作（需求拆解、架构比选、数据库与接口设计草案、重构方案）已在 `AI_LOG.md` 逐条记录；未整包提交 AI 生成项目，未伪造运行结果与测试数据。
- 仓库内不保存真实数据库密码、令牌等敏感信息。

## 实验报告

`实验报告/` 目录下共 8 份 Word 报告，文件名格式为 `杨志诚+24110741030+实验X.docx`。
