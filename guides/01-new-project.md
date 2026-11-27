# 01｜从 New Project 开始：先建立一个能运行的 Java/XML 工程

> **用途：考前学习和练习。** 本系列统一使用 Java、XML 和 `com.example.myapplication`。考试中使用老师指定的 Lab PC，按最新通知查阅资料，不使用 AI。文中的网页复制、粘贴和整文件替换是考前练习步骤；考试时只做老师允许的操作，不下载或克隆 GitHub 整个项目。

[返回资料首页](../README.md) · [下一篇：完整基础 BMI](02-basic-bmi-step-by-step.md) · [按钮与排错](05-android-studio-buttons.md)

## 0. 先确定你现在从哪里开始

**你已经运行成功的工程可以继续使用。无需为了这份教程删除它、移动它或重写 Gradle。**

| 项目 | 你目前的实际位置/名称 | 本教程的处理 |
|---|---|---|
| 当前可用工程 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication` | 优先继续这个工程 |
| Java 包名 | `com.example.myapplication` | 与新示例一致 |
| Android SDK | `D:\Android\Sdk` | 保留可用设置 |
| 已有模拟器 | `Pixel_6_API_33` | 先使用这一台 |
| 可选的全新练习工程 | `D:\AndroidProjects\BMIPractice` | 练“从 New Project 开始”时再新建 |

本文说的“**工程根目录**”，是你实际打开的那一个工程目录。它下面直接有 `app`、`gradle`、`settings.gradle` 或 `settings.gradle.kts` 等内容。不要把 `app` 文件夹、`app/src/main` 文件夹、GitHub 参考仓库当成工程根目录。

选择一条路线：

- **继续现有工程：** 确认 Android Studio 标题和左侧项目是 `MyApplication`，直接去第 4 节识别目录，再做第 7 节检查。
- **练习完整新建：** 从第 1 节操作，使用 `D:\AndroidProjects\BMIPractice`。
- **当前默认工程也运行不了：** 先完成本篇排错；不要同时加入一大批 BMI 文件。

### 本篇的终点

你可以从零建立工程，找到 Java 和 XML，运行到模拟器，并改变界面上一处文字。BMI 计算从[第 02 篇](02-basic-bmi-step-by-step.md)开始。

## 1. 打开 New Project 向导

菜单名称会随 Android Studio 版本变化。判断模板是否正确，最终看它是否生成 **`MainActivity.java` 和 `res/layout/activity_main.xml`**，而不是只看模板卡片的名字。[官方：创建工程](https://developer.android.com/studio/projects/create-project)

### 1.1 已经打开 Android Studio 工程时

1. 点击顶部菜单 **File**。检查点：展开文件菜单。
2. 指向 **New**。检查点：出现新建子菜单。
3. 点击 **New Project**。检查点：出现模板选择窗口。

如果新版界面把菜单藏起来，先点击窗口左上角的主菜单按钮，再执行上面三个操作。

### 1.2 停留在 Welcome to Android Studio 时

1. 点击 **New Project**。检查点：出现模板选择窗口。

无需先创建一个普通文件夹，再把文件夹当成 Android 工程打开。

## 2. 选对 Java/XML 模板

### 2.1 新版 Android Studio

1. 点击模板分类 **Phone and Tablet**，某些版本显示 **Phone and large screens**。检查点：右侧是手机/平板模板。
2. 点击 **Empty Views Activity**。检查点：被选中的卡片名称包含 **Views**。
3. 点击 **Next**。检查点：进入工程信息页面。
4. 查看是否有 **Language** 选项。检查点：能选择 **Java**。

### 2.2 较旧的 Android Studio

1. 点击 **Phone and Tablet**。检查点：右侧显示手机模板。
2. 点击旧版 **Empty Activity**。检查点：下一页能选择 **Java**。
3. 点击 **Next**。检查点：进入工程信息页面。

旧版的 Empty Activity 可以是 Java/XML；新版同名模板往往对应 Compose。**如果页面只有 Kotlin/Compose 设置，没有 Java 选项，就返回上一页，选择 Views 模板。** 不要把 `.kt` 文件直接改名为 `.java`，也不要把 Compose 的 `setContent { ... }` 当成 XML 加载代码。[官方：Java 的 Empty Views Activity 示例](https://developer.android.com/codelabs/large-screens/activity-embedding)

## 3. 填写工程信息

逐项填写，不要只改 Name 后忽略自动变化的 Package name。

| 向导字段 | 本轮新练习工程填写 | 为什么 |
|---|---|---|
| Name | `BMIPractice` | Android Studio 中的工程名称 |
| Package name | `com.example.myapplication` | 与本系列新示例源码保持一致 |
| Save location | `D:\AndroidProjects\BMIPractice` | 新练习工程的位置 |
| Language | **Java** | 本课程使用 Java 源文件 |
| Minimum SDK | **API 24** | 本系列练习的最低版本；真实题目有指定时按题目 |
| Build configuration language | 保留向导的可用默认值 | Groovy 和 Kotlin DSL 都能构建 Java 应用 |

1. 点击 **Name** 输入框。检查点：光标位于工程名称里。
2. 输入 `BMIPractice`。检查点：Name 完整显示这个名称。
3. 点击 **Package name** 输入框。检查点：光标位于包名里。
4. 输入 `com.example.myapplication`。检查点：最后一段是 `myapplication`，不是向导自动生成的 `bmipractice`。
5. 点击 **Save location** 输入框。检查点：光标位于保存路径里。
6. 输入 `D:\AndroidProjects\BMIPractice`。检查点：不会覆盖你现有的 MyApplication 工程。
7. 打开 **Language** 下拉框。检查点：看到 Java 选项。
8. 选择 **Java**。检查点：Language 显示 Java。
9. 打开 **Minimum SDK** 下拉框。检查点：看到 API 等级。
10. 选择 **API 24**。检查点：通常同时显示 Android 7.0。
11. 点击 **Finish**。检查点：Android Studio 打开新工程并开始初始化。
12. 等待底部 Gradle/Indexing 进度结束。检查点：没有仍在运行的初始同步任务。

`.gradle.kts` 中的“Kotlin”指构建脚本语法，**不表示你的应用一定是 Kotlin**。Java 应用可以使用 `build.gradle.kts`。

### 如果遇到下载、SDK 或同步提示

先读提示中缺少的具体组件。不要同时更改插件版本、Gradle 版本、JDK、SDK 和依赖版本。详见[第 05 篇的同步排错](05-android-studio-buttons.md)。

本系列附带的完整示例保留了旧作业兼容配置：AGP 7.3.1、Gradle 7.4、compile/target SDK 32、min SDK 24。**这是示例工程的一组配置，不是要求你把所有新版工程降级到这一组。** 你已经成功运行的向导配置优先保留。

## 4. 把左侧目录切换到看得懂的视图

Android Studio 左侧有两种常用显示方式：**Android** 是按用途整理后的视图，**Project** 更接近磁盘上的真实目录。两者显示同一份项目，切换不会复制或移动文件。[官方：Android Studio 界面](https://developer.android.com/studio/intro/user-interface)

### 4.1 打开 Project 工具窗口

1. 点击 **View**。检查点：菜单展开。
2. 指向 **Tool Windows**。检查点：出现工具窗口列表。
3. 点击 **Project**。检查点：左侧出现项目树。

Windows 默认快捷键是 `Alt + 1`。如果你的键位配置不同，以菜单操作为准。

### 4.2 切换到 Project 视图

1. 点击左侧项目树顶部的视图下拉框。检查点：列表中包含 Android、Project 等选项。
2. 选择 **Project**。检查点：能看到真实的 `app`、`gradle` 等目录。
3. 展开工程根目录。检查点：看到 `app`。
4. 展开 `app`。检查点：看到 `src`。
5. 展开 `src`。检查点：看到 `main`、可能还有 `test` 和 `androidTest`。
6. 展开 `main`。检查点：看到 `java`、`res`、`AndroidManifest.xml`。
7. 展开 `java`。检查点：看到包名或其组成目录。
8. 展开到 `com/example/myapplication`。检查点：看到 `MainActivity.java`。
9. 展开 `res/layout`。检查点：看到 `activity_main.xml`。

**本系列的应用代码放在 `src/main`。** `src/test` 和 `src/androidTest` 是测试源码位置，不是本轮放 MainActivity 的位置。

### 4.3 切换到 Android 视图

1. 点击同一个视图下拉框。检查点：下拉列表展开。
2. 选择 **Android**。检查点：常见分组变成 manifests、java 或 kotlin+java、res、Gradle Scripts。
3. 展开 **java** 或 **kotlin+java**。检查点：找到不带 `(test)`、`(androidTest)` 的 `com.example.myapplication`。
4. 展开 **res → layout**。检查点：找到 `activity_main.xml`。

在 Android 视图里，默认和横屏的同名 XML 有时会归到同一组，中文字符串也可能按资源分组显示。**要确认真实目录，切回 Project 视图。**

## 5. 记住这六个位置

下面以你当前可用工程为例。若你在新练习工程操作，只把前面的工程根目录换成 `D:\AndroidProjects\BMIPractice`，后面部分不变。

| 内容 | 当前工程的准确目标路径 | 用途 |
|---|---|---|
| 主页面 Java | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\java\com\example\myapplication\MainActivity.java` | 页面初始化、按钮事件、输入读取 |
| 主页面 XML | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\res\layout\activity_main.xml` | 控件排列、ID、文字引用 |
| 默认字符串 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\res\values\strings.xml` | 默认文字资源 |
| 应用清单 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\AndroidManifest.xml` | 页面登记、启动入口、主题 |
| App 模块配置 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\build.gradle` 或 `build.gradle.kts` | namespace、applicationId、SDK、依赖 |
| SDK 本机路径 | `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\local.properties` | 本机 SDK 路径；不是 Java 代码 |

不要编辑 `app/build/generated` 下自动生成的 `R` 文件，也不要修改 `app/build/intermediates` 中的 XML 来修复自己的源代码。源文件在 `app/src/main`。

### 三个名字为什么不一定一样

| 名字 | 示例 | 影响 |
|---|---|---|
| 工程名 | `BMIPractice` | 文件夹、IDE 项目显示 |
| Java package / namespace | `com.example.myapplication` | Java 类和本模块资源的组织 |
| applicationId | 默认可能也是 `com.example.myapplication` | 设备识别安装的是哪个 App |

本系列为了降低初学负担，Java package 和 namespace 使用同一个值。不要把“修改工程名称”误认为“所有包名自动安全修改”。[官方：namespace 与 applicationId](https://developer.android.com/build/configure-app-module)

## 6. 打开模拟器

你已有 `Pixel_6_API_33`，优先启动它，不必为了 BMI 再下载另一个镜像。

1. 点击 **View**。检查点：菜单展开。
2. 指向 **Tool Windows**。检查点：出现工具窗口列表。
3. 点击 **Device Manager**。检查点：出现设备列表。
4. 找到 `Pixel_6_API_33`。检查点：设备名称对应你已有的 AVD。
5. 点击这一行的启动三角形。检查点：模拟器开始启动。
6. 等待 Android 桌面或锁屏出现。检查点：不是一直停留在启动标志。
7. 如果出现锁屏，在模拟器中向上滑动解锁。检查点：可以进入系统桌面。

旧版也可能从 **Tools → AVD Manager** 或 **Tools → Device Manager** 进入。新版 Device Manager 的创建入口可能是 **+ → Create Virtual Device**。[官方：管理虚拟设备](https://developer.android.com/studio/run/managing-avds)

如果列表中没有该名称，先到[第 05 篇](05-android-studio-buttons.md)检查实际 SDK 和 AVD 列表。不要对同一个已运行的 AVD 重复启动第二个进程。

## 7. 第一次 Run：先证明空工程成立

1. 点击顶部运行配置下拉框。检查点：可以选择模块配置。
2. 选择 **app**。检查点：当前运行配置显示 app。
3. 点击旁边的目标设备下拉框。检查点：看到已启动的模拟器。
4. 选择 `Pixel_6_API_33` 对应的运行设备。检查点：目标不是 No Devices。
5. 点击绿色三角形 **Run**。检查点：底部开始构建和安装。
6. 等待构建与安装结束。检查点：模拟器出现新 App 的模板页面，可能有 Hello World!。
7. 查看底部 **Build** 窗口。检查点：没有导致构建失败的红色错误。

也可以使用 **Run → Run 'app'** 或 Windows 默认 `Shift + F10`。Run 通常会完成构建、安装和启动；仅点击 Build 不保证模拟器会自动打开 App。[官方：构建与运行](https://developer.android.com/studio/run)

**检查点 A：能从 New Project 到模拟器中的默认 App。**

如果失败，按现象选下一步：

| 现象 | 下一步 |
|---|---|
| Sync 还没结束或失败 | [第 05 篇：Sync](05-android-studio-buttons.md) |
| Java/XML 编译失败 | [第 05 篇：Build 错误](05-android-studio-buttons.md) |
| No Devices / 模拟器没出现 | [第 05 篇：Device Manager 与命令行](05-android-studio-buttons.md) |
| App 一打开就退出 | [第 05 篇：Logcat](05-android-studio-buttons.md) |
| 运行的是之前另一个 App | 检查当前工程、app 运行配置、applicationId 和目标设备 |

## 8. 做一次最小修改：确认“我改这里，界面那里变”

这一小节使用向导生成的默认 XML，不要求先粘贴完整 BMI。

1. 在左侧打开 `app/src/main/res/layout/activity_main.xml`。检查点：编辑器标签页显示该文件名。
2. 点击编辑器右上方 **Code**。检查点：看到以 `<` 开头的 XML 文本，不只是设计预览。
3. 在当前文件按 `Ctrl + F`。检查点：出现文件内搜索框。
4. 搜索 `Hello World`。检查点：如果模板包含这段文字，会定位到对应 TextView。
5. 将这段文字改为 `BMI practice`。检查点：只改属性值，没有删掉引号和标签。
6. 按 `Ctrl + S`。检查点：文件保存。
7. 点击 **Run**。检查点：模拟器重新展示页面。
8. 查看文字。检查点：显示 BMI practice。

如果模板没有 Hello World，不要为了寻找它改别的工程。可以先识别现有 `TextView` 的 `android:text`，或直接进入第 02 篇建立完整输入页。

这里暂用一处硬编码文字，是为了观察修改与结果的对应关系。下一篇的正式 BMI 用 `@string/...` 连接字符串资源。IDE 提示“应放入 strings”的黄色建议，不等于编译失败。

### 读懂两句关键代码

打开 `MainActivity.java`，找到类似：

~~~java
setContentView(R.layout.activity_main);
~~~

它表示“这个 Activity 使用名为 activity_main 的布局”。对应文件是 `res/layout/activity_main.xml`。

后面看到类似：

~~~java
findViewById(R.id.main)
~~~

这是“在当前已加载的布局里查找指定 ID 的控件”。若你整份换掉 XML，却保留了引用旧 ID 的生成代码，就可能出错。因此第 02 篇会让新的 MainActivity 与新的 XML 成套替换。

## 9. 可选：让两个练习工程在模拟器上同时保留

**继续现有 MyApplication、准备逐步升级同一个 App 时，不需要做这一节。**

如果两个工程的 applicationId 相同，Run 新工程可能更新设备上的同一个 App。只有你确实想保留两个独立练习 App 时，才给新工程一个不同的 applicationId。

1. 在新练习工程打开 `app/build.gradle` 或 `app/build.gradle.kts`。检查点：文件位于 app 模块。
2. 找到 `defaultConfig`。检查点：其中有 applicationId。
3. 只修改 applicationId 为 `com.example.myapplication.practice`。检查点：namespace 和 Java package 仍是 `com.example.myapplication`。
4. 点击上方 **Sync Now**。检查点：同步成功。
5. 点击 **Run**。检查点：设备上出现具有独立安装身份的练习 App。

Groovy：

~~~groovy
applicationId "com.example.myapplication.practice"
~~~

Kotlin DSL：

~~~kotlin
applicationId = "com.example.myapplication.practice"
~~~

不要把两种语法同时粘贴进去。也不要只改 namespace 来尝试制造第二个安装身份。

## 10. 什么时候需要 Sync，什么时候直接 Run

| 你刚才修改了什么 | 接下来做什么 |
|---|---|
| Java 方法、变量、按钮事件 | 保存，然后 Build 或 Run |
| 布局、strings、menu、Manifest | 保存，然后 Build 或 Run |
| app/build.gradle 中的依赖或配置 | Sync 成功后 Build/Run |
| settings.gradle、插件、Gradle wrapper | Sync；根据错误核对整组版本 |
| 仅打开了一个源码网页 | 不需要在 Android Studio Sync |
| 仅改了一处文字 | 无需先 Clean/Rebuild 整个项目 |

Build 菜单旧版常叫 **Make Project**；较新版使用 **Assemble Project**，还可能有 **Build 'app' Run Configuration**。这些名称变化已在 Android 官方发布说明中记录，不代表你的项目坏了。[官方：Build 菜单变化](https://developer.android.com/studio/releases/past-releases/as-meerkat-release-notes)

## 11. 第一轮验收与下一步

请实际完成以下项目：

- [ ] 我知道当前打开的是 MyApplication 还是 BMIPractice。
- [ ] 我能在 Project 视图定位 `app/src/main/java` 和 `app/src/main/res`。
- [ ] 我能说出 MainActivity.java 与 activity_main.xml 的不同职责。
- [ ] 我确认应用代码是 Java，布局是 XML。
- [ ] 我能启动已有的 Pixel_6_API_33。
- [ ] 我能用 Run 启动默认 App。
- [ ] 我能改一处文字并在模拟器看到变化。
- [ ] 我没有为本教程无条件覆盖已运行成功的 Gradle 配置。

下一步打开[02｜基础 BMI 逐步搭建](02-basic-bmi-step-by-step.md)。那一篇会从每一个文件的网页来源、创建菜单、准确目标路径开始，建立“输入 → 校验 → Intent → 报告 → 计算模型”的完整链路。

## 官方资料与核对范围

本篇按 Android 官方文档核对模板、资源、运行和版本差异。具体按钮位置以你安装的 Android Studio 为准；文件路径和新示例之间的对应关系以本仓库为准。

- [创建工程](https://developer.android.com/studio/projects/create-project)
- [Empty Views Activity 的 Java 示例](https://developer.android.com/codelabs/large-screens/activity-embedding)
- [Android Studio 界面](https://developer.android.com/studio/intro/user-interface)
- [配置 app 模块、namespace 与 applicationId](https://developer.android.com/build/configure-app-module)
- [构建与运行](https://developer.android.com/studio/run)
- [创建与管理 AVD](https://developer.android.com/studio/run/managing-avds)
- [Java/JDK 版本与 Gradle 设置](https://developer.android.com/build/jdks)
- [Meerkat 的 Build 菜单改名说明](https://developer.android.com/studio/releases/past-releases/as-meerkat-release-notes)

