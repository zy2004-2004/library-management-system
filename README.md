# 图书管理系统（Java 期末项目）

## 1. 项目简介
本项目为 2026 学年 Java 编程期末项目，使用 Java Swing 实现桌面端图书管理系统。系统围绕图书馆日常业务，提供图书信息维护、读者管理、图书借阅、图书归还和逾期记录统计等功能。

项目采用分层结构：`model` 保存实体数据，`dao` 负责数据访问，`service` 封装业务规则，`ui` 负责图形界面。当前版本使用内存集合保存数据，便于课程项目演示；后续可在 DAO 层替换为 JDBC 或数据库实现。

## 2. 选题理由
- 图书管理是典型的信息管理场景，能够覆盖 Java 面向对象、集合、异常处理、日期时间、图形界面等课程核心知识点。
- 业务规则清晰，包括库存校验、借阅上限、归还登记和逾期判断，适合展示程序设计与实现能力。
- 系统界面贴近真实使用场景，可通过演示视频直观展示新增、查询、借书、还书等完整流程。

## 3. 功能清单
| 模块 | 功能 |
| --- | --- |
| 图书管理 | 新增图书、按书名/作者/ISBN 查询、删除图书、查看库存与出版信息 |
| 读者管理 | 新增读者、按姓名/编号/电话查询、删除读者、设置借阅上限 |
| 借阅登记 | 校验读者与图书状态、检查库存和借阅上限、生成借阅记录 |
| 归还登记 | 登记归还日期、恢复图书库存、更新借阅状态 |
| 逾期统计 | 统计当前借阅中且超过应还日期的记录数量 |

## 4. 技术栈
- Java 8（JDK 1.8）
- Swing（JFrame、JTable、JTabbedPane、JDialog）
- Maven 构建
- JUnit 4（测试依赖）

## 5. 目录结构
```
LibraryManagementSystem/
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── sunyichun
    │               ├── Main.java
    │               ├── model
    │               │   ├── Book.java
    │               │   ├── Member.java
    │               │   └── LoanRecord.java
    │               ├── dao
    │               │   ├── BookDao.java
    │               │   ├── MemberDao.java
    │               │   └── LoanDao.java
    │               ├── service
    │               │   └── LibraryService.java
    │               └── ui
    │                   └── LibraryFrame.java
    └── test
```

## 6. 运行方式
### 方式一：使用 Maven
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.sunyichun.Main"
```

### 方式二：在 IDE 中运行
1. 将项目导入 IntelliJ IDEA 或 Eclipse。
2. 等待 Maven 依赖加载完成。
3. 运行 `src/main/java/com/sunyichun/Main.java`。

## 7. 主要类说明
- `Book`：图书实体，包含 ISBN、书名、作者、出版社、分类、库存、出版日期。
- `Member`：读者实体，包含读者编号、姓名、电话和借阅上限。
- `LoanRecord`：借阅记录，包含记录编号、读者、图书、借出日期、应还日期、归还状态。
- `BookDao` / `MemberDao` / `LoanDao`：数据访问层，提供增删改查与条件查询。
- `LibraryService`：业务服务层，负责借书、还书、逾期判断和业务规则校验。
- `LibraryFrame`：Swing 主界面，负责表格展示和交互操作。

## 8. 业务规则
1. 借书前必须确认读者存在，且读者当前借阅数量未超过借阅上限。
2. 借书前必须确认图书存在，且可用库存大于 0。
3. 借出后图书可用库存减 1；归还后可用库存加 1。
4. 还书时根据借阅记录编号定位记录，记录一旦归还不可重复归还。
5. 借阅日期晚于应还日期且尚未归还的记录判定为逾期。

## 9. 结果分析与讨论
本系统完成了图书管理的基础闭环流程。相比命令行程序，Swing 界面更便于业务操作和结果展示；分层结构使业务规则与界面分离，后续扩展数据库、用户登录或图书分类统计时不需要重写全部界面代码。

当前限制：数据保存在内存中，程序退出后数据不会持久化；尚未实现密码登录、预约借书、罚款计算和报表导出。这些内容可作为后续改进方向。

## 10. 参考资料
- Oracle. Java Platform, Standard Edition 8 Documentation[EB/OL]. https://docs.oracle.com/javase/8/docs/
- Oracle. Swing Tutorial[EB/OL]. https://docs.oracle.com/javase/tutorial/uiswing/
- 陈明. Java 程序设计基础[M]. 北京: 清华大学出版社, 2021.

## 11. 版权说明
本项目源代码由作者本人独立编写。项目未直接复制第三方完整程序；如后续引用开源代码，将在本节及源代码注释中明确标注来源、许可证和个人修改内容。

## 12. 演示视频说明
演示视频可作为额外积分材料提交，视频内容包括：项目启动、图书新增与查询、读者新增、借书流程、还书流程、逾期统计，以及 README 和项目结构介绍。
