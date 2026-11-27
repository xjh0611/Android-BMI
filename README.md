# EE5415 Android Java/XML 编程参考

这是面向 Windows + Android Studio 的考前练习资料。目标是让你看懂并亲手完成：创建项目、找到目标文件、修改界面与逻辑、运行、定位错误、生成 APK。资料同时保留以前的 ULTIMATE 全部文档和模板。

## 第一次打开，只走下面这条路线

1. 打开 [开始使用：我现在应该点哪里](START_HERE.md)。
2. 不会新建项目：打开 [01 从零新建项目](guides/01-new-project.md)。
3. 已看到 Hello World：打开 [02 基础 BMI，逐个文件跟着做](guides/02-basic-bmi-step-by-step.md)。
4. 已能输入并显示报告：打开 [03 增强 BMI：多语言、菜单、MVVM、AI 与存储](guides/03-enhanced-bmi-step-by-step.md)。
5. 要练比 BMI 更复杂的题：打开 [12 记录工具完整实战](guides/12-records-lab-step-by-step.md)。
6. 有报错：打开 [06 按报错找处理方法](guides/06-troubleshooting.md)。
7. 要上传这份材料：打开 [07 GitHub 上传与网页查阅](guides/07-github-upload-and-reading.md)。

## 看题目，直接选入口

| 题目出现的要求 | 先看什么 | 完整代码在哪里 |
|---|---|---|
| 输入数字、计算、显示结果、两个页面 | [基础 BMI 手把手](guides/02-basic-bmi-step-by-step.md) | [01-basic](examples/01-basic/README.md) |
| 中文/英文、Spinner、菜单、长按、横屏 | [增强 BMI 手把手](guides/03-enhanced-bmi-step-by-step.md) | [02-enhanced](examples/02-enhanced/README.md) |
| 记住上次输入，重新打开自动填 | [存储与字段变更](guides/10-functional-recipes.md) | [UserPreferencesRepository](examples/02-enhanced/app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java) |
| 保存每日最新结果、历史记录、BMI 折线图 | [增强 BMI 手把手](guides/03-enhanced-bmi-step-by-step.md) | [增强版 history 包](examples/02-enhanced/app/src/main/java/com/example/myapplication/history/) |
| 新增、编辑、删除、按月筛选、排序、多用户 | [记录工具完整实战](guides/12-records-lab-step-by-step.md) | [03-records-lab](examples/03-records-lab/README.md) |
| SQL 查询、统计、同日覆盖、联合主键 | [SQL 配方](guides/13-sql-and-state-recipes.md) | [RecordsDb](examples/03-records-lab/app/src/main/java/com/example/myapplication/records/RecordsDb.java) |
| MVP / MVVM / MVI | [三种架构如何选、如何拼](guides/14-architecture-and-components.md) | [原三架构模板](ULTIMATE/EXAM_REFERENCE/templates/02_architecture/) |
| HTTP、JSON、加载/错误状态 | [功能配方](guides/10-functional-recipes.md) | [AiRepository](examples/02-enhanced/app/src/main/java/com/example/myapplication/ai/AiRepository.java) |
| ListView / RecyclerView / Fragment / Service / Receiver | [组件接线](guides/14-architecture-and-components.md) | [原组件模板](ULTIMATE/EXAM_REFERENCE/templates/06_components/) |
| 想直接练列表、Fragment、权限、Service、广播 | [组件完整接线](guides/14-architecture-and-components.md) | [04-ui-components新完整宿主](examples/04-ui-components/README.md) |
| 每个用户每天保留最后一条 | [SQL与状态配方](guides/13-sql-and-state-recipes.md) | [05-sql-patterns完整帮助类](examples/05-sql-patterns/README.md) |
| 成绩、购物、温度、记账等不同题目 | [题目变了怎么改](guides/04-modify-for-new-questions.md) | [字段变更配方](guides/10-functional-recipes.md) |
| 找不到 Sync Now、Build、Run、Logcat | [Android Studio 按钮地图](guides/05-android-studio-buttons.md) | 不需要改源码 |
| 包名、R 红、依赖下载、模拟器、崩溃 | [排错手册](guides/06-troubleshooting.md) | 按第一条实际错误定位 |
| 生成 APK、测试、截图、打包 | [测试与交付](guides/09-test-and-submit.md) | 当前项目的 app/build/outputs/apk/debug/ |
| 不知道旧材料里的代码在哪 | [旧 ULTIMATE 全量目录](ULTIMATE/INDEX.md) | [原代码索引](ULTIMATE/EXAM_REFERENCE/CODE_INDEX.md) |

## 三套新示例与一套旧工程，分别使用

| 目录 | 用途 | Java 包名 | applicationId |
|---|---|---|---|
| [examples/01-basic](examples/01-basic/README.md) | 第一次从零搭 BMI | com.example.myapplication | com.example.myapplication |
| [examples/02-enhanced](examples/02-enhanced/README.md) | 把 A3–A5 的功能接在一起 | com.example.myapplication | com.example.myapplication.storage |
| [examples/03-records-lab](examples/03-records-lab/README.md) | 独立的 CRUD 强化练习 | com.example.myapplication | com.example.myapplication.recordslab |
| [a5-source](a5-source/README_WEB.md) | 以前 A5 的原始源码对照 | com.example.bmi | com.example.bmi.storage |

**一套一个练习项目。** 每套都有自己的 MainActivity、Manifest、strings、布局。不要同时把三个 MainActivity 放进同一个包，也不要把新示例的 MainActivity 与旧 A5 的 ReportActivity 混用。新的 01/02 示例统一用 int 年龄、double 身高/体重和固定 Male/Female 字符串传值；旧工程使用其原有协议。

## 本版新增的查阅方法

- 每个示例的 README 给出用途和复制范围。
- 每个示例的 COPY_MAP.tsv 给出源文件与目标文件的对应关系。
- [全文件导航](FILE_CATALOG.md)列出每份文档与每个代码文件，可通过浏览器 Ctrl+F 搜文件名。
- GitHub 仓库首页按 t 通常能打开文件查找；也可以直接点上方目录。
- Markdown 用 Preview 阅读，Java/XML 打开文件看源代码。无需先安装 Markdown 查看器。
- 先做一小组修改再 Build；运行检查通过后继续下一组。

## 版本与适用范围

新示例沿用你此前可工作的 Java/XML 课程组合：AGP 7.3.1、Gradle 7.4、compileSdk/targetSdk 32、Java 8 语言级别。新示例 minSdk 为 24。你已经能运行的工程可继续使用；不要仅为复制业务代码，盲目把另一代 Android Studio 的所有 Gradle 文件替换成旧版。实验室的最终安装环境以老师 Week 13 设置说明为准。

原 ULTIMATE 中关于“纯离线考试”以及“将额外参考材料放进 Canvas 作业”的历史说明，已被 2026-11-27 新通知更新；当前查阅方式见 [规则与使用范围](REFERENCE_STATUS.md)。归档内容保留原样是为了不遗漏旧资料。

## 核验与资料来源

- [新版与旧版的区别](WHATS_NEW.md)
- [实际验证记录及限制](VERIFICATION.md)
- [技术资料出处](SOURCES.md)
- [旧 ULTIMATE 保留清单](verification/ultimate-original-manifest.json)
- [前几次作业的知识地图](guides/11-assignments-map.md)
- [旧材料适配注意点](ERRATA.md)

这是一份考前学习与参考资料，不能预知试题或保证覆盖所有变化。考试中应按题目独立完成实现，不使用 AI、远程控制或外部协助；GitHub 资料只按老师允许的网页方式查阅。
