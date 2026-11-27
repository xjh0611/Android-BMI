# 21｜从零到 APK：考试完整操作清单

## 阶段 1：读题拆需求

写下：
- 输入字段 / 数据类型。
- 输出内容。
- 计算公式和分类。
- 页面数量。
- 要保存什么。
- 是否有历史查询 / 列表 / 图表。
- 菜单、语言、横屏要求。
- 架构要求。
- Manifest 权限。
- 提交格式 / 截图 / 文件名。

## 阶段 2：新建项目

1. File → New → New Project。
2. Phone and Tablet → Empty Views Activity。
3. Language 选 Java。
4. 设置包名、英文 Save location、Minimum SDK。
5. Finish。
6. 等 Sync。
7. Run 默认 Hello World。

## 阶段 3：先做最小版本

1. `activity_main.xml` 放输入控件和按钮。
2. `MainActivity.java` `setContentView`。
3. `findViewById`。
4. 按钮 setOnClickListener。
5. 读取输入。
6. Toast 显示临时值。
7. Build / Run。

## 阶段 4：校验 + Model 计算

1. trim。
2. 空值检查。
3. try-catch parse。
4. 范围检查 / Double.isFinite。
5. 调用 Model。
6. 显示结果。
7. 用正常值、边界值、错误值测试。

## 阶段 5：多页面

1. 新建目标 Activity。
2. 新建 XML。
3. Manifest 注册。
4. Intent putExtra。
5. 目标 Activity getIntent / Bundle。
6. Build / Run。

## 阶段 6：架构（若要求）

- MVP：View Interface + Presenter + Model。
- MVVM：ViewModel + LiveData + Repository。
- MVI：Intent + Store + State + render。
- 不要求架构时先保证功能，不要过度设计。

## 阶段 7：持久化

- 简单用户设置：SharedPreferences。
- 多条业务记录：SQLite。
- 同日覆盖：日期 PRIMARY KEY + CONFLICT_REPLACE。
- 查询：Cursor → List<Model> → ViewModel → Activity。

## 阶段 8：UI 附加功能

- 中文：values-zh-rCN。
- 菜单：res/menu + callbacks。
- 横屏：layout-land，同 ID。
- 图表：Canvas View + 数据。
- API：Manifest INTERNET + Repository + 后台线程 + JSON。

## 阶段 9：测试

至少测试：
- 正常值。
- 空值。
- 非数字。
- 0、负数、极大值。
- 同日重复记录。
- 退出重启。
- 屏幕旋转。
- 中英文。
- 网络失败 / Mock（如果有 API）。

## 阶段 10：Build 和提交

1. Ctrl+S。
2. Gradle 改动 → Sync Now。
3. Build → Rebuild Project。
4. Run 到模拟器测试。
5. Build → Build Bundle(s) / APK(s) → Build APK(s)。
6. APK 默认路径 `app/build/outputs/apk/debug/app-debug.apk`。
7. 按题目复制源码、APK、截图。
8. ZIP 文件名、根目录层级必须严格符合题目。
