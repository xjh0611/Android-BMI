# 02｜从零新建 Java + XML Android 项目（逐点击）

## A. 打开 Android Studio

1. Windows 开始菜单搜索 Android Studio。
2. 或按老师 Setup PDF 示例路径启动：`C:\Program Files\Android\Android Studio\bin\studio64.exe`。
3. 到 Welcome 页面。

## B. 新建项目

1. 点击 **New Project**。
2. 左侧选择 **Phone and Tablet**。
3. 选择 **Empty Views Activity**（不是 Compose Empty Activity）。
4. 点击 **Next**。

## C. 填写参数

| 字段 | 示例 | 说明 |
|---|---|---|
| Name | BMIExam | 项目名称 |
| Package name | com.example.bmi | 与资料库模板的 Java package 一致 |
| Save location | D:\AndroidProjects\BMIExam | 用英文路径，避免非 ASCII 路径问题 |
| Language | Java | 与 A2–A5 一致 |
| Minimum SDK | API 21 | 复用 A2–A5；题目指定时优先按题目 |
| Build configuration | Groovy DSL（如果可选） | 与现有 build.gradle 模板一致 |

Setup PDF 第 7 页示例显示 Kotlin DSL。如果向导默认 Kotlin DSL，也可以使用 `templates/00_gradle/*.kts`，不要把 Groovy 语法直接粘进 `.kts` 文件。

点击 **Finish**，等待项目导入。

## D. 第一次运行 Hello World

1. 等待 Gradle Sync / Indexing 完成。
2. 右上运行配置选 `app`。
3. 设备选择 `Pixel 6 API 33`。
4. 点击绿色三角形 Run，或按 `Shift + F10`。
5. 确认模拟器出现默认页面。

## E. 自动生成文件

- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/<package>/MainActivity.java`
- `app/src/main/res/layout/activity_main.xml`
- `app/build.gradle` 或 `app/build.gradle.kts`
- 根目录 `build.gradle` / `build.gradle.kts`
- `settings.gradle` / `settings.gradle.kts`

不要手工创建 `R.java`。

## F. 新建 Java / XML / Package

- Package：右键 `app → java → package` → `New → Package`。
- Java Class：右键目标 Package → `New → Java Class`。
- XML Layout：右键 `res/layout` → `New → Layout Resource File`。
- Menu XML：右键 `res/menu` → `New → Menu Resource File`；没有 menu 时先创建 Android Resource Directory，Resource type 选 menu。
- values：右键 `res/values` → `New → Values Resource File`。

## G. 每新建一个功能就验证

1. Ctrl+S。
2. 改 Gradle 后 Sync Now。
3. Build → Make Project / Rebuild Project。
4. Run。
5. 查看 Build Output / Logcat。
