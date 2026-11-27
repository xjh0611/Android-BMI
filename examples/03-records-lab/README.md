# 03 Records Lab：比基础 BMI 多一层的完整练习

完整教程：[12 记录工具，一步一步做](../../guides/12-records-lab-step-by-step.md)。

这是独立的 Java/XML + MVVM 练习项目，练习多用户记录、SQLite 增删改查、月份和关键词筛选、日期/金额排序、合计、每日图表和文字分享。它不是 BMI 工程的替换片段；先在新的 RecordsPractice 项目使用。

## 项目约定

- namespace / Java 包名：com.example.myapplication。
- applicationId：com.example.myapplication.recordslab；可与另外两套练习同时安装。
- AGP 7.3.1、Gradle 7.4、compileSdk/targetSdk 32、minSdk 24、Java 8 语言级别。
- AppCompat 1.4.1、Lifecycle ViewModel/LiveData 2.5.1。
- 无互联网权限，无外部图表库，所有数据保存在应用私有存储。
- 用户名称只用于本地分组，不是身份验证或真实登录系统。
- 界面默认英文；系统简体中文环境使用 values-zh-rCN。此练习没有另加应用内语言切换按钮；需要该按钮时参考增强 BMI 的 LocaleHelper。

## 核心文件

| 文件 | 作用 |
|---|---|
| [MainActivity.java](app/src/main/java/com/example/myapplication/MainActivity.java) | 输入、按钮、日期选择、列表、编辑与长按菜单、分享 |
| [Record.java](app/src/main/java/com/example/myapplication/records/Record.java) | 一条记录的数据模型 |
| [Money.java](app/src/main/java/com/example/myapplication/records/Money.java) | 把金额字符串严格转换为整数分 |
| [RecordsDb.java](app/src/main/java/com/example/myapplication/records/RecordsDb.java) | SQLite 表、参数化查询、更新、删除、演示数据 |
| [RecordsViewModel.java](app/src/main/java/com/example/myapplication/records/RecordsViewModel.java) | 后台存储队列、加载状态、请求版本、生命周期清理 |
| [DailyChartView.java](app/src/main/java/com/example/myapplication/records/DailyChartView.java) | 同日合计、真实日历横轴、自绘折线 |
| [activity_main.xml](app/src/main/res/layout/activity_main.xml) | 可滚动表单和固定高度列表区 |
| [英文 strings.xml](app/src/main/res/values/strings.xml) | 默认完整字符串 |
| [中文 strings.xml](app/src/main/res/values-zh-rCN/strings.xml) | 中文字符串 |
| [themes.xml](app/src/main/res/values/themes.xml) | 有 ActionBar 的主题，显示分享菜单 |
| [AndroidManifest.xml](app/src/main/AndroidManifest.xml) | 注册入口 Activity |

所有源码路径和目标路径对应，见 [COPY_MAP.tsv](COPY_MAP.tsv)。考前若整体打开本示例，打开这个目录下含 settings.gradle 的项目根目录；若练习从零创建，按教程逐个建立文件并使用自己的本机 SDK 路径。

## 数据流

MainActivity → RecordsViewModel → 单线程 Executor → RecordsDb → LiveData State → MainActivity 列表/摘要 → DailyChartView。

数据库只在后台队列访问。每次加载清空旧行，失败时也不展示另一个用户的旧记录；回到主线程后再次检查请求编号，避免过时查询覆盖新界面。

## 题目变化最常改的地方

- “一天只要最新一条”：改数据库唯一约束和 save 逻辑；此例默认一天可有多条。
- “增加类别”：改模型、建表/迁移、ContentValues、Cursor、输入控件、筛选条件与展示。
- “求平均成绩”：改金额解析和单位，不能继续假设钱的整数分规则。
- “真实登录”：需增加认证设计，不能把 owner 文本框当密码登录。
- “显示每日平均”：DailyChartView 当前求同日合计，要改为 sum/count，并修改坐标/说明。

## 考前手工验收

1. user1：同一天新增 Lunch 25.50、Bus 8.00，列表2条、合计33.50、图表同一天1个点。
2. 修改 Lunch 为30.00，合计38.00、记录条数仍2。
3. 长按 Bus → Delete → 确认，列表1条、合计30.00。
4. 输入 user2 → Load user，应为空；user1数据仍保留。
5. 切回 user1，查询关键字 Lunch，只剩对应记录。
6. 切换月份，记录只在正确月份出现。金额保存到其他月份时会提示切换查看。
7. Open DEMO → 确认，同月1、8、15、22日四点；明确为示例数据。
8. 旋转屏幕，编辑草稿与已选择月份保留；返回桌面后重开，用户名称保留。

## 验证边界

本包记录了实际执行的 Java 金额逻辑检查、SQL行为检查、Java/XML语法和资源引用检查。这里没有 Android SDK，不能据此宣称已构建 APK 或在模拟器验收。完整结果见 [仓库验证报告](../../VERIFICATION.md)。
