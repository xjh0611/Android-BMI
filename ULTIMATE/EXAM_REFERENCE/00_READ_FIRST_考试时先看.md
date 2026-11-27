# 00｜考试时先看：从空白工程到可运行 APK

**先打开 `00_终极考试导航_题目一看就知道.md`，按题目关键词确定功能和文件，再按本页顺序操作。**

## 0. 先判断题目要什么

| 题目用词 | 先想到什么 | 常见文件 |
|---|---|---|
| 输入、计算、结果 | Activity + XML + Model | MainActivity、ReportActivity、Calculator |
| 记住上次输入 | SharedPreferences | UserPreferencesRepository |
| 保存多条历史 | SQLite | DatabaseHelper / BmiHistoryDbHelper |
| 趋势、折线图 | Canvas + SQLite 查询 | LineChartView |
| 网络、AI、服务器 | INTERNET + Repository + JSON + 子线程 | AiRepository |
| 中文英文 | values + values-zh-rCN | strings.xml、LocaleHelper |
| 横屏 | layout-land | activity_main.xml |
| 菜单、长按 | Options Menu / Context Menu | res/menu/*.xml |
| 多层代码分离 | MVP / MVVM / MVI | Presenter / ViewModel / Store |

## 1. 考试推荐顺序

1. 读题，把输入、输出、保存、页面、权限、语言、方向要求圈出来。
2. 新建项目：`File → New → New Project → Phone and Tablet → Empty Views Activity`。
3. 选择 Java，填写项目名、包名、保存路径、Minimum SDK。
4. 等项目导入，先运行默认 Hello World。
5. 修改 Gradle（如果有需要），执行 Sync。
6. 先做最小可运行版本：主界面 + 一个按钮 + 结果界面。
7. 加输入校验和页面传值。
8. 加题目要求的持久化、菜单、语言、横屏、API 或图表。
9. 每完成一类功能就 Build 一次。
10. 最后 Rebuild、Run、测试边界情况、生成 APK、整理源码和截图。

## 2. 不要一次写完所有代码

- 第一轮：空工程 Build / Run。
- 第二轮：XML 控件 + findViewById。
- 第三轮：按钮事件 + 输入校验。
- 第四轮：Model 计算。
- 第五轮：Intent 页面跳转。
- 第六轮：SharedPreferences / SQLite。
- 第七轮：图表 / API / 多语言 / 横屏。

这样出错时能定位到最近一次改动。

## 3. 考试时如何查资料

- 不记得路径：`05_项目结构与文件定位.md`。
- 不知道新建什么文件：`CODE_INDEX.md`。
- 看到 remember：`14_SharedPreferences.md`。
- 看到 history / records：`15_SQLite数据库.md`。
- 看到 chart / trend：`18_Canvas折线图.md`。
- 看到 API / JSON：`17_HTTP_API_JSON_线程.md`。
- Build 失败：`20_常见错误排查.md`。

## 4. 最重要原则

- `namespace`、Java `package`、`applicationId` 是三个相关但不同的东西。
- XML 的 `@+id/name` 必须与 Java 的 `R.id.name` 一致。
- `setContentView()` 对应的布局必须包含当前 Activity 要找的 View ID。
- 新 Activity 必须在 Manifest 注册。
- 网络请求不能放主线程。
- SQLite Cursor 要关闭。
- 同日只留一条记录：日期主键 / UNIQUE + `CONFLICT_REPLACE`。
- 不要把真实 API Key 写入源码或 APK。
- 每次重要改动后 Build。
