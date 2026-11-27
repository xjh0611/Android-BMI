# 01 基础 BMI：从空 Java/XML 项目搭起第一个完整 App

[回到资料首页](../../README.md) · [从零新建教程](../../guides/01-new-project.md) · [文件复制与运行教程](../../guides/02-basic-bmi-step-by-step.md)

## 这一套能做什么

输入年龄、性别、身高（cm）、体重（kg），校验成功后跳转报告；报告显示年龄、性别、BMI 两位小数、原作业分级与严重提示。按“返回”回到输入页。默认英文，系统语言为简体中文时读取 `values-zh-rCN`；本基础版尚无应用内切换语言菜单。布局为可滚动纵向排列，旋转后仍可滚动操作；专门横屏布局在增强版。

三个 Java 文件配套使用。模型保留旧作业的男/女孩 6–18 岁表和成年阈值（18.5、23、25），仅作为本课程原规则复用，不代表另行验证的医疗标准。

## 必须统一的约定

- 包名与 namespace：`com.example.myapplication`。applicationId 同名。
- Main ID：`ageET`、`heightET`、`weightET`、`genderSpinner`、`reportBtn`。
- Report ID：`report_information`、`report_result`、`report_advice`、`report_warning`、`backButton`。
- Intent：`age` 是 `int`；`height`、`weight` 是 `double`；`gender` 是固定的 `Male` / `Female` 字符串。展示性别时才翻译。
- 以前聊天中存在把四项全存字符串、以及 `reportAge` 一类 ID 的版本。请成套采用本目录文件，不把旧 Main 与新 Report 混用。
- `21`、`175`、`68` 是 hint（提示），不是默认输入。必须真的输入数字。

## 复制的顺序

1. 新建 Java + Views/XML 工程，Package name 填 `com.example.myapplication`。先运行空页面。
2. 打开 `app/src/main/res/values/strings.xml`，用本目录同路径文件全文替换。将本目录 `themes.xml` 放到同目录。
3. 打开 `app/src/main/res/layout/activity_main.xml`，全文替换。创建 `activity_report.xml`，全文粘贴。
4. 在 `com.example.myapplication` 包下创建子包 `model`，再创建 `BmiCalculator` Java 类，全文替换。
5. 替换 `MainActivity.java`，新建 `ReportActivity.java`，全文粘贴。不要把 Markdown 反引号一起粘贴。
6. 替换 `app/src/main/AndroidManifest.xml`，使 `.ReportActivity` 已注册且 launcher 为 `.MainActivity`。
7. 创建 `res/values-zh-rCN` 资源目录，文件仍叫 `strings.xml`，复制中文内容。
8. 在固定旧工具链下，按下面的版本表保持配置一致。已有能运行的同版本工程只需检查依赖；不要无条件覆盖现代工程配置。
9. 若改了 Gradle，点 Sync Now 或 File → Sync Project with Gradle Files。只改 Java/XML 通常直接 Build。
10. Build → Make Project（新版可能叫 Assemble Project），看到 BUILD SUCCESSFUL 后选择设备，Run → Run 'app'。

## 工具链版本

| 项目 | 本示例 |
|---|---|
| Android Gradle Plugin | 7.3.1 |
| Gradle wrapper | 7.4 |
| Gradle JDK | 11（本旧组合的教学基线） |
| Java source/target | 8（与运行 Gradle 的 JDK 是两回事） |
| compileSdk / targetSdk / minSdk | 32 / 32 / 24 |
| 依赖 | AppCompat 1.4.1 |

此处提供完整 `build.gradle` 等文件，便于查阅版本。若学校实际要求另一套版本，应以学校环境为准。不要把 Groovy `.gradle` 文本粘到 `.gradle.kts`。不提供 `local.properties`，由你的 Android Studio 生成当前电脑 SDK 路径。`gradle-wrapper.jar`、`gradlew`、`gradlew.bat` 可保留新建工程生成的文件，不需要从网页复制二进制 JAR。

## 运行后亲手核对

| 操作 | 应看到什么 |
|---|---|
| 21、Male、175、68 → 查看报告 | BMI `22.20`，正常范围 |
| 改 70 kg | BMI `22.86` |
| 身高留空、0、负数或年龄 5 | 提示输入无效，不跳转 |
| 长按/旋转 | 此基础版没有 Context Menu；旋转不额外跳页 |
| 返回 | 回到原 Main；普通旋转由带 ID 的控件保存输入 |

## 文件对应表

表中目标均相对“你新建的 Android 工程根目录”。`COPY_MAP.tsv` 是可用文本编辑器打开的同一份路径清单。`verification/` 只供考前检查模型，不需要复制到 App。

| 参考文件（点开看完整代码） | 目标位置 |
|---|---|
| [.gitignore](.gitignore) | `.gitignore` |
| [app/build.gradle](app/build.gradle) | `app/build.gradle` |
| [app/proguard-rules.pro](app/proguard-rules.pro) | `app/proguard-rules.pro` |
| [app/src/main/AndroidManifest.xml](app/src/main/AndroidManifest.xml) | `app/src/main/AndroidManifest.xml` |
| [app/src/main/java/com/example/myapplication/MainActivity.java](app/src/main/java/com/example/myapplication/MainActivity.java) | `app/src/main/java/com/example/myapplication/MainActivity.java` |
| [app/src/main/java/com/example/myapplication/ReportActivity.java](app/src/main/java/com/example/myapplication/ReportActivity.java) | `app/src/main/java/com/example/myapplication/ReportActivity.java` |
| [app/src/main/java/com/example/myapplication/model/BmiCalculator.java](app/src/main/java/com/example/myapplication/model/BmiCalculator.java) | `app/src/main/java/com/example/myapplication/model/BmiCalculator.java` |
| [app/src/main/res/layout/activity_main.xml](app/src/main/res/layout/activity_main.xml) | `app/src/main/res/layout/activity_main.xml` |
| [app/src/main/res/layout/activity_report.xml](app/src/main/res/layout/activity_report.xml) | `app/src/main/res/layout/activity_report.xml` |
| [app/src/main/res/values/strings.xml](app/src/main/res/values/strings.xml) | `app/src/main/res/values/strings.xml` |
| [app/src/main/res/values/themes.xml](app/src/main/res/values/themes.xml) | `app/src/main/res/values/themes.xml` |
| [app/src/main/res/values-zh-rCN/strings.xml](app/src/main/res/values-zh-rCN/strings.xml) | `app/src/main/res/values-zh-rCN/strings.xml` |
| [build.gradle](build.gradle) | `build.gradle` |
| [gradle/wrapper/gradle-wrapper.jar](gradle/wrapper/gradle-wrapper.jar) | `gradle/wrapper/gradle-wrapper.jar` |
| [gradle/wrapper/gradle-wrapper.properties](gradle/wrapper/gradle-wrapper.properties) | `gradle/wrapper/gradle-wrapper.properties` |
| [gradle.properties](gradle.properties) | `gradle.properties` |
| [gradlew](gradlew) | `gradlew` |
| [gradlew.bat](gradlew.bat) | `gradlew.bat` |
| [settings.gradle](settings.gradle) | `settings.gradle` |

## 验证记录

见 [VERIFICATION.md](VERIFICATION.md)。完整 Android 构建及模拟器验收需在你的 Android Studio / Lab PC 运行；不能把静态检查当成已生成 APK。
