# 02｜基础 BMI：从空页面到输入、计算、报告，逐文件完成

> **用途：考前学习与复制练习。** 本篇的网页复制、粘贴、全选替换仅用于考前搭建训练。考试中只使用老师允许的浏览和代码参考方式，不下载或克隆 GitHub 项目，不使用 AI。

[首页](../README.md) · [前置：新建工程](01-new-project.md) · [下一篇：增强 BMI](03-enhanced-bmi-step-by-step.md) · [出错查这里](05-android-studio-buttons.md)

## 0. 本篇完成后你会得到什么

输入页有年龄、性别、身高、体重和计算按钮。点击后先检查输入，再打开报告页。报告显示年龄、性别、BMI、按课程表得到的分类及相应提醒，可以返回输入页。

本篇使用 **[examples/01-basic](../examples/01-basic/README.md)** 的同一套文件：

- package：`com.example.myapplication`。
- Main → Report：年龄是 `int`，性别是固定 `Male/Female` 字符串，身高和体重是 `double`。
- 不依赖图片、SQLite、HTTP 或额外图表库。
- 英文与简体中文文字文件配齐；应用内语言菜单在增强篇实现。

**不要把旧 A2_original、ULTIMATE 的 com.example.bmi 模板和本篇文件混合覆盖。** 旧文件保留用于查阅；本篇一步一步搭建的是新整理的配套基础版。

### 开始前检查

- [ ] 第 01 篇的默认 App 已经能在模拟器运行。
- [ ] 当前工程包名是 `com.example.myapplication`。
- [ ] 我知道当前工程根目录。
- [ ] 我没有准备覆盖现有 Gradle 配置。

以下默认继续你的实际工程：

`D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication`

若你新建了 `D:\AndroidProjects\BMIPractice`，只替换“工程根目录”，下面 `app/src/main/...` 的相对路径保持不变。

## 1. 一次看清全部文件：9 个文件构成这套基础应用

“网页源文件”是本仓库里可以点击查看的参考；“目标路径”是你自己新项目中真正参与编译的位置。

| 顺序 | 网页源文件 | 新工程目标路径（相对工程根目录） | 操作 |
|---|---|---|---|
| 1 | [默认 strings.xml](../examples/01-basic/app/src/main/res/values/strings.xml) | `app/src/main/res/values/strings.xml` | 替换 |
| 2 | [themes.xml](../examples/01-basic/app/src/main/res/values/themes.xml) | `app/src/main/res/values/themes.xml` | 替换或创建 |
| 3 | [activity_main.xml](../examples/01-basic/app/src/main/res/layout/activity_main.xml) | `app/src/main/res/layout/activity_main.xml` | 替换 |
| 4 | [activity_report.xml](../examples/01-basic/app/src/main/res/layout/activity_report.xml) | `app/src/main/res/layout/activity_report.xml` | 创建 |
| 5 | [BmiCalculator.java](../examples/01-basic/app/src/main/java/com/example/myapplication/model/BmiCalculator.java) | `app/src/main/java/com/example/myapplication/model/BmiCalculator.java` | 先建 model 包，再建类 |
| 6 | [ReportActivity.java](../examples/01-basic/app/src/main/java/com/example/myapplication/ReportActivity.java) | `app/src/main/java/com/example/myapplication/ReportActivity.java` | 创建 |
| 7 | [MainActivity.java](../examples/01-basic/app/src/main/java/com/example/myapplication/MainActivity.java) | `app/src/main/java/com/example/myapplication/MainActivity.java` | 替换 |
| 8 | [AndroidManifest.xml](../examples/01-basic/app/src/main/AndroidManifest.xml) | `app/src/main/AndroidManifest.xml` | 替换 |
| 9 | [中文 strings.xml](../examples/01-basic/app/src/main/res/values-zh-rCN/strings.xml) | `app/src/main/res/values-zh-rCN/strings.xml` | 新建资源目录后创建 |

**完整源代码在独立文件中。** 本文不重复贴九份长代码，避免你从解释段中漏复制文件的一半。

### 现有工程的几个绝对路径

| 文件 | 你的当前工程绝对路径 |
|---|---|
| MainActivity | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\java\com\example\myapplication\MainActivity.java` |
| ReportActivity | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\java\com\example\myapplication\ReportActivity.java` |
| 计算模型 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\java\com\example\myapplication\model\BmiCalculator.java` |
| 布局目录 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\res\layout` |
| 默认文字 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\res\values\strings.xml` |
| 中文文字 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\res\values-zh-rCN\strings.xml` |

## 2. 先学会“完整替换文件”，后面都用这个动作

### 2.1 从网页取得源码（考前练习）

1. 点击上表中相应的源文件链接。检查点：浏览器地址中的文件属于 `examples/01-basic`。
2. 确认网页上的文件名。检查点：与你准备修改的目标文件一致。
3. 使用源码区的复制按钮，或打开 **Raw** 的纯文本显示。检查点：复制对象仅是源码，不含网页菜单和行号。
4. 复制完整源码。检查点：Java 包含开头的 package 和最后一个右大括号；XML 包含开头及闭合根标签。

不要在普通 GitHub 页面直接 Ctrl+A 把整页导航栏当作源码。不要点 Download ZIP 或 Clone 来代替新建工程。

### 2.2 在 Android Studio 替换已有文件

1. 双击目标文件。检查点：编辑器标签上的文件名正确。
2. 如果是 XML，点击右上角 **Code**。检查点：看到 XML 文本。
3. 点击代码编辑区域。检查点：光标在代码里，不在左侧项目树。
4. 按 `Ctrl + A`。检查点：只有当前文件内容被选中。
5. 按 `Ctrl + V`。检查点：文件整体变成对应参考源码。
6. 按 `Ctrl + S`。检查点：完成保存。
7. 检查第一行和最后一行。检查点：没有遗漏，没有夹入 Markdown 代码围栏。

本系列统一包名时，全选替换后保留参考文件中的正确 package。**如果你的工程使用另一包名，不要只保留原第一行而漏改 import；先按[第 04 篇](04-modify-for-new-questions.md)做完整的包名适配。**

文件尚未放齐时，出现找不到另一类或另一资源的暂时红线很常见。先完成这一组九个文件，再集中 Build。

## 3. 放入默认文字和主题

### 3.1 替换默认 strings.xml

来源：[基础默认 strings.xml](../examples/01-basic/app/src/main/res/values/strings.xml)

目标：`app/src/main/res/values/strings.xml`。

1. 在左侧选择 **Project** 视图。检查点：能看到真实目录。
2. 展开 `app/src/main/res/values`。检查点：看到 strings.xml。
3. 双击 `strings.xml`。检查点：当前标签页是默认 values 中的文件。
4. 按第 2 节的方法完整替换。检查点：包含 `bmi_age`、`bmi_height`、`bmi_weight`、`bmi_btn` 和 `gender_options`。
5. 保存文件。检查点：XML 根标签是 `<resources>`。

中文资源不能代替默认资源。先保证 `values/strings.xml` 完整，再加翻译。[官方：应用资源](https://developer.android.com/studio/write/add-resources)

### 3.2 替换或创建 themes.xml

来源：[基础 themes.xml](../examples/01-basic/app/src/main/res/values/themes.xml)

目标：`app/src/main/res/values/themes.xml`。

如果文件已经存在：

1. 双击 `values/themes.xml`。检查点：不是 values-night 中的文件。
2. 完整替换为网页源文件。检查点：style 名称是 `Theme.BMIWebReference`。
3. 保存。检查点：parent 是 `Theme.AppCompat.Light.DarkActionBar`。

如果没有 themes.xml：

1. 右键 `res/values`。检查点：菜单展开。
2. 选择 **New → Values Resource File**。检查点：出现创建窗口。
3. 在 File name 输入 `themes`。检查点：不输入 .xml.java。
4. 点击 **OK**。检查点：生成 themes.xml。
5. 完整替换为网页源码。检查点：style 名称正确。
6. 保存。检查点：文件位于 values 目录。

本基础版使用独立主题名 `Theme.BMIWebReference`。向导可能还留下另一个名字的默认夜间主题；它不是本基础版 Manifest 引用的主题，无需因此改写整个 Gradle 或删除所有默认资源。

## 4. 建立两个 XML 页面

### 4.1 替换输入页 activity_main.xml

来源：[基础 activity_main.xml](../examples/01-basic/app/src/main/res/layout/activity_main.xml)

目标：`app/src/main/res/layout/activity_main.xml`。

1. 展开 `app/src/main/res/layout`。检查点：看到 activity_main.xml。
2. 双击 `activity_main.xml`。检查点：编辑器打开输入页文件。
3. 点击 **Code**。检查点：看到完整 XML。
4. 完整替换为网页源码。检查点：最外层是 ScrollView，里面包含 LinearLayout。
5. 保存。检查点：下面五个 ID 都在文件里。

| 用途 | XML 的 ID | Java 中对应控件类型 |
|---|---|---|
| 年龄 | `ageET` | EditText |
| 性别 | `genderSpinner` | Spinner |
| 身高 | `heightET` | EditText |
| 体重 | `weightET` | EditText |
| 查看报告 | `reportBtn` | Button |

`android:hint="175"` 只是浅色提示，不等于输入框已经填了 175。正式运行测试时要真的输入数值。

### 4.2 创建报告页 activity_report.xml

来源：[基础 activity_report.xml](../examples/01-basic/app/src/main/res/layout/activity_report.xml)

目标：`app/src/main/res/layout/activity_report.xml`。

1. 右键 `res/layout`。检查点：弹出资源目录菜单。
2. 选择 **New → Layout Resource File**。检查点：出现布局创建窗口。
3. 在 File name 输入 `activity_report`。检查点：名称全小写，下划线连接。
4. 如果要求 Root element，暂填 `LinearLayout`。检查点：可创建合法布局。
5. 点击 **OK**。检查点：生成 activity_report.xml。
6. 打开新文件的 **Code** 模式。检查点：可编辑 XML 文本。
7. 完整替换为网页源码。检查点：最终根布局以源码为准，变成 ScrollView。
8. 保存。检查点：下面五个 ID 均存在。

| 用途 | ID |
|---|---|
| 年龄、性别信息 | `report_information` |
| BMI 数值 | `report_result` |
| 分类文字 | `report_advice` |
| 特殊提醒 | `report_warning` |
| 返回按钮 | `backButton` |

如果右键菜单没有 Layout Resource File，可用 **New → Android Resource File**，Resource type 选 **Layout**，文件名填 activity_report，Directory name 确认为 layout。[官方：新增 XML 资源](https://developer.android.com/studio/write/add-resources)

## 5. 创建 model 包与计算器 Java 类

来源：[基础 BmiCalculator.java](../examples/01-basic/app/src/main/java/com/example/myapplication/model/BmiCalculator.java)

目标：`app/src/main/java/com/example/myapplication/model/BmiCalculator.java`。

### 5.1 创建包

1. 在 Project 视图展开 `app/src/main/java`。检查点：看到 com/example/myapplication。
2. 右键 `com.example.myapplication` 对应的包。检查点：选中的是 main 源码，非 test。
3. 选择 **New → Package**。检查点：出现包名输入框。
4. 根据输入框已有前缀，输入 `model` 或完整 `com.example.myapplication.model`。检查点：最终名称只出现一次 com.example.myapplication。
5. 确认创建。检查点：出现 model 包。

包名选择窗口的初始内容因 IDE 版本而异。创建后要看最终结果，不能得到 `com.example.myapplication.com.example.myapplication.model`。

### 5.2 创建类

1. 右键刚建好的 `model`。检查点：包被选中。
2. 选择 **New → Java Class**。检查点：出现类创建窗口。
3. 输入 `BmiCalculator`。检查点：首字母大写，不附加 .java。
4. 类型选择 **Class**。检查点：不是 Interface。
5. 确认创建。检查点：编辑器打开 BmiCalculator.java。
6. 完整替换为网页源文件。检查点：第一行是 `package com.example.myapplication.model;`。
7. 保存。检查点：public class 名称为 BmiCalculator。

这是普通 Java 类，不是 Activity，所以不需要在 Manifest 登记。[官方：创建 Java 类](https://developer.android.com/studio/write/create-java-class)

### 5.3 先看懂这段，其他表格稍后再读

~~~java
double heightM = heightCm / 100.0;
double bmi = weightKg / (heightM * heightM);
~~~

输入单位是厘米，公式使用米，因此在计算器里换算一次。年龄和性别不出现在这一条 BMI 算式中，但这份课程模型使用它们选择分类分支和儿童表格。

当前模型的输入规则是年龄 6—120、身高和体重为正且有限数值。分类边界是本材料所保留的课程规则，考试若给了不同范围或表格，要修改模型，不能默认沿用。

## 6. 创建 ReportActivity.java

来源：[基础 ReportActivity.java](../examples/01-basic/app/src/main/java/com/example/myapplication/ReportActivity.java)

目标：`app/src/main/java/com/example/myapplication/ReportActivity.java`。

1. 右键 `com.example.myapplication` 主包。检查点：不是 model 包。
2. 选择 **New → Java Class**。检查点：出现类创建窗口。
3. 输入 `ReportActivity`。检查点：没有额外的 _A2 或 _basic 后缀。
4. 确认创建。检查点：打开 ReportActivity.java。
5. 完整替换为网页源码。检查点：第一行是 `package com.example.myapplication;`。
6. 保存。检查点：class 继承 AppCompatActivity。
7. 查找 `setContentView`。检查点：使用 `R.layout.activity_report`。
8. 查找 `backButton`。检查点：点击监听中调用 `finish()`。

这里用 New → Java Class 创建，因为我们会自己放入完整布局、代码和 Manifest。不要同时再用 Activity 向导生成第二个同名页面。

当前这个 Activity 尚未在 Manifest 中登记，后面第 8 节会处理。不要因此提前更改类名。

## 7. 替换 MainActivity.java

来源：[基础 MainActivity.java](../examples/01-basic/app/src/main/java/com/example/myapplication/MainActivity.java)

目标：`app/src/main/java/com/example/myapplication/MainActivity.java`。

1. 打开现有 `MainActivity.java`。检查点：位于主包。
2. 完整替换为网页源码。检查点：旧模板的所有方法、import 和括号一并替换。
3. 保存。检查点：第一行是 `package com.example.myapplication;`。
4. 查找 `setContentView`。检查点：加载 `R.layout.activity_main`。
5. 查找 `setOnClickListener`。检查点：reportBtn 点击后执行 `openReport()`。

新版向导可能生成 EdgeToEdge、WindowInsets 或 `R.id.main` 相关代码。本步骤是整文件替换，不是把新代码追加在旧 MainActivity 后面，因此不会留下引用旧布局 ID 的半套初始化代码。

### 目前的完整点击链路

~~~mermaid
flowchart TD
    A["点击 reportBtn"] --> B["读取文字并转换类型"]
    B --> C{"输入有效？"}
    C -->|否| D["提示并结束本次提交"]
    C -->|是| E["Intent 传给 Report"]
    E --> F["模型计算与分类"]
    F --> G["显示结果和返回按钮"]
~~~

## 8. 登记页面：替换 AndroidManifest.xml

来源：[基础 AndroidManifest.xml](../examples/01-basic/app/src/main/AndroidManifest.xml)

目标：`app/src/main/AndroidManifest.xml`。

1. 在 Project 视图打开 `app/src/main/AndroidManifest.xml`。检查点：不是 merged manifest 的生成视图。
2. 切换到可编辑的 XML 代码页。检查点：看到 manifest 和 application 标签。
3. 完整替换为网页源码。检查点：包含 MainActivity 和 ReportActivity。
4. 保存。检查点：主题名为 `@style/Theme.BMIWebReference`。
5. 检查 MainActivity 的 `android:exported`。检查点：启动入口为 true。
6. 检查 ReportActivity。检查点：名称是 `.ReportActivity`，exported 为 false。

本模板 Manifest 不要求复制旧图标图片和备份规则 XML，所以基础步骤没有这些文件。

如果你保留自己的 Manifest 做增量修改，也必须同时满足主题、Main 启动入口、Report 登记和类名匹配。初次跟做用这份完整 Manifest 更容易核对。

## 9. 创建简体中文资源目录

来源：[基础中文 strings.xml](../examples/01-basic/app/src/main/res/values-zh-rCN/strings.xml)

目标：`app/src/main/res/values-zh-rCN/strings.xml`。

### 9.1 创建目录

1. 右键 `app/src/main/res`。检查点：选中 res。
2. 选择 **New → Android Resource Directory**。检查点：打开创建窗口。
3. 将 **Resource type** 设为 **values**。检查点：目录用于值资源。
4. 在 **Available qualifiers** 选择 **Locale**。检查点：可添加语言限定。
5. 点击添加按钮。检查点：右侧出现语言/地区选择。
6. 选择语言 **zh / Chinese**。检查点：语言代码为 zh。
7. 选择地区 **CN / China**。检查点：最终 Directory name 为 `values-zh-rCN`。
8. 点击 **OK**。检查点：Project 视图下真实目录名是 values-zh-rCN。

若当前版本提供直接填写 Directory name，也可输入 `values-zh-rCN`，但最后必须检查真实路径，不能误建成 values/values-zh-rCN。

### 9.2 创建中文 strings.xml

1. 右键 `values-zh-rCN`。检查点：选中的不是默认 values。
2. 选择 **New → Values Resource File**。检查点：打开创建窗口。
3. 输入文件名 `strings`。检查点：目标目录仍为 values-zh-rCN。
4. 点击 **OK**。检查点：生成中文 strings.xml。
5. 完整替换为中文网页源文件。检查点：resource 的 name 与默认英文相同。
6. 保存。检查点：仅文字翻译不同，key 没有翻译成中文。

如果 Android 视图把两个 strings.xml 合并显示，切到 Project 视图核对路径。

**本篇没有应用内语言菜单。** 中文资源会在匹配系统语言时被选择；手动点击中英文菜单切换属于第 03 篇。

## 10. 检查依赖，保留你已运行成功的配置

本基础版 Java 用 AppCompatActivity；布局使用系统基础控件。查看[基础示例 app/build.gradle](../examples/01-basic/app/build.gradle)只用于对照依赖和 SDK 设置，不要求你整份覆盖当前配置。

1. 打开当前工程的 `app/build.gradle` 或 `app/build.gradle.kts`。检查点：是 app 模块文件。
2. 找到 dependencies。检查点：确认已有 AppCompat，可能写成直接坐标或版本目录别名。
3. 若 AppCompat 已存在且项目曾运行成功，保留现有版本。检查点：不重复加入另一版本。
4. 只有确实缺失该库时，按当前项目的依赖管理方式补充。检查点：语法与 .gradle/.kts 匹配。
5. 若修改了构建文件，点击 **Sync Now**。检查点：同步成功。

旧兼容示例使用 `androidx.appcompat:appcompat:1.4.1`。新版项目已有更新版本时，不必降级。旧示例的 Gradle/JDK 组合说明见[第 05 篇](05-android-studio-buttons.md)。

## 11. 第一次构建完整 BMI

1. 保存全部文件。检查点：九个目标文件都已存在。
2. 点击 **Build → Make Project**，或新版 **Assemble Project / Build 'app' Run Configuration**。检查点：开始编译。
3. 等待结果。检查点：Build 成功。
4. 选择运行配置 **app**。检查点：不是 test 配置。
5. 选择 **Pixel_6_API_33**。检查点：设备在线。
6. 点击 **Run**。检查点：模拟器打开 BMI 输入页。

只改 Java/XML 时，一般不必重复 Sync。如果构建失败，先去第 14 节，不要继续加增强功能。

## 12. 用固定样例验收

### 12.1 第一组成功用例

1. 点击年龄输入框。检查点：光标在 ageET。
2. 输入 `21`。检查点：看见实际输入值。
3. 点击性别下拉框。检查点：弹出选项。
4. 选择 `Male` 或 `男`。检查点：第一项被选中。
5. 输入身高 `175`。检查点：单位标签是 cm。
6. 输入体重 `68`。检查点：单位标签是 kg。
7. 点击查看报告按钮。检查点：跳转到报告页。
8. 查看 BMI。检查点：数值为 **22.20**。
9. 查看年龄和性别。检查点：与输入相同。
10. 点击 **Back / 返回**。检查点：回到输入页。

手算核对：`68 / (1.75 × 1.75) = 22.2040816...`，显示两位小数为 22.20。

### 12.2 必做边界用例

| 测试 | 输入/动作 | 预期 |
|---|---|---|
| 空字段 | 清空身高后点击 | 提示输入错误，不跳报告、不崩溃 |
| 零值 | 身高 0 | 提示错误，不进行有效计算 |
| 年龄下界外 | 年龄 5 | 当前课程模型拒绝 |
| 年龄上界外 | 年龄 121 | 当前课程模型拒绝 |
| 小数 | 身高 170.5、体重 65.5 | 可以计算 |
| 改变体重 | 21 岁、175 cm、80 kg | 数值变为 26.12；分类按本模型显示 |
| 返回 | 报告页点 Back 或系统返回 | 回到输入页 |
| 课程分类边界 | 21 岁、200 cm、92 kg | BMI 为 23.00，当前模型进入 OVERWEIGHT |
| 下一个分类边界 | 21 岁、200 cm、100 kg | BMI 为 25.00，当前模型进入 OBESE |

不要把课堂保留的 23/25 边界换成自己记忆中的另一套标准；题目写了新标准时再改。18 岁在当前代码中进入儿童表分支，19 岁起进入成人分支，这也是需要读源码确认的细节。

## 13. 现在逐段看懂，而不是再复制一次

### 13.1 Activity 打开时执行什么

[MainActivity](../examples/01-basic/app/src/main/java/com/example/myapplication/MainActivity.java) 的 `onCreate()` 中：

~~~java
setContentView(R.layout.activity_main);
heightET = findViewById(R.id.heightET);
findViewById(R.id.reportBtn).setOnClickListener(v -> openReport());
~~~

依次表示：

1. 加载输入页布局。
2. 找到该布局中的身高输入框。
3. 登记按钮点击后应执行的动作。

登记监听器时不等于用户已经点击。`openReport()` 的主要工作在后来点击时发生。[官方：布局与控件](https://developer.android.com/develop/ui/views/layout/declaring-layout)

### 13.2 为什么读出来先是文字

~~~java
String heightText = heightET.getText().toString().trim();
double height = Double.parseDouble(heightText);
~~~

第一行读文本并去掉首尾空格，第二行将文本转换成数值。`"175"` 和 `175.0` 在程序中的类型不同。输入框显示数字，不代表你已经得到 double。

### 13.3 为什么错误后要 return

~~~java
if (ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty()) {
    showWarning();
    return;
}
~~~

`return` 结束本次提交。如果只显示提示却继续往下走，后面的转换或跳转仍可能发生。

当前模型用 `IllegalArgumentException` 表示输入无效；数字解析失败的 `NumberFormatException` 也属于这一类，基础代码用同一 catch 捕捉并显示提示。

### 13.4 Intent 传值合同

| 数据 | Main 发送 | Report 接收 | 意义 |
|---|---|---|---|
| 年龄 | `putExtra("age", age)`，int | `getIntExtra("age", -1)` | 年龄整数 |
| 性别 | `putExtra("gender", "Male"/"Female")` | `getStringExtra("gender")` | 固定内部值 |
| 身高 | `putExtra("height", height)`，double | `getDoubleExtra("height", Double.NaN)` | 厘米 |
| 体重 | `putExtra("weight", weight)`，double | `getDoubleExtra("weight", Double.NaN)` | 公斤 |

发送和接收的 **key、类型、单位** 必须同时一致。中文界面可以显示“男”，内部仍传 Male，避免分类逻辑依赖界面语言。[官方：Intent](https://developer.android.com/guide/components/intents-filters)

### 13.5 结果与显示分开

[计算器](../examples/01-basic/app/src/main/java/com/example/myapplication/model/BmiCalculator.java)返回 `Result`，包括 BMI、分类和提醒标记。

[ReportActivity](../examples/01-basic/app/src/main/java/com/example/myapplication/ReportActivity.java)使用：

~~~java
String.format(Locale.US, "%.2f", result.bmi)
~~~

把数值显示为两位小数。不要为了少显示一位而提前对输入或整个计算过程取整。

Report 中的 switch 把分类映射成 strings 中的文字。**分类规则在模型，显示语言在资源，显示位置在布局。**

## 14. 本篇错误快速定位

| 现象 | 具体下一步 |
|---|---|
| 找不到 model.BmiCalculator | 检查类是否在 main/java/.../model，第一行包名是否带 .model |
| 找不到 report_information 等 ID | 检查 Report 与 activity_report 是否都来自 examples/01-basic |
| R.id.main 报错 | 检查是否没有完整替换向导 MainActivity |
| 点击按钮闪退 | 打开 Logcat，看具体异常和第一条自己的源码行 |
| 报告收到默认值 | 对照第 13.4 节检查 key 与类型，排除旧 String extras |
| Theme.BMIWebReference 不存在 | 检查 themes.xml 是否在默认 values，style 名称是否一致 |
| AppCompat 相关类型不存在 | 检查 app 模块依赖和 Gradle Sync |
| XML 出现 content/prolog 错误 | 检查是否复制了网页标题、行号或 Markdown 围栏 |
| 图标资源不存在 | 本篇不需要旧 bot 图片；检查是否误放了旧 Report 或旧 Manifest |
| 中文完全没有显示 | 检查 values-zh-rCN/strings.xml 路径与系统语言；本篇没有语言菜单 |

继续定位请读[第 05 篇](05-android-studio-buttons.md)，不要把所有错误都归为“Gradle 坏了”。

## 15. 三个小修改，确认你开始会用了

### 练习 A：改按钮文字

1. 打开默认 `values/strings.xml`。检查点：找到 `bmi_btn`。
2. 将英文值改为 `View Report`。检查点：name 仍是 bmi_btn。
3. 保存。检查点：资源结构完整。
4. Run。检查点：英文界面的按钮文字变化。

思考：为什么不必改 Java 的 reportBtn？

### 练习 B：改小数位

1. 打开 `ReportActivity.java`。检查点：找到 `"%.2f"`。
2. 将它改成 `"%.1f"`。检查点：只改显示格式。
3. Run。检查点：175/68 的结果显示 22.2。
4. 将格式恢复成 `"%.2f"`。检查点：回到课程要求的精度。

思考：模型中的 BMI 是否真的变成了精度更低的数值？

### 练习 C：准备增加姓名

先写出修改清单，再去[第 04 篇](04-modify-for-new-questions.md)执行：

1. 输入页新增 EditText。
2. 默认和中文 strings 新增标签。
3. Main 绑定、读取姓名。
4. Intent 新增姓名 key。
5. Report 按同一类型接收。
6. 报告布局/文字显示姓名。

只新增一个输入框，不会自动把姓名带到另一页。

## 16. 本篇通过标准

- [ ] 九个文件都在正确的目标目录。
- [ ] 我没有混用旧包名、旧报告 ID 或旧 String extras。
- [ ] 正常数据能得到 22.20。
- [ ] 空输入和 0 不导致崩溃。
- [ ] 我能解释 Main、Report、BmiCalculator、布局和 strings 各自的职责。
- [ ] 我能独立改按钮文字和显示精度。
- [ ] 我能在纸上写出新增字段的流向。
- [ ] 我能关闭聊天，仅用本篇与独立源码文件再次完成一次搭建。

接下来读[03｜增强 BMI](03-enhanced-bmi-step-by-step.md)。那一篇在完整配套代码中加入菜单、中英文切换、横屏、保存、SQLite 历史、折线图与 ViewModel；不要在基础版尚不能运行时同时叠加这些功能。

## 17. 完整示例工程配置索引

下面这些文件由你的 New Project 生成，学习时用于对照，不是本篇要求额外替换的业务文件。保存已经可以运行的版本配对；不要为了网页参考下载或克隆整个工程。

| 网页文件 | 作用 |
|---|---|
| [根 build.gradle](../examples/01-basic/build.gradle) | 插件版本 |
| [settings.gradle](../examples/01-basic/settings.gradle) | 模块与仓库 |
| [app/build.gradle](../examples/01-basic/app/build.gradle) | namespace、applicationId、SDK、依赖 |
| [gradle.properties](../examples/01-basic/gradle.properties) | 构建属性 |
| [wrapper properties](../examples/01-basic/gradle/wrapper/gradle-wrapper.properties) | Gradle 版本 |
| [gradlew.bat](../examples/01-basic/gradlew.bat) | Windows wrapper 脚本 |
| [gradlew](../examples/01-basic/gradlew) | 类 Unix wrapper 脚本 |
| [proguard-rules.pro](../examples/01-basic/app/proguard-rules.pro) | 混淆规则 |
| [COPY_MAP.tsv](../examples/01-basic/COPY_MAP.tsv) | 全部示例文件到工程的路径表 |

Gradle wrapper 还包含 New Project 生成的 `gradle/wrapper/gradle-wrapper.jar`；它是构建组件，不是 Java 业务源码。只复制脚本而缺少对应 wrapper 文件，不能组成可用构建环境。


## 官方资料

- [创建 Java 类](https://developer.android.com/studio/write/create-java-class)
- [新增资源文件和目录](https://developer.android.com/studio/write/add-resources)
- [XML 布局、setContentView 与 findViewById](https://developer.android.com/develop/ui/views/layout/declaring-layout)
- [Intent 与组件跳转](https://developer.android.com/guide/components/intents-filters)
- [应用资源与本地化](https://developer.android.com/guide/topics/resources/localization)
- [Activity 清单元素](https://developer.android.com/guide/topics/manifest/activity-element)
- [构建与运行](https://developer.android.com/studio/run)

