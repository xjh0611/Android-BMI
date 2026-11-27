# 03｜增强 BMI：菜单、语言、横屏、保存、历史、折线图和 ViewModel

> **用途：考前学习和搭建练习。** 所有网页复制、整文件替换都是考前操作。考试按老师允许的方式查阅，不下载或克隆 GitHub 项目，不使用 AI。A4 的 HTTP/LLM 代码保留供课程学习，下面会单独说明其触发方式。

[首页](../README.md) · [基础 BMI](02-basic-bmi-step-by-step.md) · [改成新题目](04-modify-for-new-questions.md) · [按钮与排错](05-android-studio-buttons.md)

## 0. 先明确这一版做了什么

本篇对应 **[examples/02-enhanced](../examples/02-enhanced/README.md)**。它是一套完整配套代码，使用 `com.example.myapplication`，可以从新项目搭建，也可以在第 02 篇已成功的基础项目上逐文件升级。

| 功能 | 本示例行为 |
|---|---|
| BMI | 保留课程模型、输入校验、报告显示 |
| 语言 | 输入页菜单切换 English / 中文，记住选择 |
| 菜单 | 输入页 options menu；报告 BMI 长按 context menu |
| 方向 | 输入页和报告页有 layout-land |
| 页面状态 | 旋转时保留当前输入；ViewModel 管理任务/报告状态 |
| 记住资料 | 保存成功计算时的年龄、性别、身高 |
| 历史记录 | SQLite 每个日期保留一条最新记录 |
| 历史范围 | 最近 30 个日历日，含今天 |
| 图表 | 自定义 Canvas 折线图，X 轴反映日期间隔 |
| 演示数据 | 手动插入并标为 DEMO，不覆盖已有日期 |
| HTTP/LLM | 主动点击、输入 key 后才请求；默认不请求 |

这套增强代码把保存放在“用户明确提交计算”的流程里。**Report 负责显示，旋转和重新观察状态不会再次保存历史。**

### 两种起点

- 已完成基础篇：继续当前 MyApplication，按本文替换和新增文件。
- 要练完整复建：先按[第 01 篇](01-new-project.md)新建 Java/XML 工程并运行默认页面，再执行本文全部文件步骤。

继续使用你当前的：

`D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication`

下文“目标路径”均相对这个工程根目录；若用 `D:\AndroidProjects\BMIPractice`，只替换根目录。新示例里的 Gradle 文件用于对照，你已经可运行的环境继续保留。

## 1. 先核对新增依赖，然后 Sync

打开[增强示例 app/build.gradle](../examples/02-enhanced/app/build.gradle)查看它用到了哪些库。不要直接用它替换所有新版项目配置。

| 依赖 | 旧兼容示例版本 | 负责什么 |
|---|---|---|
| AppCompat | `androidx.appcompat:appcompat:1.4.1` | AppCompatActivity、ActionBar |
| Material | `com.google.android.material:material:1.5.0` | 当前 Theme.MaterialComponents 主题 |
| ConstraintLayout | `androidx.constraintlayout:constraintlayout:2.1.3` | 配套布局 |
| ViewModel | `androidx.lifecycle:lifecycle-viewmodel:2.5.1` | 跨配置变化的界面状态 |
| LiveData | `androidx.lifecycle:lifecycle-livedata:2.5.1` | 状态观察 |

### 1.1 操作步骤

1. 打开当前工程 `app/build.gradle` 或 `app/build.gradle.kts`。检查点：文件在 app 模块。
2. 找到 `dependencies`。检查点：能看到已有依赖，可能是直接坐标，也可能是 libs 别名。
3. 对照上表，找出确实缺失的库。检查点：不要重复添加同一个库的不同版本。
4. 按你项目现有语法补充缺失项。检查点：Groovy 与 Kotlin DSL 没有混用。
5. 保存构建文件。检查点：出现 Sync Now 提示或可以手动同步。
6. 点击 **Sync Now**。检查点：同步成功。
7. 保留已经工作的插件、Gradle、JDK 和 SDK 配置。检查点：没有为照抄旧版本改变整套工具链。

### 1.2 旧兼容配置中依赖语法示例

如果你的项目正使用旧兼容方案，而且确实缺少这些项，Groovy 写法是：

~~~groovy
implementation 'androidx.appcompat:appcompat:1.4.1'
implementation 'com.google.android.material:material:1.5.0'
implementation 'androidx.constraintlayout:constraintlayout:2.1.3'
implementation 'androidx.lifecycle:lifecycle-viewmodel:2.5.1'
implementation 'androidx.lifecycle:lifecycle-livedata:2.5.1'
~~~

同样的 Kotlin DSL 写法是：

~~~kotlin
implementation("androidx.appcompat:appcompat:1.4.1")
implementation("com.google.android.material:material:1.5.0")
implementation("androidx.constraintlayout:constraintlayout:2.1.3")
implementation("androidx.lifecycle:lifecycle-viewmodel:2.5.1")
implementation("androidx.lifecycle:lifecycle-livedata:2.5.1")
~~~

两组都放在 dependencies 内，二选一。若现有项目已使用较新版、且能够构建，沿用现有版本和版本管理方式。不要把依赖声明粘贴到 Java 文件。

## 2. 建立目录：Java 包与资源目录分开

### 2.1 Java 包

目标基准目录：

`app/src/main/java/com/example/myapplication`

你当前的完整位置：

`D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\java\com\example\myapplication`

需要以下五个子包：

| 要创建的子包 | 最终完整包名 |
|---|---|
| model | `com.example.myapplication.model` |
| storage | `com.example.myapplication.storage` |
| history | `com.example.myapplication.history` |
| viewmodel | `com.example.myapplication.viewmodel` |
| ai | `com.example.myapplication.ai` |

对每个尚不存在的子包分别操作：

1. 在左侧切换 **Project** 视图。检查点：看到真实 src/main/java。
2. 右键 `com.example.myapplication` 主包。检查点：不是 test 或 androidTest。
3. 选择 **New → Package**。检查点：出现输入框。
4. 输入该行的包名。检查点：最终完整包名与表格一致，不重复前缀。
5. 确认创建。检查点：新包出现在主包下。

model 如果在基础篇已创建，直接使用，不要再建 model/model。

### 2.2 资源目录

目标基准目录：

`app/src/main/res`

| 目录 | Resource type | 限定符 | 作用 |
|---|---|---|---|
| layout | layout | 无 | 默认布局 |
| layout-land | layout | Orientation = Landscape | 横屏布局 |
| menu | menu | 无 | 菜单 XML |
| drawable | drawable | 无 | 可阅读的矢量图 XML |
| values | values | 无 | 默认 strings/colors/themes |
| values-zh-rCN | values | Locale = zh、CN | 简体中文 |
| values-night | values | Night Mode = Night | 夜间主题 |
| xml | xml | 无 | 备份规则 XML |

已有目录不重复创建。创建缺失目录的方法：

1. 右键 `res`。检查点：选中的是真实 res。
2. 选择 **New → Android Resource Directory**。检查点：出现创建窗口。
3. 选择表格中的 Resource type。检查点：资源类型正确。
4. 如需限定符，从 Available qualifiers 添加对应项。检查点：右侧出现方向、语言或 Night Mode 选项。
5. 设置限定符值。检查点：Directory name 与表格完全一致。
6. 点击 **OK**。检查点：Project 视图中出现准确的目录名。

重点检查：`layout-land` 与 `layout` 平级；`values-zh-rCN` 与 `values` 平级。不能在 layout 里面再建 layout-land。[官方：新增资源目录](https://developer.android.com/studio/write/add-resources)

## 3. 放入所有资源文件：每个链接对应一个准确目标

复制完整网页源码的方法见[基础篇第 2 节](02-basic-bmi-step-by-step.md)。以下均是考前练习。

### 3.1 默认文字、颜色、主题、中文和夜间主题

| 网页源文件 | 目标路径 |
|---|---|
| [默认 strings.xml](../examples/02-enhanced/app/src/main/res/values/strings.xml) | `app/src/main/res/values/strings.xml` |
| [colors.xml](../examples/02-enhanced/app/src/main/res/values/colors.xml) | `app/src/main/res/values/colors.xml` |
| [默认 themes.xml](../examples/02-enhanced/app/src/main/res/values/themes.xml) | `app/src/main/res/values/themes.xml` |
| [中文 strings.xml](../examples/02-enhanced/app/src/main/res/values-zh-rCN/strings.xml) | `app/src/main/res/values-zh-rCN/strings.xml` |
| [夜间 themes.xml](../examples/02-enhanced/app/src/main/res/values-night/themes.xml) | `app/src/main/res/values-night/themes.xml` |

对每一行：

1. 点击源文件链接。检查点：属于 examples/02-enhanced。
2. 在 Android Studio 打开对应目标文件。检查点：目录限定符与表格一致。
3. 若文件缺失，右键该目录选择 **New → Values Resource File**。检查点：名称填 strings、colors 或 themes，不重复扩展名。
4. 切换 XML 到 **Code**。检查点：可编辑文字源码。
5. 全选替换完整内容。检查点：没有把多个 resources 根标签拼在一起。
6. 保存。检查点：英文和中文的资源 name 对应。

增强主题名是 **`Theme.BMI`**，默认和夜间都使用带 ActionBar 的 MaterialComponents 主题。不要继续引用基础版 Theme.BMIWebReference，却只放增强菜单的一半配置。

### 3.2 三个默认布局和两个横屏布局

| 网页源文件 | 目标路径 |
|---|---|
| [默认输入页](../examples/02-enhanced/app/src/main/res/layout/activity_main.xml) | `app/src/main/res/layout/activity_main.xml` |
| [默认报告页](../examples/02-enhanced/app/src/main/res/layout/activity_report.xml) | `app/src/main/res/layout/activity_report.xml` |
| [历史页](../examples/02-enhanced/app/src/main/res/layout/activity_history.xml) | `app/src/main/res/layout/activity_history.xml` |
| [横屏输入页](../examples/02-enhanced/app/src/main/res/layout-land/activity_main.xml) | `app/src/main/res/layout-land/activity_main.xml` |
| [横屏报告页](../examples/02-enhanced/app/src/main/res/layout-land/activity_report.xml) | `app/src/main/res/layout-land/activity_report.xml` |

创建缺失布局的方法：

1. 右键目标 `layout` 或 `layout-land` 目录。检查点：先确认方向目录。
2. 选择 **New → Layout Resource File**。检查点：出现创建窗口。
3. 输入表格中的文件名，不含 .xml。检查点：横屏仍叫 activity_main 或 activity_report。
4. 点击 **OK**。检查点：文件建立在正确目录。
5. 点击编辑器 **Code**。检查点：看到 XML。
6. 全选替换为该行源文件。检查点：默认和横屏没有复制反。
7. 保存。检查点：文件末尾标签完整。

**不要把横屏文件命名为 activity_main_land.xml。** 本套 Java 始终引用 R.layout.activity_main，由 Android 根据配置选择 layout 或 layout-land 中的同名资源。

历史布局中有一行：

~~~xml
<com.example.myapplication.history.BmiTrendChartView
~~~

这是自定义 View 的完整类名，必须与后面创建的 Java 类一致。如果你改包名，这里也要改。

### 3.3 两个菜单

| 网页源文件 | 目标路径 |
|---|---|
| [options_menu.xml](../examples/02-enhanced/app/src/main/res/menu/options_menu.xml) | `app/src/main/res/menu/options_menu.xml` |
| [context_menu.xml](../examples/02-enhanced/app/src/main/res/menu/context_menu.xml) | `app/src/main/res/menu/context_menu.xml` |

1. 右键 `res/menu`。检查点：目录类型是 menu。
2. 选择 **New → Menu Resource File**。检查点：出现创建窗口。
3. 输入 `options_menu`。检查点：名称正确。
4. 点击 **OK**。检查点：文件建立。
5. 切到 **Code**。检查点：可以编辑 menu XML。
6. 用 options_menu 网页源码完整替换。检查点：包含 menu_english、menu_chinese、menu_about。
7. 保存。检查点：根标签为 menu。
8. 按同样步骤创建 `context_menu`。检查点：包含 context_copy、context_share。

只新建菜单 XML 不会自动出现菜单。后面的 MainActivity 和 ReportActivity 分别负责加载它们。

### 3.4 四个 drawable XML：不需要下载图片文件

| 网页源文件 | 目标路径 |
|---|---|
| [bot_thin.xml](../examples/02-enhanced/app/src/main/res/drawable/bot_thin.xml) | `app/src/main/res/drawable/bot_thin.xml` |
| [bot_fit.xml](../examples/02-enhanced/app/src/main/res/drawable/bot_fit.xml) | `app/src/main/res/drawable/bot_fit.xml` |
| [bot_fat.xml](../examples/02-enhanced/app/src/main/res/drawable/bot_fat.xml) | `app/src/main/res/drawable/bot_fat.xml` |
| [icon_128.xml](../examples/02-enhanced/app/src/main/res/drawable/icon_128.xml) | `app/src/main/res/drawable/icon_128.xml` |

对每个文件：

1. 右键 `res/drawable`。检查点：不是 mipmap。
2. 选择 **New → Drawable Resource File**。检查点：出现创建窗口。
3. 输入名称，例如 `bot_thin`。检查点：不含大写字母。
4. 点击 **OK**。检查点：生成 XML 文件。
5. 切到 **Code**。检查点：看到 XML 源码。
6. 全选替换为对应网页源码。检查点：最终以源码的 vector 根元素为准。
7. 保存。检查点：R.drawable.bot_thin 等名称可以被资源编译识别。

如果你以前把旧 PNG 放进同一资源配置，不能同时保留同名 `bot_thin.png` 和 `bot_thin.xml` 造成重复资源。本系列从基础版升级没有这些旧图片；若你在别的练习项目做迁移，先确认同名旧文件的用途，再只保留当前选择的版本。

### 3.5 两个备份规则 XML

| 网页源文件 | 目标路径 |
|---|---|
| [backup_rules.xml](../examples/02-enhanced/app/src/main/res/xml/backup_rules.xml) | `app/src/main/res/xml/backup_rules.xml` |
| [data_extraction_rules.xml](../examples/02-enhanced/app/src/main/res/xml/data_extraction_rules.xml) | `app/src/main/res/xml/data_extraction_rules.xml` |

1. 右键 `res/xml`。检查点：资源目录为 xml。
2. 选择 **New → XML Resource File**，或 **New → Android Resource File** 并选 XML 类型。检查点：创建窗口指向 xml 目录。
3. 输入目标文件名。检查点：与表格对应。
4. 点击 **OK**。检查点：文件生成。
5. 切到 **Code**。检查点：可编辑源码。
6. 完整替换为对应源文件。检查点：不要保留向导生成的另一个根元素。
7. 保存。检查点：两个文件都存在。

后面的 Manifest 引用了它们，因此不能复制了 Manifest 却漏掉这两份 XML。

## 4. 放入 14 个 Java 文件

### 4.1 所有文件的来源与目标

| 网页源文件 | 新项目目标路径 |
|---|---|
| [MainActivity.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/MainActivity.java) | `app/src/main/java/com/example/myapplication/MainActivity.java` |
| [ReportActivity.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ReportActivity.java) | `app/src/main/java/com/example/myapplication/ReportActivity.java` |
| [HistoryActivity.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/HistoryActivity.java) | `app/src/main/java/com/example/myapplication/HistoryActivity.java` |
| [LocaleHelper.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/LocaleHelper.java) | `app/src/main/java/com/example/myapplication/LocaleHelper.java` |
| [model/BmiCalculator.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/model/BmiCalculator.java) | `app/src/main/java/com/example/myapplication/model/BmiCalculator.java` |
| [storage/UserPreferencesRepository.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java) | `app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java` |
| [history/BmiRecord.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiRecord.java) | `app/src/main/java/com/example/myapplication/history/BmiRecord.java` |
| [history/BmiHistoryDbHelper.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java) | `app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java` |
| [history/BmiHistoryRepository.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiHistoryRepository.java) | `app/src/main/java/com/example/myapplication/history/BmiHistoryRepository.java` |
| [history/HistoryViewModel.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/HistoryViewModel.java) | `app/src/main/java/com/example/myapplication/history/HistoryViewModel.java` |
| [history/BmiTrendChartView.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java) | `app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java` |
| [viewmodel/MeasurementViewModel.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/viewmodel/MeasurementViewModel.java) | `app/src/main/java/com/example/myapplication/viewmodel/MeasurementViewModel.java` |
| [viewmodel/BmiViewModel.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/viewmodel/BmiViewModel.java) | `app/src/main/java/com/example/myapplication/viewmodel/BmiViewModel.java` |
| [ai/AiRepository.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ai/AiRepository.java) | `app/src/main/java/com/example/myapplication/ai/AiRepository.java` |

### 4.2 新增类的统一动作

对每一个不存在的类：

1. 右键该类所属的包。检查点：例如 BmiRecord 必须在 history 包。
2. 选择 **New → Java Class**。检查点：打开类创建窗口。
3. 输入表格中的类名，不输入 .java。检查点：大小写正确。
4. 选择 **Class**。检查点：不是 Interface。
5. 确认创建。检查点：生成同名 .java 文件。
6. 全选替换为对应网页源码。检查点：第一行 package 与目标包一致。
7. 保存。检查点：public class 名称与文件名匹配。

不要把网页的 `history/BmiRecord.java` 整段作为“类名称”输入；先选 history 包，再只输入 BmiRecord。

### 4.3 从基础版升级时要替换的类

MainActivity、ReportActivity、BmiCalculator 已存在。分别打开并整文件替换为 **增强版** 对应文件，不要把增强方法接在基础类的最后一个大括号后。

创建顺序建议：model → storage → history 的记录/数据库/repository/chart → ai → viewmodel → HistoryViewModel → LocaleHelper → 三个 Activity。尚未放齐时的暂时红线先不要逐条乱修，整组完成后再 Build。

## 5. 替换 Manifest

来源：[增强 AndroidManifest.xml](../examples/02-enhanced/app/src/main/AndroidManifest.xml)

目标：`app/src/main/AndroidManifest.xml`。

1. 打开目标 Manifest。检查点：属于 app/src/main。
2. 切到源码页。检查点：不是仅查看合并结果。
3. 全选替换为增强版源码。检查点：三个 Activity 均登记。
4. 保存。检查点：主题名为 Theme.BMI。
5. 核对 icon 和 roundIcon。检查点：都引用 drawable/icon_128。
6. 核对备份资源。检查点：引用的两份 xml 已在第 3.5 节放入。
7. 核对网络权限。检查点：INTERNET 位于 application 标签之外、manifest 之内。

SQLite 和 SharedPreferences 使用应用自己的存储，不需要为了它们申请外部存储权限。普通 INTERNET 权限也不需要弹出运行时权限对话框。

## 6. 完整构建检查

现在 app/src/main 应包含 **14 个 Java 文件、19 个 XML 文件**，其中 19 个 XML 包含 Manifest。由向导保留下来的其他未使用资源可以存在，但不能造成同名资源冲突。

1. 保存全部修改。检查点：所有目标文件放齐。
2. 如果第 1 节改过 Gradle 且尚未同步，先 Sync。检查点：同步成功。
3. 点击 Build 菜单的 Make/Assemble/Build 当前 app 配置。检查点：编译结束。
4. 若失败，读取第一条具体错误。检查点：知道错误来自资源、Java、Manifest 还是依赖。
5. 修复对应的一处。检查点：不同时乱改多套配置。
6. 再 Build。检查点：构建成功。
7. 选择 app 和 Pixel_6_API_33。检查点：运行目标正确。
8. 点击 Run。检查点：出现带“查看历史”按钮的输入页面。

### 常见缺项

| 错误 | 先检查 |
|---|---|
| Theme.MaterialComponents 不存在 | Material 依赖及同步 |
| ConstraintLayout 类不存在 | ConstraintLayout 依赖 |
| ViewModelProvider / LiveData 找不到 | Lifecycle 依赖 |
| BmiTrendChartView inflate 失败 | history 包、XML 完整类名、构造方法 |
| R.drawable.bot_fit 不存在 | 四份 drawable XML |
| @xml/data_extraction_rules 不存在 | res/xml 中两个文件 |
| 夜间模式找不到颜色 | colors.xml 与 values-night/themes.xml |
| 菜单没出现 | Theme.BMI 是否带 ActionBar、Main 是否加载 options_menu |
| Report 相关 ID 找不到 | 是否保留了基础布局却换了增强 Report |
| 主页面找不到 viewHistoryBtn | 是否遗漏增强 activity_main |

[完整按钮与排错步骤](05-android-studio-buttons.md)

## 7. 逐项验收：每次只观察一个功能

### 7.1 基本计算和历史保存

1. 输入年龄 21。检查点：实际文字是 21。
2. 选择 Male/男。检查点：选择第一项。
3. 输入身高 175。检查点：单位为 cm。
4. 输入体重 68。检查点：单位为 kg。
5. 点击查看报告。检查点：保存任务期间相关输入和按钮暂时不可重复操作。
6. 等待报告出现。检查点：BMI 显示约 22.20。
7. 点击报告中的 **View BMI History / 查看 BMI 历史**。检查点：进入历史页。
8. 查看今天一行。检查点：今天的记录为约 22.20。

同一天重新提交会更新同一行，下一节专门验证。只有成功提交才进入报告；数据库异常会通过错误状态提示，不把保存失败伪装成成功。

### 7.2 中英文菜单

1. 返回输入页。检查点：当前页面有年龄、身高、体重控件。
2. 点击顶部右侧的菜单入口。检查点：出现 English、Chinese/中文、About。
3. 选择中文。检查点：页面重新创建，标签和按钮显示中文。
4. 再打开菜单。检查点：当前菜单文字与中文资源对应。
5. 选择 English。检查点：恢复英文。
6. 重新打开 App。检查点：语言选择按保存值恢复。

菜单实际 ID：

| 菜单行为 | ID |
|---|---|
| English | `menu_english` |
| 中文 | `menu_chinese` |
| About | `menu_about` |

语言菜单在 **MainActivity** 中实现。报告页的长按菜单是另一种菜单，不要在报告页面寻找同一套语言选项。

### 7.3 长按 BMI：复制与分享界面

1. 计算并进入报告页。检查点：BMI TextView 已有结果。
2. 在 BMI 数值文字上长按。检查点：出现上下文菜单。
3. 选择复制。检查点：显示已复制提示。
4. 在自己 App 的可输入位置或考前测试文本框尝试粘贴。检查点：内容包含 BMI 文字。

分享项会打开系统选择器。考前可观察其出现并取消，无须真正向别人发送内容。考试遵守禁止外部协助的规则。

### 7.4 横屏与恢复

1. 在输入页填入 21、175、68。检查点：当前输入完整。
2. 点击模拟器工具栏的旋转按钮。检查点：设备方向改变。
3. 若系统出现旋转确认图标，点击该图标。检查点：App 实际切到横屏。
4. 检查年龄、性别、身高和体重。检查点：旋转后仍与当前输入一致。
5. 点击计算进入报告。检查点：横屏报告布局可用。
6. 旋回竖屏。检查点：报告结果一致，控件没有 NullPointerException。
7. 打开历史。检查点：旋转没有额外插入一条历史。

这里同时涉及替代布局、状态恢复和 ViewModel，不是仅画了一个横屏 XML 就自动完成全部要求。

### 7.5 SharedPreferences：真正新开一轮后读资料

1. 在输入页改年龄、性别和身高。检查点：使用一组容易记住的新值。
2. 填入合法体重并提交。检查点：成功进入报告。
3. 在设备设置中结束该 App，或用合适的调试方式停止进程。检查点：不是只把 App 切到后台。
4. 重新从启动入口打开 App。检查点：新创建的输入页面读取已保存资料。
5. 检查年龄、性别、身高。检查点：与上次成功提交一致。

当前长期资料只保存三项：**年龄、性别、身高**。体重不属于该 preferences 资料。若只是返回或旋转，体重仍可能因页面状态保留；这不等于它已写入 SharedPreferences。不要用清除应用数据或卸载来检验“重开后保存”，那会改变存储前提。

### 7.6 同一天更新

1. 记录历史页面中今天的 BMI 和总记录数。检查点：有一个基准。
2. 返回输入页。检查点：可以编辑体重。
3. 将体重改为 80，身高仍为 175。检查点：新输入与原输入不同。
4. 再次提交。检查点：报告约为 26.12。
5. 打开历史。检查点：今天的值更新为约 26.12，总记录数不因同日提交增加。

这是本例日期主键的结果，不适合直接用来实现“一天多笔消费”。迁移到新题目时看第 04 篇。

### 7.7 插入演示记录并看图

1. 打开历史页。检查点：看到插入演示数据按钮。
2. 点击 **Insert sample data for preview / 插入演示数据**。检查点：后台插入并刷新列表。
3. 查看提示中的新增数量。检查点：如果相应日期此前都不存在，新增 5 条。
4. 查看列表。检查点：演示条目带 DEMO 标记。
5. 查看图表。检查点：多个日期形成折线。
6. 再次点击同一按钮。检查点：已有日期不被覆盖；同一日期集合通常新增 0 条。

演示数据位置是距今 27、20、13、6、1 天，对应 BMI 24.8、24.1、23.5、22.9、22.4。如果那些日期已有真实数据，新增数量可以少于 5，这属于预期行为。不要把 DEMO 当成用户真实测量。

### 7.8 空历史与一个点

全新安装身份、没有成功提交的数据库可能是空的。历史页应该显示空记录提示，而不是因为没有数据崩溃。

只有今天一条记录时，图上只有一个点，没有可连接的第二个点。这不是折线图坏了。

## 8. 从一次提交读懂 MVVM 与保存流程

打开以下文件按顺序读：

[MainActivity](../examples/02-enhanced/app/src/main/java/com/example/myapplication/MainActivity.java) → [MeasurementViewModel](../examples/02-enhanced/app/src/main/java/com/example/myapplication/viewmodel/MeasurementViewModel.java) → [BmiHistoryRepository](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiHistoryRepository.java) / [UserPreferencesRepository](../examples/02-enhanced/app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java)。

~~~mermaid
flowchart TD
    A["Main 收集并校验输入"] --> B["MeasurementViewModel.save"]
    B --> C["后台保存数据库与资料"]
    C --> D{"保存结果"}
    D -->|成功| E["SUCCESS 状态"]
    D -->|失败| F["ERROR 状态"]
    E --> G["Main 消费事件并打开 Report"]
    F --> H["Main 显示错误"]
~~~

### 8.1 每一层做什么

| 文件/层 | 本示例职责 |
|---|---|
| MainActivity | 读取控件、处理点击、观察提交状态、导航 |
| MeasurementViewModel | 管理一次明确提交，避免保存过程重复提交 |
| BmiCalculator | 计算和课程分类 |
| BmiHistoryRepository | 提供保存当天、读取最近 30 日等数据操作 |
| BmiHistoryDbHelper | 定义表、执行 SQLite 插入和查询 |
| UserPreferencesRepository | 读写少量个人资料 |
| ReportActivity | 观察报告状态并显示 |
| BmiViewModel | 提供报告计算与独立的 HTTP 状态 |
| HistoryViewModel | 后台读取历史，发布列表与错误状态 |
| HistoryActivity | 显示记录数、列表、图表、演示标记 |

### 8.2 为什么有 markHandled()

当保存成功后，Main 看到 SUCCESS，先调用 `markHandled()` 再导航。这样后续重新观察状态时不会把旧成功事件当成新的“再打开一次报告”。

同理，Report 的 `showResult()` 只是更新文字和图标；没有数据库保存调用。**显示可能发生很多次，用户提交是一个明确动作。**

### 8.3 ViewModel 不等于数据库

ViewModel 可帮助状态跨越 Activity 的配置变化；它不是永久存储。进程结束后要恢复长期资料，仍需 SharedPreferences/SQLite 等持久化机制。当前输入的旋转恢复还使用 Main 的 `onSaveInstanceState`。

这一例便于学习课程的 MVVM 数据流。MVP、MVI 原始参考仍在：

- [旧架构说明](../ULTIMATE/EXAM_REFERENCE/13_MVP_MVVM_MVI架构.md)
- [MVP 文件目录](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVP/)
- [MVVM 文件目录](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVVM/)
- [MVI 文件目录](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/)
- [共享资源目录](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/shared_resources/)

这些旧模板多数使用 com.example.bmi。用来理解对应路线时，不要将三个同名 Activity 同时放进当前工程。

## 9. 两种持久存储，逐字段读懂

### 9.1 SharedPreferences 的准确键

[UserPreferencesRepository.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java)

| 文件名/键 | 类型 | 用途 |
|---|---|---|
| preferences 文件 `bmi_user_profile` | 键值集合 | 个人资料 |
| `age` | int | 年龄 |
| `gender` | String | Male/Female |
| `height_cm` | float | 记住的身高 |
| preferences 文件 `bmi_settings` | 键值集合 | 语言设置 |
| `language` | String | en/zh |

身高在计算和 Intent 中使用 double，保存资料时转换成 float。这是这份示例的实现细节；读回时必须按同样类型读取。修改保存类型时不要只改一端。

保存入口在 MeasurementViewModel；读取入口在 Main 的新建页面分支。语言保存和 Context 包装在 [LocaleHelper.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/LocaleHelper.java)。

### 9.2 SQLite 的准确结构

[BmiHistoryDbHelper.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java)

数据库：`bmi_history.db`；版本：`1`；表：`bmi_records`。

| 列名 | SQLite 类型 | 意义 |
|---|---|---|
| record_date | TEXT PRIMARY KEY | yyyy-MM-dd，每天唯一 |
| bmi | REAL | 当天 BMI |
| age | INTEGER | 本次年龄 |
| gender | TEXT | Male/Female |
| height_cm | REAL | 本次身高 |
| weight_kg | REAL | 本次体重 |
| is_demo | INTEGER | 0 为真实提交，1 为演示记录 |

`saveTodayRecord(...)` 使用 `CONFLICT_REPLACE`，因此同一日期被替换。`insertDemoRecords()` 使用 `CONFLICT_IGNORE`，因此已有日期不覆盖。

`getRecordsSince(startDate)` 查询起始日期到今天，按日期升序排列。Repository 的 `getLast30Days()` 把起点设为距今 29 天，所以包含今天共 30 个日历日。**不是“当前自然月”。**

当前示例不提供任意日期编辑、删除记录、多用户隔离和按类别筛选。这些是第 04 篇的扩展方向，需要新增相应方法和界面。

### 9.3 不要只改 CREATE TABLE 就以为数据库已经变了

已经创建的数据库不会因 Java 中一行建表字符串改变而自动重建。新增字段要考虑数据库版本和迁移。当前 `onUpgrade` 是初始结构的占位实现，尚未提供你的新题目迁移逻辑。

新建练习数据库可以从新安装身份开始验证；保留已有数据的题目必须写迁移，不能用删表当作通用升级方案。

## 10. 折线图的数据到底来自哪里

阅读链：

[HistoryViewModel](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/HistoryViewModel.java) → [HistoryActivity](../examples/02-enhanced/app/src/main/java/com/example/myapplication/HistoryActivity.java) → [BmiTrendChartView](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java)。

1. HistoryViewModel 在后台从 Repository 读取记录。
2. LiveData 发布记录列表。
3. HistoryActivity 调用 `chartView.setRecords(records)`。
4. 自定义 View 保存数据并调用 `invalidate()`。
5. Android 触发绘制，`onDraw(Canvas)` 将数据映射成坐标。

这里没有依赖第三方图表库。X 轴按日期经过的天数布置，Y 轴按 BMI 数值映射。相隔一天和相隔十天的点，不会被强行画成相同水平距离。

Android 画布的 Y 轴向下增大，所以把较大数值画得更高时，通常从底部位置减去缩放后的高度。阅读时重点看日期到 X、BMI 到 Y 的两条映射，不必第一遍背下所有 Paint 设置。

## 11. A4 HTTP/LLM 部分：作为考前课程代码阅读

源文件：

- [AiRepository.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ai/AiRepository.java)
- [BmiViewModel.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/viewmodel/BmiViewModel.java)
- [ReportActivity.java](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ReportActivity.java)
- [旧 HTTP/JSON/线程讲义](../ULTIMATE/EXAM_REFERENCE/17_HTTP_API_JSON_线程.md)

**普通 BMI 报告和历史功能不需要输入 API key。** 默认显示本地计算与分类，以及尚未请求的初始提示。只有主动按 AI 建议按钮、在对话框提供 key 后，才会调用远端接口。

考前阅读时追踪四种状态：

| 状态 | 意义 | 界面 |
|---|---|---|
| IDLE | 尚未请求 | 初始说明 |
| LOADING | 网络请求进行中 | 等待提示，避免重复点击 |
| SUCCESS | 成功解析真实返回 | 显示返回内容 |
| ERROR | 网络、HTTP 或响应解析失败 | 显示错误 |

代码把网络工作放在 Executor 中，将回调送回主线程再更新 LiveData。请求包含 JSON、请求头、超时设置和响应解析。断网产生真实错误，不会把本地分类包装成“AI 请求成功”。

示例保留了课程使用的远端配置；服务可用性、账号权限与实际响应需要真实环境单独验证。学习 HTTP 的状态处理不要求现在购买服务或提供密钥。不要把 key 写入源码或上传到 GitHub。考试不使用这项 AI 功能。

## 12. 不覆盖环境时，怎样查完整配置文件

以下是完整示例工程的配置索引，供你阅读对照。**New Project 会生成你自己工程的配置与 wrapper；本篇没有要求从 GitHub 下载它们。**

| 网页文件 | 用途 |
|---|---|
| [根 build.gradle](../examples/02-enhanced/build.gradle) | Android 插件版本 |
| [settings.gradle](../examples/02-enhanced/settings.gradle) | 仓库和模块 |
| [app/build.gradle](../examples/02-enhanced/app/build.gradle) | SDK、身份、依赖 |
| [gradle.properties](../examples/02-enhanced/gradle.properties) | Gradle/AndroidX 配置 |
| [wrapper properties](../examples/02-enhanced/gradle/wrapper/gradle-wrapper.properties) | Gradle 分发版本 |
| [gradlew.bat](../examples/02-enhanced/gradlew.bat) | Windows wrapper 启动脚本 |
| [gradlew](../examples/02-enhanced/gradlew) | 类 Unix wrapper 启动脚本 |
| [proguard-rules.pro](../examples/02-enhanced/app/proguard-rules.pro) | 混淆规则文件 |
| [COPY_MAP.tsv](../examples/02-enhanced/COPY_MAP.tsv) | 示例全部文件与目标路径表 |

示例工程自身 applicationId 是 `com.example.myapplication.storage`；它与 Java namespace 不同。你按本文把源码放进当前 MyApplication 时，可以保留自己的 applicationId。两种情况下日志筛选、数据归属和设备上的安装身份，以实际 app 模块配置为准。

## 13. 本篇验收与下一步

- [ ] 全部增强文件在正确位置，包名和自定义 View 名一致。
- [ ] BMI 仍能正确计算，并处理空值和 0。
- [ ] 输入页可以切中英文。
- [ ] 报告的 BMI 长按菜单有效。
- [ ] 横竖屏切换保持当前输入和报告。
- [ ] 成功提交后，重新打开能读取年龄、性别、身高。
- [ ] 同一天再次提交更新记录，而非新增多条。
- [ ] 最近 30 日的查询范围能解释清楚。
- [ ] 演示记录有 DEMO 标记，重复插入不覆盖已有日期。
- [ ] 我知道 ViewModel、SharedPreferences、SQLite 分别解决什么问题。
- [ ] 我知道这是配套源代码和学习步骤，仍需在自己的 Android Studio 中实际 Build/Run 验收。

下一步用[第 04 篇](04-modify-for-new-questions.md)把这些模块改成成绩、购物、记账、温度、多用户、多日期、CRUD 和统计题。

## 官方资料

- [添加资源文件与目录](https://developer.android.com/studio/write/add-resources)
- [替代资源与限定符](https://developer.android.com/guide/topics/resources/providing-resources)
- [本地化](https://developer.android.com/guide/topics/resources/localization)
- [菜单](https://developer.android.com/develop/ui/views/components/menus)
- [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [LiveData](https://developer.android.com/topic/libraries/architecture/livedata)
- [SharedPreferences](https://developer.android.com/training/data-storage/shared-preferences)
- [SQLite](https://developer.android.com/training/data-storage/sqlite)
- [自定义 View 绘制](https://developer.android.com/develop/ui/views/layout/custom-views/custom-drawing)
- [网络线程、权限与请求](https://developer.android.com/develop/connectivity/network-ops/connecting)

