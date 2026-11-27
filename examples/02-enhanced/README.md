# 02 增强 BMI：MVVM + 双语 + 菜单 + API + 持久化 + 折线图

[回到资料首页](../../README.md) · [增强功能教学](../../guides/03-enhanced-bmi-step-by-step.md) · [基础版本](../01-basic/README.md)

## 包含的完整功能

- A2：输入、校验、Intent 跳转、报告与原分类表。
- A3：应用内英文/简体中文切换；Options Menu；报告 BMI 文本长按 Context Menu；专门横屏布局；MVVM。
- A4：报告点击按钮后输入 Qwen API Key，后台调用 API，将 BMI、年龄、性别发送，按应用语言请求回复。网络失败显示错误；不伪造 AI 成功。默认不自动发送，密钥不写源码、不持久保存。
- A5：SharedPreferences 记住年龄、性别、身高，冷启动自动回填；SQLite 按本地日期保存一天最新一次 BMI；最近 30 天历史和 Canvas 折线图。

本目录是原 A5 的改进教学副本，与原提交文件分开。所有实际依赖图片已改为可在网页阅读、复制的 VectorDrawable XML；无需下载 PNG。原位图仍保留在旧资料中。

## 从基础版升级时怎么做

这不是“只多贴一个 Main”。增强类、资源和 Manifest 相互引用，请按 `COPY_MAP.tsv` 成套复制。

1. 先关闭正在运行的 App，保留一个能运行的基础版副本供考前练习回退。
2. Java 包保持 `com.example.myapplication`，将下面所有 Java 文件放在对应子包；同名文件全文替换。
3. 将所有 `res` 文本文件按相同目录放入；`layout-land` 文件名与竖屏一致，`values-zh-rCN` 文件仍叫 `strings.xml`。
4. 替换 Manifest。确认 HistoryActivity 和 ReportActivity 都注册。
5. 用增强 `app/build.gradle` 增加 ViewModel / LiveData 与 Material 依赖；AGP 7.3.1 / Gradle 7.4 / JDK 11 保持同一旧基线。
6. Sync → Build → Run，先测试本地 BMI 与保存，再测试语言和横屏，最后按需要测试网络。
7. 若当前新工程的 root `build.gradle`、wrapper、SDK 版本已经是老师要求的另一套，先对照兼容关系，保留能工作的工具链，不机械降级。

## 数据和调用约定

| 项目 | 具体约定 |
|---|---|
| package / namespace | `com.example.myapplication` |
| applicationId | `com.example.myapplication.storage`，与基础版可并存 |
| Intent age | `int`，用 `getIntExtra` 接收 |
| Intent height / weight | `double`，单位 cm / kg |
| Intent gender | 固定 `Male` / `Female`，不能把中文显示文字当业务键 |
| profile preferences | 文件 `bmi_user_profile`，键 `age` / `gender` / `height_cm` |
| height preference 类型 | `float`，课程中普通身高精度足够；计算本身仍为 double |
| language preferences | 文件 `bmi_settings`，键 `language`，值 `en` / `zh` |
| SQLite | `bmi_history.db`，版本 1，表 `bmi_records` |
| 唯一日期 | `record_date TEXT PRIMARY KEY`，格式 `yyyy-MM-dd` |
| 其他字段 | `bmi`、`age`、`gender`、`height_cm`、`weight_kg`、`is_demo` |
| 写入 | `insertWithOnConflict(..., CONFLICT_REPLACE)`；同一天新测量替换旧行 |
| 趋势范围 | 今天向前 29 天并含今天，共 30 天，非固定自然月 |

## MVVM 实际调用链

1. **MainActivity** 从控件读取输入并进行即时校验，把有效数值交给 **MeasurementViewModel.save**。
2. **MeasurementViewModel** 在单线程执行器中调用计算模型、**BmiHistoryRepository**、**UserPreferencesRepository**，保存成功才发出 SUCCESS 状态。
3. Main 观察状态并一次性消费导航，发送类型一致的 Intent；旋转不会重复消费成功事件。
4. **ReportActivity** 观察 **BmiViewModel** 的本地结果和 AI 请求状态。报告渲染不写数据库，因此旋转报告或重绘不会拿旧测量覆盖新记录。
5. **HistoryActivity** 观察 **HistoryViewModel**；后者通过 **BmiHistoryRepository → BmiHistoryDbHelper** 在后台读取历史；图表只画当前数据。

后台保存发生在用户按查看报告之后。保存失败会留在输入页并提示重试，不会假装已经保存成功。App 被系统强制终止时尚未完成的操作不保证完成；出现报告代表这次数据库写入已经返回成功。

## 菜单、图表、AI 入口

- 主页面右上角 Options Menu：English / 中文 / About。主题必须带 ActionBar，本版本已配置。
- 报告里长按 BMI 数值文本 `report_result`：复制 BMI 或分享。
- 主页面“查看 BMI 历史”或报告同名按钮：打开 History。
- History 中“插入演示数据”按钮 `addDemoRecordsButton`：按距今天 27、20、13、6、1 天生成 5 点，标记 DEMO。已有日期不覆盖。多次点击不会重复增加同一天数据。
- 图表 X 坐标用日期差，不按列表下标平均分布；完整值在下方列表，超过 6 条时避免每点数字挤在一起。
- 报告 AI 按钮：输入自己的 key；接口地址与模型在 `ai/AiRepository.java` 顶部 `API_URL` / `MODEL_NAME`。区域必须与 key 匹配。本参考默认北京按量端点及 qwen-plus；考前核对服务当前配置，API 可用性取决于账号、网络和额度。

## 必做验证

1. 21、Male、175、68 → 报告 `22.20` → 查看历史：今天 1 行。
2. 返回 Main，体重改为 70 → `22.86`；历史今天仍 1 行且变为 `22.86`。
3. 在任务列表划掉 App，再打开：年龄、身高、性别回填；体重不要求持久记住。
4. 新报告保存后，旋转或回到旧报告再看历史，旧页不会重新写入旧 BMI。
5. 插入演示数据：至少 5 个不同日期演示点；列表和图表告知 DEMO。
6. Main 切中文、查看报告、旋转横屏：文字、布局、操作仍能使用。切回英文重复一次。
7. 有网络和可用 key 时验证真正 AI 回复；断网时应看到失败而非伪造建议。考试期间按老师规则禁用 AI，本功能留作考前课程代码理解。

## 文件对应表

目标路径相对你自己的 Android 工程根目录。VectorDrawable 是 XML 文本，同样可以复制；Gradle wrapper 的 JAR 由新建工程提供。`verification/` 不必放入 App。

| 参考文件（点开看完整代码） | 目标位置 |
|---|---|
| [.gitignore](.gitignore) | `.gitignore` |
| [app/build.gradle](app/build.gradle) | `app/build.gradle` |
| [app/proguard-rules.pro](app/proguard-rules.pro) | `app/proguard-rules.pro` |
| [app/src/main/AndroidManifest.xml](app/src/main/AndroidManifest.xml) | `app/src/main/AndroidManifest.xml` |
| [app/src/main/java/com/example/myapplication/HistoryActivity.java](app/src/main/java/com/example/myapplication/HistoryActivity.java) | `app/src/main/java/com/example/myapplication/HistoryActivity.java` |
| [app/src/main/java/com/example/myapplication/LocaleHelper.java](app/src/main/java/com/example/myapplication/LocaleHelper.java) | `app/src/main/java/com/example/myapplication/LocaleHelper.java` |
| [app/src/main/java/com/example/myapplication/MainActivity.java](app/src/main/java/com/example/myapplication/MainActivity.java) | `app/src/main/java/com/example/myapplication/MainActivity.java` |
| [app/src/main/java/com/example/myapplication/ReportActivity.java](app/src/main/java/com/example/myapplication/ReportActivity.java) | `app/src/main/java/com/example/myapplication/ReportActivity.java` |
| [app/src/main/java/com/example/myapplication/ai/AiRepository.java](app/src/main/java/com/example/myapplication/ai/AiRepository.java) | `app/src/main/java/com/example/myapplication/ai/AiRepository.java` |
| [app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java](app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java) | `app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java` |
| [app/src/main/java/com/example/myapplication/history/BmiHistoryRepository.java](app/src/main/java/com/example/myapplication/history/BmiHistoryRepository.java) | `app/src/main/java/com/example/myapplication/history/BmiHistoryRepository.java` |
| [app/src/main/java/com/example/myapplication/history/BmiRecord.java](app/src/main/java/com/example/myapplication/history/BmiRecord.java) | `app/src/main/java/com/example/myapplication/history/BmiRecord.java` |
| [app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java](app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java) | `app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java` |
| [app/src/main/java/com/example/myapplication/history/HistoryViewModel.java](app/src/main/java/com/example/myapplication/history/HistoryViewModel.java) | `app/src/main/java/com/example/myapplication/history/HistoryViewModel.java` |
| [app/src/main/java/com/example/myapplication/model/BmiCalculator.java](app/src/main/java/com/example/myapplication/model/BmiCalculator.java) | `app/src/main/java/com/example/myapplication/model/BmiCalculator.java` |
| [app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java](app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java) | `app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java` |
| [app/src/main/java/com/example/myapplication/viewmodel/BmiViewModel.java](app/src/main/java/com/example/myapplication/viewmodel/BmiViewModel.java) | `app/src/main/java/com/example/myapplication/viewmodel/BmiViewModel.java` |
| [app/src/main/java/com/example/myapplication/viewmodel/MeasurementViewModel.java](app/src/main/java/com/example/myapplication/viewmodel/MeasurementViewModel.java) | `app/src/main/java/com/example/myapplication/viewmodel/MeasurementViewModel.java` |
| [app/src/main/res/drawable/bot_fat.xml](app/src/main/res/drawable/bot_fat.xml) | `app/src/main/res/drawable/bot_fat.xml` |
| [app/src/main/res/drawable/bot_fit.xml](app/src/main/res/drawable/bot_fit.xml) | `app/src/main/res/drawable/bot_fit.xml` |
| [app/src/main/res/drawable/bot_thin.xml](app/src/main/res/drawable/bot_thin.xml) | `app/src/main/res/drawable/bot_thin.xml` |
| [app/src/main/res/drawable/icon_128.xml](app/src/main/res/drawable/icon_128.xml) | `app/src/main/res/drawable/icon_128.xml` |
| [app/src/main/res/layout/activity_history.xml](app/src/main/res/layout/activity_history.xml) | `app/src/main/res/layout/activity_history.xml` |
| [app/src/main/res/layout/activity_main.xml](app/src/main/res/layout/activity_main.xml) | `app/src/main/res/layout/activity_main.xml` |
| [app/src/main/res/layout/activity_report.xml](app/src/main/res/layout/activity_report.xml) | `app/src/main/res/layout/activity_report.xml` |
| [app/src/main/res/layout-land/activity_main.xml](app/src/main/res/layout-land/activity_main.xml) | `app/src/main/res/layout-land/activity_main.xml` |
| [app/src/main/res/layout-land/activity_report.xml](app/src/main/res/layout-land/activity_report.xml) | `app/src/main/res/layout-land/activity_report.xml` |
| [app/src/main/res/menu/context_menu.xml](app/src/main/res/menu/context_menu.xml) | `app/src/main/res/menu/context_menu.xml` |
| [app/src/main/res/menu/options_menu.xml](app/src/main/res/menu/options_menu.xml) | `app/src/main/res/menu/options_menu.xml` |
| [app/src/main/res/values/colors.xml](app/src/main/res/values/colors.xml) | `app/src/main/res/values/colors.xml` |
| [app/src/main/res/values/strings.xml](app/src/main/res/values/strings.xml) | `app/src/main/res/values/strings.xml` |
| [app/src/main/res/values/themes.xml](app/src/main/res/values/themes.xml) | `app/src/main/res/values/themes.xml` |
| [app/src/main/res/values-night/themes.xml](app/src/main/res/values-night/themes.xml) | `app/src/main/res/values-night/themes.xml` |
| [app/src/main/res/values-zh-rCN/strings.xml](app/src/main/res/values-zh-rCN/strings.xml) | `app/src/main/res/values-zh-rCN/strings.xml` |
| [app/src/main/res/xml/backup_rules.xml](app/src/main/res/xml/backup_rules.xml) | `app/src/main/res/xml/backup_rules.xml` |
| [app/src/main/res/xml/data_extraction_rules.xml](app/src/main/res/xml/data_extraction_rules.xml) | `app/src/main/res/xml/data_extraction_rules.xml` |
| [build.gradle](build.gradle) | `build.gradle` |
| [gradle/wrapper/gradle-wrapper.jar](gradle/wrapper/gradle-wrapper.jar) | `gradle/wrapper/gradle-wrapper.jar` |
| [gradle/wrapper/gradle-wrapper.properties](gradle/wrapper/gradle-wrapper.properties) | `gradle/wrapper/gradle-wrapper.properties` |
| [gradle.properties](gradle.properties) | `gradle.properties` |
| [gradlew](gradlew) | `gradlew` |
| [gradlew.bat](gradlew.bat) | `gradlew.bat` |
| [settings.gradle](settings.gradle) | `settings.gradle` |

## 验证记录

见 [VERIFICATION.md](VERIFICATION.md)。完整 Android 构建及模拟器验收需在你的 Android Studio / Lab PC 运行；不能把静态检查当成已生成 APK。
