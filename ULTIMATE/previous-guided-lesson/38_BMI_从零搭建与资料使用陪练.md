# 38｜从零搭建 BMI：资料使用、代码理解与变式训练

这份讲义配合 `A5_Exam_Kit_ULTIMATE.zip` 使用。下载后可以放进原工程的 `EXAM_REFERENCE` 文件夹，与 `CODE_INDEX.md` 放在同一层；这样下面的相对链接能直接打开原资料。它是学习讲义，原有完整 Java/XML 代码仍放在 `templates` 中。

## 0. 怎样判断自己真的学会了

我们的目标是：能从 Android Studio 的 New Project 开始，找到题目需要的模块，说明每个文件的作用，完成修改、构建、运行，并用输入样例验证结果。

每学一个功能，都完成四件事：

1. **找得到**：指出说明文档、完整代码、代码在新项目中的目标路径。
2. **说得清**：说明什么时候执行、输入是什么、输出是什么。
3. **改得动**：自行改变一个显示、规则或字段，观察结果。
4. **重做得出**：关闭聊天，只查许可资料，从空项目重建。

一遍运行成功还不能证明全部掌握。后面的练习会逐步减少提示，也会换一个计算题或存储题让你迁移。

## 1. 先分清资料、工程、APK

| 你看到的东西 | 作用 | 怎样使用 |
|---|---|---|
| `EXAM_REFERENCE/*.md` | 操作说明、概念和排错 | 阅读、搜索 |
| `EXAM_REFERENCE/templates/` | 可参考和复制的源码 | 按 CODE_INDEX 放进新工程，再按题目修改 |
| A5 工程的 `app/src/main/` | A5 实际应用源码 | 对照完整功能如何连接 |
| `BMI-Storage-MVVM.apk` | 已构建的安装包 | 安装演示；不能代替从零编写源代码 |

把 Java 文件放在 `EXAM_REFERENCE/templates` 里，并不会使它成为新 App 的业务代码。新工程通常编译 `app/src/main/java` 和 `app/src/main/res` 下的对应内容。

### 1.1 打开资料

在 VS Code 点击 **File → Open Folder**，选择解压后的 `BMI-Storage-MVVM/EXAM_REFERENCE`。

| 操作 | Windows 默认快捷键 |
|---|---|
| 找文件 | `Ctrl + P`，输入文件名中的关键词 |
| 预览当前 Markdown | `Ctrl + Shift + V` |
| 搜索当前文件 | `Ctrl + F` |
| 搜索整个资料文件夹 | `Ctrl + Shift + F` |

VS Code 内置 Markdown 预览；源码中的 Java/XML 直接用文本编辑界面查看、复制即可。[VS Code 官方说明](https://code.visualstudio.com/docs/languages/markdown)

### 1.2 先认识这些入口

| 问题 | 打开文件 |
|---|---|
| 题目要求对应哪个模块？ | [00_终极考试导航_题目一看就知道.md](00_终极考试导航_题目一看就知道.md) |
| 完整代码在哪里，复制到哪里？ | [CODE_INDEX.md](CODE_INDEX.md) |
| 如何从零新建？ | [02_从零新建Java_XML项目.md](02_从零新建Java_XML项目.md) |
| Sync、Build、Run 怎样区分？ | [04_Gradle_Sync_Build_Run_APK.md](04_Gradle_Sync_Build_Run_APK.md) |
| 报错怎么办？ | [20_常见错误排查.md](20_常见错误排查.md) |
| 复制之后检查什么？ | [34_复制模板后的适配检查表.md](34_复制模板后的适配检查表.md) |
| 从哪里看完整 A5 的实际源码？ | [A5_SOURCE_MAP.md](../A5_SOURCE_MAP.md)，它在工程根目录 |

例：看到“remember height”，先在导航定位 SharedPreferences，读第 14 篇，再到 CODE_INDEX 找 `UserPreferencesRepository.java` 的目标位置。模板只解决其中一个模块，仍需要在页面中接上保存与读取。

## 2. 学习路线与验收

| 阶段 | 要完成什么 | 用哪些资料 | 怎样验收 |
|---|---|---|---|
| 1 | 新建 Java/XML 工程、运行默认界面 | 02、03、04、05 | 从 New Project 开始，模拟器出现新 App |
| 2 | 输入、校验、BMI 计算、报告跳转 | 07、08、09；`templates/01_basic_bmi` | 175 cm、68 kg 得到约 22.20；无效输入不崩溃 |
| 3 | 自己修改字段、文字和计算规则 | 07、08、09、34 | 能提前指出要修改哪些文件 |
| 4 | 中英文、菜单、横竖屏、状态恢复 | 06、10、11、12 | 两种语言和方向都可用，旋转后的数据符合题目要求 |
| 5 | 理解并实现一种架构，再对照其他架构 | 13、16；`templates/02_architecture` | 能追踪一次点击怎样到达计算和显示 |
| 6 | SharedPreferences 自动填充 | 14；A5 实际源码 | 修改年龄/身高/性别，退出并重新打开后仍能填入 |
| 7 | SQLite 历史、查询、折线图 | 15、18、32；A5 实际源码 | 同日更新规则正确，历史可重新读取，图表来自查询结果 |
| 8 | 网络状态、错误处理、综合变式、离线交付 | 17、20、21、24、29、31、33、35、36 | 从新工程做不同题型，离线构建 APK 并实际运行 |

Service、Receiver、Fragment、权限和列表扩展按题目加入，参考 19、27、28。它们不是第一轮基础 BMI 的前置条件。

## 3. 第一轮：从 New Project 到默认页面

### 3.1 创建独立练习工程

当前在 Android Studio 内：**File → New → New Project**。

如果在欢迎页：**New Project**。

依次选择 **Phone and Tablet → Empty Views Activity → Next**。本练习使用 Java/XML，向导应能选择 Java，并生成 `MainActivity.java` 和 `res/layout/activity_main.xml`。不要通过改扩展名把 Compose/Kotlin 模板变成 Java/XML。

| 参数 | 本轮填写 |
|---|---|
| Name | `BMIPractice01` |
| Package name | `com.example.bmi` |
| Save location | `D:\AndroidProjects\BMIPractice01` |
| Language | `Java` |
| Minimum SDK | 本轮练习选 `API 24`；实际考试以题目要求为准 |
| Build configuration language | 保留向导可用的选择；Groovy 和 Kotlin DSL 都可以 |

点击 **Finish**，等待同步完成。

API 24 是本轮练习选择，不是对考试最低版本的推断。基础模板用了 `Double.isFinite`，其 Android 原生 API 从 24 提供；旧系统是否可用还涉及具体构建工具的兼容转换，不能仅看方法名就断言旧 A5 必然有问题。本轮先用 API 33 模拟器完成基础流程。[Android Double 文档](https://developer.android.com/reference/java/lang/Double#isFinite(double))

**Java 是应用代码的语言；`.gradle.kts` 是构建文件的格式，两者可以同时出现。**

### 3.2 设置独立的安装身份

在左侧文件树切到 **Project**，打开：

`D:\AndroidProjects\BMIPractice01\app\build.gradle`

或：

`D:\AndroidProjects\BMIPractice01\app\build.gradle.kts`

找到 `defaultConfig` 里面的 `applicationId`，只修改这一行：

Groovy `.gradle`：

```groovy
applicationId "com.example.bmi.practice01"
```

Kotlin DSL `.gradle.kts`：

```kotlin
applicationId = "com.example.bmi.practice01"
```

`namespace` 保持 `com.example.bmi`。这样课堂模板的 Java 包名和 R 资源引用仍能匹配，练习 App 在设备上有单独身份。[Android 官方说明](https://developer.android.com/build/configure-app-module)

保留新建工程已经能工作的插件、Gradle、SDK 和依赖配置。资料的 `00_gradle` 反映旧作业的一组配置；不要把旧构建文件无条件覆盖到新版向导生成的工程。

### 3.3 Sync、Build、Run

| 动作 | 意义 | 本轮怎样做 |
|---|---|---|
| Sync | 重新读取构建配置和依赖 | 修改 applicationId 后点上方 **Sync Now**；没有提示时找 **File → Sync Project with Gradle Files** |
| Build | 编译源码、资源和相关配置 | 旧版 **Build → Make Project**；新版可能是 **Assemble Project** 或 **Build 'app' Run Configuration** |
| Run | 构建、安装并启动当前 App | 运行配置选 `app`，设备选 API 33 模拟器，点绿色三角形，或 **Run → Run 'app'** |

新版 Studio 已将 Make Project 改名为 Assemble Project，并调整了部分其他 Build 菜单名称。不要因为名字与旧资料不同就反复重装软件。[官方菜单变更说明](https://developer.android.com/studio/releases/past-releases/as-meerkat-release-notes)

**检查点 A：默认页面已经出现在模拟器中。** 做到这一步，再加入 BMI 源码。如果默认项目都失败，先解决环境或同步错误，暂不叠加业务代码。

## 4. 把完整基础 BMI 模板放进新工程

### 4.1 两个根目录

下面“来源”都相对于：

`BMI-Storage-MVVM\EXAM_REFERENCE\templates\01_basic_bmi\`

下面“目标”都相对于：

`D:\AndroidProjects\BMIPractice01\`

### 4.2 完整文件清单

| 来源文件 | 新工程目标路径 | 用途 |
|---|---|---|
| `MainActivity.java` | `app/src/main/java/com/example/bmi/MainActivity.java` | 读取和检查输入、打开报告页 |
| `ReportActivity.java` | `app/src/main/java/com/example/bmi/ReportActivity.java` | 接收数据、调用计算、显示报告 |
| `BmiCalculator.java` | `app/src/main/java/com/example/bmi/model/BmiCalculator.java` | 计算、分类 |
| `activity_main.xml` | `app/src/main/res/layout/activity_main.xml` | 输入页面 |
| `activity_report.xml` | `app/src/main/res/layout/activity_report.xml` | 报告页面 |
| `strings.xml` | `app/src/main/res/values/strings.xml` | 默认英文文字 |
| `strings_zh-rCN.xml` | `app/src/main/res/values-zh-rCN/strings.xml` | 简体中文文字；按本教程改成目标名称 |
| `AndroidManifest.xml` | `app/src/main/AndroidManifest.xml` | 主题、入口和报告页面注册 |
| `drawable/bot_thin.png` | `app/src/main/res/drawable/bot_thin.png` | 报告图片 |
| `drawable/bot_fit.png` | `app/src/main/res/drawable/bot_fit.png` | 报告图片 |
| `drawable/bot_fat.png` | `app/src/main/res/drawable/bot_fat.png` | 报告图片 |

文件的作用与来源可再查 [CODE_INDEX.md](CODE_INDEX.md)。`icon_128.png` 不被这套基础报告代码直接引用。

**不要把 `A2_original_MainActivity.java`、`A2_original_ReportActivity.java` 放进新工程。** 它们是历史对照，内部类名仍是 MainActivity / ReportActivity，且传值方案与本轮模板不同。

### 4.3 具体怎样创建文件

已有文件：双击打开，XML 切到 **Code** 或 **Split** 的代码区域；用对应模板完整替换文件内容。

新增 `ReportActivity.java`：右键 `com.example.bmi` 包，**New → Java Class**，名称输入 `ReportActivity`，再完整替换内容。本轮按清单复制 Manifest 来登记它。

新增计算器：右键 `com.example.bmi`，**New → Package**，建 `model`；在 `model` 上右键，**New → Java Class → BmiCalculator**。

新增布局：右键 `res/layout`，**New → Layout Resource File**，名称 `activity_report`，再粘贴完整 XML。

新增中文目录：右键 `res`，创建 Values 类型资源目录，加入语言/区域限定符；目标真实路径应为 `res/values-zh-rCN`。如果菜单中找不到资源目录操作，可以在 Windows 文件资源管理器中进入新项目的 `app\src\main\res`，新建 `values-zh-rCN` 文件夹，再放入 `strings.xml`。检查没有形成 `strings.xml.txt`。

图片：用文件复制方式把三张 PNG 放进目标 `drawable`，不是把图片名称当作文字粘贴进 Java。

**一组相互依赖的文件放齐后再 Build。** 只放了 MainActivity、还没有 ReportActivity 时，IDE 暂时报红并不代表这套步骤已经失败。整组放齐后仍报错，再按第一条有效错误定位。

## 5. 用一次点击读懂代码

打开资料中的 [MainActivity.java](templates/01_basic_bmi/MainActivity.java)、[ReportActivity.java](templates/01_basic_bmi/ReportActivity.java)、[BmiCalculator.java](templates/01_basic_bmi/BmiCalculator.java)，对照以下顺序阅读。

```mermaid
flowchart TD
    A["Main：点击计算"] --> B["读取文本并转为数值"]
    B --> C{"输入有效？"}
    C -->|否| D["显示提示，结束本次提交"]
    C -->|是| E["Intent 携带数据到 Report"]
    E --> F["Report 调用 BmiCalculator"]
    F --> G["显示 BMI、分类和图片"]
```

### 5.1 页面建立时做什么

```java
setContentView(R.layout.activity_main);
```

这句加载 `res/layout/activity_main.xml`。`onCreate()` 是页面创建时由 Android 调用的方法；进入该页面和后来点击按钮是不同的事件。

```java
heightET = findViewById(R.id.heightET);
```

它查找当前页面中 ID 为 `heightET` 的控件，把它交给 Java 变量 `heightET`。XML 对应：

```xml
android:id="@+id/heightET"
```

ID、变量名、显示文字是三件事。变量名可以不同，但 `R.id.heightET` 必须对应当前布局内正确类型的控件。`findViewById` 放在 `setContentView` 之后。[Android 布局说明](https://developer.android.com/develop/ui/views/layout/declaring-layout)

### 5.2 点击后执行什么

```java
reportBtn.setOnClickListener(v -> submit());
```

这是注册点击处理逻辑。页面建立时先设置规则；用户后来点按钮，才执行 `submit()`。

### 5.3 输入为什么先是 String

```java
String heightText = heightET.getText().toString().trim();
```

读取输入框得到文字，再去掉首尾空格。

```java
height = Double.parseDouble(heightText);
```

这是把 `"175"` 转为可计算的 `175.0`。年龄用 `int`，身高和体重用 `double`；性别内部值用 `String`。

`try/catch` 负责捕捉转换失败。`if` 负责检查空值、范围和数值是否有效。失败之后的 `return` 结束这一次 `submit()`，避免继续跳转。

`android:hint="175"` 是浅色提示，并没有帮你实际填入 175。不输入而直接点按钮，仍然属于空输入。

### 5.4 输入、单位和传值对应关系

| 数据 | Main 中变量类型 | Intent key | Report 读取方式 | 单位/取值 |
|---|---|---|---|---|
| 年龄 | `int` | `"age"` | `getInt` | 年 |
| 性别 | `String` | `"gender"` | `getString` | 内部 `Male` / `Female` |
| 身高 | `double` | `"height"` | `getDouble` | 厘米 |
| 体重 | `double` | `"weight"` | `getDouble` | 公斤 |

发送：

```java
intent.putExtra("height", height);
```

接收：

```java
double height = data.getDouble("height", 0);
```

这套代码的 key 与类型必须配套。不能一边传字符串、一边按 double 读取。A2_original 使用 String extras，正是不能随意混搭的原因。

性别显示文字可以是“男/女”，而内部值固定成 `Male/Female`；这避免算法依赖当前界面语言。

### 5.5 计算在哪里发生

Report 调用：

```java
BmiCalculator.Result result =
        calculator.calculate(age, "Male".equals(gender), height, weight);
```

计算器中：

```java
double heightM = heightCm / 100.0;
double bmi = weightKg / (heightM * heightM);
```

输入与传值阶段保持厘米，计算器里转换成米。不要提前在 Main 再除以 100。

`Result` 是一组返回结果，包含 BMI 数字、分类，以及提醒标志。Report 再依据这些结果选择图片、文字与格式。

年龄和性别不出现在 BMI 算式中，但本材料的儿童分类表会使用它们。分类数值来自这份作业代码；实际考试按题目给定的表格和边界实现。

### 5.6 显示在哪里发生

Report 中：

```java
new DecimalFormat("0.00").format(result.bmi)
```

把结果格式化成两位小数。随后通过 `setText` 显示到 TextView。改变显示精度时应先修改格式，不要提前改变计算过程中的精度。

在 `BmiCalculator.java` 中找 `if (age > 18)`，可以看到模板的成人分支；`switch (result.category)` 则位于 Report，负责把分类映射成 UI。

## 6. 实际运行与验收

保存全部文件。这一轮如果只改 Java/XML 和图片，通常无需再手动 Sync；点击 Build 或直接 Run。

| 用例 | 输入或动作 | 预期 |
|---|---|---|
| 正常输入 | 年龄 21、男、175 cm、68 kg | BMI 约 `22.20`；按本模板分类为正常 |
| 改变体重 | 同样数据，体重改 80 kg | BMI 约 `26.12`，结果随输入变化 |
| 空输入 | 留空身高 | 提示信息，不进入报告 |
| 零值 | 身高 0 | 范围错误，不参与除法 |
| 年龄越界 | 年龄 5 或 121 | 按当前模板规则提示错误 |
| 小数输入 | 身高 170.5、体重 65.5 | 正常解析与计算 |
| 返回 | 从报告按系统返回 | 回到输入页面 |
| 同组源码验证 | Main、Report、Model 都来自本轮基础目录 | 无 String/double 混搭 |

正常输入算例：`68 / (1.75 * 1.75) = 22.2040816…`，显示两位小数为 22.20。

如果当前系统语言使用其他小数分隔符，格式化结果可能按语言显示对应分隔符；测试首先核对数值含义。

**检查点 B：基础双页面 BMI 能运行，并通过正常输入、空输入和零值验证。**

### 6.1 马上做三项独立修改

1. 把默认英文按钮文字从 `Calculate BMI` 改为 `View Report`。先想应改 Java 还是 strings，再操作。
2. 把结果显示改成一位小数，再改回来。先定位 `DecimalFormat`。
3. 在纸上写出“增加姓名输入，并在报告显示”要经过哪些环节：布局控件、绑定、读取、传值、接收、显示。暂时先画清数据去向，再动手实现。

参考判断：第一项改默认 `strings.xml` 的 `bmi_btn`；第二项改 Report 的格式串；第三项需要两页共同配合，不能只新增一个 EditText。

## 7. 怎样逐层接上完整 BMI

以下阶段逐个完成，每个阶段都用独立样例验收。

### 7.1 多语言、菜单、横屏

读 10、11、12。练习先完成“中文/英文资源同名”，再接语言切换动作。仅添加中文资源并不会自动生成语言菜单。

横屏布局放 `res/layout-land`，文件名仍为 `activity_main.xml` 等，Java 引用的控件 ID 保持一致。单独检查旋转前输入、报告结果、返回行为。

基础模板的主题是 `Theme.AppCompat.Light.NoActionBar`。后续需要右上角菜单入口时，必须配合 ActionBar 或 Toolbar；不能只放一个 menu XML 就期待三点图标自动出现。

若采用架构模板，使用 `02_architecture` 中所选架构及其 `shared_resources` 配套资源，先检查传值和资源名，再迁移。不要把不同版本的整份 strings.xml 互相覆盖。

### 7.2 架构

| 架构 | 阅读时追踪的数据路线 |
|---|---|
| MVP | Activity 收输入 → Presenter 调 Model → Presenter 回调 View → Activity 显示 |
| MVVM | Activity 发起操作 → ViewModel 调业务/Repository → LiveData 更新 → Activity 观察并显示 |
| MVI | View 发出 Intent/Action → Store 更新 State → View 按 State 显示 |

先熟练一种，再读其他两种。架构并不要求界面外观改变，也不等于新建几个空类；你应该能说清每个方法的职责。

### 7.3 SharedPreferences

从 [14_SharedPreferences.md](14_SharedPreferences.md) 与 A5 的 `storage/UserPreferencesRepository.java` 开始，查清保存时机、key、类型和读取默认值。

验收：保存年龄、身高、性别，结束应用后重新打开并检查自动填充。旋转后的临时状态与跨启动的长期保存分别验证；卸载或清除应用数据会改变测试前提。

### 7.4 SQLite 和趋势

阅读顺序：`BmiRecord` → `BmiHistoryDbHelper` → `BmiHistoryRepository` → `HistoryViewModel` → `HistoryActivity` → `BmiTrendChartView`。

依次回答：一行有什么字段？什么情况下插入？同一天如何处理？按什么日期范围查？查询如何排序？图上每个点对应哪条数据？

验收至少包括：空数据库、同日第二次结果、不同日期、重开后读取、一个月四个以上点。示例数据要与实际计算记录区分。

读到“一个月”，先确认题意是某个自然月还是最近 30 天；自然月查询通常按“月初（含）到下月月初（不含）”定义。图上若要求真实时间间距，就让 X 坐标反映日期距离，不能把相隔 1 天和 10 天画成相同距离而不说明。

### 7.5 网络与离线

第 17 篇重点是请求数据、JSON、后台执行、成功/失败状态、主线程更新 UI。离线可以用明确标注的模拟结果练习加载与错误界面；真实远程 API 仍需要网络，模拟成功不代表实际服务调用成功。

## 8. 比 BMI 更难的题怎样拆

拿到题目，先写这六行：

1. 输入：哪些字段、各是什么类型、有什么单位？
2. 规则：合法范围、公式、分类边界是什么？
3. 输出：一个页面还是多个页面，显示哪些信息？
4. 保存：少量设置还是多条记录，何时保存？
5. 变化：语言、旋转、加载、失败之后怎样表现？
6. 交付：要哪些截图、源代码、APK，命名是什么？

### 8.1 变式 A：加权成绩计算器

输入课程成绩和学分，成绩限定 0–100，学分必须大于 0。

算法：`总和(成绩 × 学分) / 总和(学分)`。

复用输入校验、点击事件、独立计算类、报告页面和 Intent。新增多门课程时，再加入列表与增加/删除行。不要让“除法公式很简单”掩盖零门课程、学分合计为零、越界成绩这些边界情况。

### 8.2 变式 B：消费记录与月度图表

输入日期、金额、类别、备注，要求一天多笔消费、按月统计。

| 设计问题 | BMI 作业 | 消费变式 |
|---|---|---|
| 同一天多次操作 | 按题目保留最新 BMI | 保留多笔消费 |
| 主键设计 | 日期可作为唯一键 | 独立记录 ID，日期可以重复 |
| 保存行为 | 同日覆盖旧值 | 通常新增一条 |
| 图表值 | 每日最新 BMI | 每日消费汇总 |
| 查询 | 日期顺序读取 | 日期过滤后按天分组求和 |

直接照搬“日期 PRIMARY KEY + REPLACE”，会把当天前面的消费覆盖掉。这里必须改数据模型和数据库约束。金额还应明确精度策略，例如用整数“分”保存，再格式化显示。

### 8.3 变式 C：用户切换

若题目增加多个用户，“每一天一条”通常变成“每个用户每一天一条”。需要把用户 ID 纳入唯一约束或主键设计，并让查询按当前用户筛选；只在界面加姓名不能实现数据隔离。

这些是训练例子，不代表教师一定会这样出题。目的是练习把原有模块按新要求重新组合。

## 9. 排错顺序

先分清错误发生在哪一步，再查资料第 20 篇。

| 现象 | 先查什么 |
|---|---|
| 新建项目 Sync 失败 | 第一条实际错误、Gradle/JDK/SDK、缺失依赖；先解决环境 |
| 找不到 MainActivity.java 或 layout | 检查是否选了 Java/XML 的 Views 模板、是否打开了正确工程 |
| `R.string.xxx` 不存在 | 默认 values 中是否有该名称，以及资源编译是否先失败 |
| `R.id.xxx` 不存在 | XML 的 ID、布局文件是否正确；留意复制后残留的生成模板代码 |
| `NullPointerException` 发生在控件使用处 | 控件是否属于当前 setContentView 加载的布局、查找顺序是否正确 |
| `ActivityNotFoundException` | Manifest 注册、Intent 目标类、包名 |
| 报告收到 0 或空值 | key、类型、发送值是否一致 |
| `NumberFormatException` | 空值与数字转换处理 |
| `Premature end of file` | 报错的源码 XML 是否为空、截断；编辑 src/main 下的文件 |
| AppCompat 相关主题错误 | Activity 父类、依赖、Manifest 主题是否成套 |
| Build 成功但模拟器不出现 | 设备启动和连接；Build 不等于已运行 |
| 能运行但数值不对 | 单位、整数除法、公式、边界、舍入时机 |

Build 错误看 **View → Tool Windows → Build**；启动后闪退看 **Logcat** 中本 App 的异常堆栈。修第一条有意义的错误，再重试，避免同时乱改多处。

### 9.1 你的 CMD 模拟器启动备用步骤

按 `Win + R`，输入 `cmd`，回车。先列设备：

```cmd
"D:\Android\Sdk\emulator\emulator.exe" -list-avds
```

如果列表确实含 `Pixel_6_API_33`，并且它当前未运行：

```cmd
"D:\Android\Sdk\emulator\emulator.exe" -avd "Pixel_6_API_33" -no-snapshot-load
```

在另一个 CMD 窗口检查：

```cmd
"D:\Android\Sdk\platform-tools\adb.exe" devices
```

看到模拟器状态为 `device` 后，回到 Android Studio 选中它并 Run。不要对正在运行的同一个 AVD 重复启动。若用 PowerShell，带引号的程序路径前加调用运算符 `&`。

### 9.2 命令行构建备用步骤

CMD：

```cmd
cd /d "D:\AndroidProjects\BMIPractice01"
gradlew.bat assembleDebug
```

PowerShell：

```powershell
Set-Location "D:\AndroidProjects\BMIPractice01"
.\gradlew.bat assembleDebug
```

标准无 product flavor 的 app debug 构建通常输出：

`D:\AndroidProjects\BMIPractice01\app\build\outputs\apk\debug\app-debug.apk`

如果命令行报告 JAVA_HOME/JDK 问题，检查命令行环境与 Android Studio Gradle JDK 是否一致；不要直接套用另一个版本项目的 JDK。

## 10. 从会复制到能独立完成

建议保留三个练习工程，例如 `BMIPractice01`、`BMIPractice02`、`ScorePractice01`，每个从 New Project 新建。

| 轮次 | 可以参考什么 | 任务 |
|---|---|---|
| 第一轮 | 讲义和完整模板 | 跟做基础 BMI，解释数据流 |
| 第二轮 | 只看 CODE_INDEX 和模板 | 从空工程重建，独立做三项小修改 |
| 第三轮 | 许可资料 | 换成成绩/消费题，自行决定需要改的字段、公式和存储约束 |
| 最后一轮 | 与考试相同的离线条件 | 限时新建、实现、运行、生成 APK、检查提交内容 |

离线验证必须覆盖**新建工程**，旧 A5 能运行不能代替这一步。Gradle 分发包、插件、依赖、SDK、模拟器镜像需要已存在于实际使用的电脑上。只有源码 ZIP 不会自动补齐缺失工具。[Gradle 离线构建说明](https://developer.android.com/build/profile-your-build)

## 11. 本轮做完后怎样反馈

先完成检查点 A。遇到不同的向导或同步报错，保留完整截图以及第一条实际错误。

继续完成检查点 B 后，保留输入页面和报告页面截图，并回答三个问题：

1. 改按钮文字，为什么去改 `strings.xml`？
2. 为什么 Main 传入 double 时 Report 也要按 double 读取？
3. 身高在什么地方由厘米变成米，为什么只转换一次？

能回答这三题，再做姓名字段练习；之后进入多语言、状态恢复与 MVVM。教师若给出特殊版本、字段或评分条件，优先按题目调整。

## 资料核对范围

本讲义依据 ULTIMATE 包内的实际目录、基础模板、CODE_INDEX 和 A5_SOURCE_MAP 编写，已核对基础文件之间的资源和传值对应关系，并解析了基础 XML。没有在你的 Windows 电脑上替你执行新的 Android Gradle 构建或模拟器验证；检查点 A/B 是你实际操作后必须完成的验证。

### 官方资料

- [创建 Android 工程](https://developer.android.com/studio/projects/create-project)
- [Java Views Activity 模板示例](https://developer.android.com/codelabs/large-screens/activity-embedding)
- [App ID 与 namespace](https://developer.android.com/build/configure-app-module)
- [Gradle 配置与同步](https://developer.android.com/build)
- [构建与运行](https://developer.android.com/studio/run)
- [命令行构建与 APK](https://developer.android.com/build/building-cmdline)
- [布局、setContentView 与 findViewById](https://developer.android.com/develop/ui/views/layout/declaring-layout)
- [Build 菜单改名](https://developer.android.com/studio/releases/past-releases/as-meerkat-release-notes)
- [VS Code Markdown](https://code.visualstudio.com/docs/languages/markdown)
