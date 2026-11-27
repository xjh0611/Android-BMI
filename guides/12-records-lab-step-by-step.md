# 12｜记录工具：从“会算一个 BMI”练到多用户、增删改查和统计

这是一轮考前练习，所有复制粘贴步骤在自己的电脑完成。题目若换成支出、运动、成绩、温度或用药记录，你要掌握的是字段和数据流怎么改。

## 1. 先知道要做出什么

用户输入名称、记录日期、标题和金额。应用保存多条记录，可按用户、月份、标题查找；点击一行编辑，长按删除；显示合计和每日折线。

完整代码在 [examples/03-records-lab](../examples/03-records-lab/README.md)。它是一个独立示例，与 BMI MainActivity 同名，因此不要直接把它塞进已完成的 BMI 工程。

## 2. 新建项目：每项填什么

1. 打开 Android Studio。
2. 顶部 File → New → New Project；欢迎页则点 New Project。
3. 旧版选 Empty Activity，并确认是 Java/XML；新版选 Empty Views Activity。
4. Name 填 RecordsPractice。
5. Package name 填 com.example.myapplication。
6. Save location 可填 D:\AndroidProjects\RecordsPractice。
7. Language 选 Java。
8. Minimum SDK 选 API 24。
9. Finish 后等待 Gradle 同步。
10. 先运行默认页面。能看到 Hello World 后再改源码。

如果当前环境同步失败，先看 [新建项目](01-new-project.md) 和 [排错](06-troubleshooting.md)。不要一边修环境一边添加业务功能。

## 3. 确认这次工程不会覆盖 BMI

1. 打开左侧 app 下的 build.gradle(Module :app)；若是 .kts 就使用 Kotlin DSL 语法。
2. 找到 defaultConfig 内的 applicationId。
3. 改为 com.example.myapplication.recordslab。
4. namespace 保持 com.example.myapplication。
5. 保存后点 Sync Now。

本示例提供的是旧课程兼容的 Groovy 配置。你已经有可工作的其他版本配置时，保留其 AGP/Gradle/JDK，只确认缺少的 Lifecycle 依赖。不要将 Groovy 整文件贴进 .kts。

## 4. 依赖：加在哪里

打开 app/build.gradle 的 dependencies，确认有：

    implementation 'androidx.appcompat:appcompat:1.4.1'
    implementation 'androidx.lifecycle:lifecycle-viewmodel:2.5.1'
    implementation 'androidx.lifecycle:lifecycle-livedata:2.5.1'

这是本示例旧配置的版本；不要在已有新版本工程中重复添加另一份同库依赖。要整套采用旧配置，可从示例根目录依次核对 build.gradle、settings.gradle、app/build.gradle、gradle-wrapper.properties，并配套 JDK。

改完 Gradle 才需要 Sync；以后单改 Java/XML 通常直接 Build。

## 5. 先放资源文件

左上角 Project 面板下拉选 Project，展开 app → src → main → res。

| 第几步 | 网页打开并复制 | 工程中的目标文件 |
|---|---|---|
| 1 | [英文 strings](../examples/03-records-lab/app/src/main/res/values/strings.xml) | app/src/main/res/values/strings.xml |
| 2 | [中文 strings](../examples/03-records-lab/app/src/main/res/values-zh-rCN/strings.xml) | app/src/main/res/values-zh-rCN/strings.xml |
| 3 | [主题](../examples/03-records-lab/app/src/main/res/values/themes.xml) | app/src/main/res/values/themes.xml |
| 4 | [界面](../examples/03-records-lab/app/src/main/res/layout/activity_main.xml) | app/src/main/res/layout/activity_main.xml |

每一个文件都这样操作：

1. 在浏览器点击表中的源码链接。
2. 选中完整文件内容；复制时不要带网页的行号或 Markdown 围栏。
3. 在 Android Studio 打开目标文件。
4. XML 布局如果显示设计器，点 Code。
5. Ctrl+A，Ctrl+V，Ctrl+S。
6. 文件第一行应是 XML 声明，不能有聊天复制出来的反斜杠、星号或尖点。

创建 values-zh-rCN：右键 res → New → Android Resource Directory，Resource type 选 values，Directory name 填 values-zh-rCN，确认；右键新目录 → New → Values Resource File，名字 strings。若你的版本没有这个入口，切换 Project 视图后 New → Directory / File，结果路径相同即可。

新布局暂时引用尚未创建的 DailyChartView，编辑器可能显示红色，完成下面的类后再一起 Build。

## 6. 新建 records 包

1. 展开 app → src → main → java。
2. 找到 com.example.myapplication。
3. 右键这个包 → New → Package。
4. 输入 records，确认。
5. 右键新 records 包 → New → Java Class。
6. 输入 Record，Kind 保持 Class。
7. 打开创建的 Record.java，全选替换为下面对应文件。

依次建立这五个类：

| 类名 | 完整代码 | 目标路径 |
|---|---|---|
| Record | [Record.java](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/Record.java) | app/src/main/java/com/example/myapplication/records/Record.java |
| Money | [Money.java](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/Money.java) | app/src/main/java/com/example/myapplication/records/Money.java |
| RecordsDb | [RecordsDb.java](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/RecordsDb.java) | app/src/main/java/com/example/myapplication/records/RecordsDb.java |
| RecordsViewModel | [RecordsViewModel.java](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/RecordsViewModel.java) | app/src/main/java/com/example/myapplication/records/RecordsViewModel.java |
| DailyChartView | [DailyChartView.java](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/DailyChartView.java) | app/src/main/java/com/example/myapplication/records/DailyChartView.java |

每个文件第一行必须是 package com.example.myapplication.records;。大写类名和文件名必须一致。

不要去 java(androidTest) 或 java(test) 中创建这些业务类。它们属于 app/src/main/java。

## 7. 替换入口页面与 Manifest

1. 回到 com.example.myapplication 主包。
2. 打开 MainActivity.java。
3. 用 [完整 MainActivity](../examples/03-records-lab/app/src/main/java/com/example/myapplication/MainActivity.java) 全选替换。
4. 打开 app/src/main/AndroidManifest.xml。
5. 用 [配套 Manifest](../examples/03-records-lab/app/src/main/AndroidManifest.xml) 替换。
6. 检查入口是 .MainActivity，android:exported="true"。
7. 检查主题为 @style/Theme.RecordsLab，刚才 themes.xml 中应有同名 style。

新示例不依赖默认图标。若你的模板留下 values-night/themes.xml，里面旧主题名称可以保留，但 Manifest 引用的是本例定义的新主题；不要保留同一个资源名却缺少对应样式的情况。

## 8. 第一次 Build 与 Run

1. Ctrl+S 保存。
2. 旧版点 Build → Make Project；新版可用 Build → Assemble Project。不同版本菜单以 [按钮图](05-android-studio-buttons.md) 为准。
3. 底部 Build 出现 BUILD SUCCESSFUL。
4. 顶部运行配置选择 app。
5. 设备选择 Pixel_6_API_33 或当前可用设备。
6. 点绿色三角形；Windows 默认键位通常是 Shift+F10。
7. 手机里看到 Records Lab / 记录练习。

界面较长，外层可向下滚动；列表内部也有自己的滚动区域。这是教学布局，优先把功能完整做出来。

## 9. 按顺序做第一组数据

1. 用户名称保持 user1。
2. 点击 Load user / Apply filter。
3. Record date 选择今天。
4. 标题填 Lunch。
5. 金额填 25.50。
6. 点击 Add record。
7. 等待完成提示，列表出现一行，金额25.50。
8. 标题填 Bus。
9. 金额填 8.00。
10. 点击 Add record。
11. 现在应有两条记录，合计33.50。
12. 两条都是今天，所以图上今天只应有一个点，值为33.50。

这里练的是“一天可以多条，每天求合计”。增强 BMI 则是“一天只保留最后一次”；数据库规则不同。

## 10. 编辑与删除

1. 点击 Lunch 那一行。
2. 页面中的标题、金额和日期自动变成该记录内容。
3. 保存按钮改成 Save changes。
4. 把金额改为30.00。
5. 点击 Save changes。
6. 原记录被更新，列表仍为两条，合计38.00。
7. 长按 Bus 那一行。
8. 菜单选择 Delete。
9. 在确认框点 OK。
10. 列表剩一条，合计30.00。

删除之前的确认框不是数据库实现；真正删除发生在 RecordsDb.delete。取消确认时不调用该方法。

## 11. 切换用户

1. 将 user1 改成 user2。
2. 点击 Load user / Apply filter。
3. user2 初始应没有记录。
4. 新增 Book 40.00。
5. 输入 user1，再点 Load user。
6. 应只显示 user1 的 Lunch，不能看到 user2 的 Book。

注意：这里没有密码，也没有账号服务器。owner 只是本地数据分组字段。题目若要求“登录认证”，必须另外实现。

## 12. 按月与按关键字找记录

1. 点击 Viewing month。
2. 日期选择器中选某个月任意一天；程序只使用年份和月份。
3. 返回后列表更新为该月。
4. 搜索框输入 Lunch，点 Load user。
5. 只有标题包含 Lunch 的记录显示。
6. 清空搜索框，点 Load user，恢复全部。
7. 下拉框选择 Amount, largest first，再点 Load user，按金额降序。

图表和合计也使用当前筛选结果，不是隐藏的全库总量。测试时要留意搜索框是否残留关键字。

当你保存的 Record date 不在 Viewing month 中时，保存会成功，但当前列表看不到。切换到该记录所属月份查看。

## 13. 准备同一个月的四个点

方式一：手动选同月四个不同日期、逐条新增，适合练 DatePicker 和数据库。

方式二：点 Open DEMO user / Add four sample dates → 确认。它切换到 DEMO 用户，若该月没有演示记录，就在1、8、15、22日创建四个明确标注的示例点。普通用户数据不受影响。

这是功能演示数据，不应描述成真实测量。截图应能看到月份、四个点与相应列表；此例是记录工具，不能替代作业要求的 BMI 图截图。

## 14. 为什么还要测试旋转和重启

1. 在标题输入未保存文字，在金额输入12.34。
2. 旋转设备。
3. 草稿应保留，月份和记录日期应保持。
4. 保存一条记录后再旋转，不能多出一条重复记录。
5. 返回桌面并重新打开应用。
6. 上次查询的用户名被 SharedPreferences 记住。
7. SQLite 记录仍存在。

未提交的编辑草稿和持久化记录不同。本例旋转通过 Bundle 保存草稿；退出后重开只承诺保留已写入数据库的数据和用户名。

## 15. 把它改成其他题目，具体改什么

| 新题目 | 直接沿用 | 必须改 |
|---|---|---|
| 运动分钟 | 日期、用户、CRUD、筛选 | amountCents 改 minutes；改整数校验、单位、数据库列 |
| 成绩记录 | 标题可当科目 | 分数范围按题目，去掉金额分规则；图用均分或总分 |
| 温度日志 | 日期、列表、图 | 允许负数，数值用REAL或统一缩放；图Y轴需覆盖负数 |
| 每日最新体重 | 用户、日期、图 | 唯一键(user,date)，保存为覆盖；一日多笔规则取消 |
| 分类支出 | 金额与CRUD均可用 | 增加category字段、Spinner、迁移、筛选、统计 |

先打开 [字段改动路线](04-modify-for-new-questions.md)，然后看 [SQL与状态配方](13-sql-and-state-recipes.md)。每加一个字段，都从界面一路追踪到数据库和重新显示，不能只加一个输入框。

## 16. 这轮练习完成的标准

你能不依赖聊天，把工程从空项目做到：保存两条记录、修改一条、删除一条、切换用户、按月查、解释每日图为何只有一个点。然后自行更改一个字段或统计规则，并重新 Build、Run 和验收。

技术参考：[Android SQLite](https://developer.android.com/training/data-storage/sqlite)、[ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)、[自定义绘图](https://developer.android.com/develop/ui/views/layout/custom-views/custom-drawing)。文件和流程以上述本包实际代码为准。
