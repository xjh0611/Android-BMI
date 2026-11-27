# CODE_INDEX｜完整代码模板索引与准确目标路径

**先读规则：**
1. 模板 Java 的 package 多数是 `com.example.bmi`。新建项目时，建议 wizard 的 Package name 填 `com.example.bmi`，这样复制 Java 文件不需要全局改 package。
2. Gradle 模板把 `namespace` 设为 `com.example.bmi`，把 `applicationId` 设为 `com.example.bmi.exam`。它们可以不同。
3. 模板名带 `_A5`、`_MVP` 等后缀是为了避免资料库重名。复制到新工程时按下面目标文件名重命名。
4. 不要同时复制 MVP、MVVM、MVI 三套 ReportActivity。**考试题目要求哪一种，就只选那一种。**
5. 所有模板都是可编辑独立文件；复制后检查 package、R.id、strings、drawable、Manifest 是否匹配当前题目。

## 1. Gradle / 项目配置

| 模板 | 目标项目路径 |
|---|---|
| `00_gradle/root_build.gradle` | 根目录 `build.gradle`（Groovy） |
| `00_gradle/app_build.gradle` | `app/build.gradle`（Groovy） |
| `00_gradle/settings.gradle` | 根目录 `settings.gradle` |
| `00_gradle/gradle-wrapper.properties` | `gradle/wrapper/gradle-wrapper.properties` |
| `00_gradle/root_build.gradle.kts` | 根目录 `build.gradle.kts`（Kotlin DSL） |
| `00_gradle/app_build.gradle.kts` | `app/build.gradle.kts`（Kotlin DSL） |
| `00_gradle/settings.gradle.kts` | 根目录 `settings.gradle.kts` |

Groovy 和 Kotlin DSL 二选一，不能把 Groovy 语法粘贴进 `.kts`。

## 2. A2 风格基础 BMI

| 模板 | 目标项目路径 |
|---|---|
| `01_basic_bmi/MainActivity.java` | `app/src/main/java/com/example/bmi/MainActivity.java` |
| `01_basic_bmi/ReportActivity.java` | `app/src/main/java/com/example/bmi/ReportActivity.java` |
| `01_basic_bmi/BmiCalculator.java` | `app/src/main/java/com/example/bmi/model/BmiCalculator.java` |
| `01_basic_bmi/activity_main.xml` | `app/src/main/res/layout/activity_main.xml` |
| `01_basic_bmi/activity_report.xml` | `app/src/main/res/layout/activity_report.xml` |
| `01_basic_bmi/strings.xml` | `app/src/main/res/values/strings.xml` |
| `01_basic_bmi/strings_zh-rCN.xml` | `app/src/main/res/values-zh-rCN/strings.xml` |
| `01_basic_bmi/AndroidManifest.xml` | `app/src/main/AndroidManifest.xml` |
| `01_basic_bmi/drawable/bot_*.png` | `app/src/main/res/drawable/` |
| `01_basic_bmi/A2_original_MainActivity.java` | A2 原始代码对照，不建议直接覆盖 |
| `01_basic_bmi/A2_original_ReportActivity.java` | A2 原始代码对照，不建议直接覆盖 |

基础 BMI 模板的 ReportActivity 依赖 BmiCalculator、bot 图片和 strings。若题目不需要图片，可删掉 ImageView / drawable 引用。

## 3. A3 三种架构（选择一种）

### MVP

| 模板 | 目标路径 |
|---|---|
| `02_architecture/MVP/MainActivity.java` | `app/src/main/java/com/example/bmi/MainActivity.java` |
| `02_architecture/MVP/ReportActivity.java` | `app/src/main/java/com/example/bmi/ReportActivity.java` |
| `02_architecture/MVP/BmiPresenter.java` | `app/src/main/java/com/example/bmi/presenter/BmiPresenter.java` |
| `02_architecture/MVP/model/BmiCalculator.java` | `app/src/main/java/com/example/bmi/model/BmiCalculator.java` |

### MVVM

| 模板 | 目标路径 |
|---|---|
| `02_architecture/MVVM/MainActivity.java` | `app/src/main/java/com/example/bmi/MainActivity.java` |
| `02_architecture/MVVM/ReportActivity.java` | `app/src/main/java/com/example/bmi/ReportActivity.java` |
| `02_architecture/MVVM/BmiViewModel.java` | `app/src/main/java/com/example/bmi/viewmodel/BmiViewModel.java` |
| `02_architecture/MVVM/model/BmiCalculator.java` | `app/src/main/java/com/example/bmi/model/BmiCalculator.java` |

### MVI

| 模板 | 目标路径 |
|---|---|
| `02_architecture/MVI/MainActivity.java` | `app/src/main/java/com/example/bmi/MainActivity.java` |
| `02_architecture/MVI/ReportActivity.java` | `app/src/main/java/com/example/bmi/ReportActivity.java` |
| `02_architecture/MVI/model/BmiCalculator.java` | `app/src/main/java/com/example/bmi/model/BmiCalculator.java` |
| `02_architecture/MVI/BmiIntent.java` | `app/src/main/java/com/example/bmi/mvi/BmiIntent.java` |
| `02_architecture/MVI/BmiState.java` | `app/src/main/java/com/example/bmi/mvi/BmiState.java` |
| `02_architecture/MVI/BmiStore.java` | `app/src/main/java/com/example/bmi/mvi/BmiStore.java` |

三套架构共享 UI 资源在 `02_architecture/shared_resources/`，包括竖屏 / 横屏 layout、menu、values、drawable、Manifest。复制前先检查 Activity 使用的 R.id 和 strings 是否都在资源中。

MVVM / MVI 需要 Lifecycle 依赖；MVP 不需要 ViewModel 依赖。

## 4. A3 UI、多语言、菜单、横屏

| 模板 | 目标路径 |
|---|---|
| `03_ui/LocaleHelper.java` | `app/src/main/java/com/example/bmi/LocaleHelper.java` |
| `03_ui/options_menu.xml` | `app/src/main/res/menu/options_menu.xml` |
| `03_ui/context_menu.xml` | `app/src/main/res/menu/context_menu.xml` |
| `03_ui/activity_main.xml` | `app/src/main/res/layout/activity_main.xml` |
| `03_ui/activity_main_land.xml` | `app/src/main/res/layout-land/activity_main.xml` |
| `03_ui/activity_report.xml` | `app/src/main/res/layout/activity_report.xml` |
| `03_ui/activity_report_land.xml` | `app/src/main/res/layout-land/activity_report.xml` |
| `03_ui/strings.xml` | `app/src/main/res/values/strings.xml` |
| `03_ui/strings_zh-rCN.xml` | `app/src/main/res/values-zh-rCN/strings.xml` |
| `03_ui/full_resources/` | 按内部相对目录复制到 `app/src/main/res/` |

A5 的 strings 与 A3 的 strings 可能有资源名差异，不要把两个版本的 strings.xml 直接合并覆盖。以当前 Java 文件引用的 `R.string.*` 为准。

## 5. A4 AI / A5 存储

| 模板 | 目标路径 |
|---|---|
| `05_ai/AiRepository.java` | `app/src/main/java/com/example/bmi/ai/AiRepository.java` |
| `05_ai/BmiViewModel_A4_A5.java` | `app/src/main/java/com/example/bmi/viewmodel/BmiViewModel.java` |
| `05_ai/MockAdviceRepository.java` | `app/src/main/java/com/example/bmi/ai/MockAdviceRepository.java` |
| `04_storage/MainActivity_A5.java` | `app/src/main/java/com/example/bmi/MainActivity.java` |
| `04_storage/ReportActivity_A5.java` | `app/src/main/java/com/example/bmi/ReportActivity.java` |
| `04_storage/UserPreferencesRepository.java` | `app/src/main/java/com/example/bmi/storage/UserPreferencesRepository.java` |
| `04_storage/BmiRecord.java` | `app/src/main/java/com/example/bmi/history/BmiRecord.java` |
| `04_storage/BmiHistoryDbHelper.java` | `app/src/main/java/com/example/bmi/history/BmiHistoryDbHelper.java` |
| `04_storage/BmiHistoryRepository.java` | `app/src/main/java/com/example/bmi/history/BmiHistoryRepository.java` |
| `04_storage/HistoryViewModel.java` | `app/src/main/java/com/example/bmi/history/HistoryViewModel.java` |
| `04_storage/BmiTrendChartView.java` | `app/src/main/java/com/example/bmi/history/BmiTrendChartView.java` |
| `04_storage/HistoryActivity.java` | `app/src/main/java/com/example/bmi/HistoryActivity.java` |
| `04_storage/activity_history.xml` | `app/src/main/res/layout/activity_history.xml` |
| `04_storage/SimpleDailyRecord.java` | `app/src/main/java/com/example/bmi/history/SimpleDailyRecord.java` |
| `04_storage/SimpleDailyDbHelper.java` | `app/src/main/java/com/example/bmi/history/SimpleDailyDbHelper.java` |
| `04_storage/SimpleLineChartView.java` | `app/src/main/java/com/example/bmi/history/SimpleLineChartView.java` |

`MainActivity_A5` / `ReportActivity_A5` 是 A5 的完整版本。复制时去掉 `_A5` 后缀。

## 6. Service / Receiver / Fragment / 权限 / RecyclerView / Test

| 模板 | 目标路径 |
|---|---|
| `06_components/SimpleStartedService.java` | `app/src/main/java/com/example/bmi/SimpleStartedService.java` |
| `06_components/SimpleBroadcastReceiver.java` | `app/src/main/java/com/example/bmi/SimpleBroadcastReceiver.java` |
| `06_components/ExampleFragment.java` | `app/src/main/java/com/example/bmi/ExampleFragment.java` |
| `06_components/RuntimePermissionExample.java` | `app/src/main/java/com/example/bmi/RuntimePermissionExample.java` |
| `06_components/fragment_example.xml` | `app/src/main/res/layout/fragment_example.xml` |
| `06_components/activity_fragment_host.xml` | `app/src/main/res/layout/activity_fragment_host.xml` |
| `06_components/manifest_components_snippet.xml` | 复制 `<service>` / `<receiver>` 片段到 Manifest 的 `<application>` 内 |
| `08_widgets/SimpleItem.java` | `app/src/main/java/com/example/bmi/SimpleItem.java` |
| `08_widgets/SimpleItemAdapter.java` | `app/src/main/java/com/example/bmi/SimpleItemAdapter.java` |
| `08_widgets/row_simple_item.xml` | `app/src/main/res/layout/row_simple_item.xml` |
| `08_widgets/activity_recycler_example.xml` | `app/src/main/res/layout/activity_recycler_example.xml` |
| `07_testing/BmiCalculatorTest.java` | `app/src/test/java/com/example/bmi/BmiCalculatorTest.java` |

RecyclerView 需要 `androidx.recyclerview:recyclerview` 依赖。离线未缓存时，使用 ListView。

## 7. A5 完整项目本身

A5 当前工程源文件在项目 `app/src/main/` 中，`A5_SOURCE_MAP.md` 列出每个实际路径。考试时如果要从 A5 复制完整存储功能，优先从这个项目源文件复制，而不是从模板库重新拼装。
