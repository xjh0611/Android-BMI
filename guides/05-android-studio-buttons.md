# 05｜Android Studio 按钮、窗口、命令行与错误定位

> **用途：考前操作练习。** 适用 Java/XML 工程。本文使用你当前的 `D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication`、SDK `D:\Android\Sdk` 和 AVD `Pixel_6_API_33`。考试遵守老师最新规则，不使用 IDE 内置 AI、AI 搜索答案或外部协助。

[首页](../README.md) · [新建工程](01-new-project.md) · [基础 BMI](02-basic-bmi-step-by-step.md) · [增强 BMI](03-enhanced-bmi-step-by-step.md)

## 0. 先判断你卡在哪一步

| 现在的现象 | 先看本篇哪一节 | 不要先做什么 |
|---|---|---|
| 修改 build.gradle 后出现 Sync Now | 第 2 节 | 不用先改所有 Java |
| 编译出现红色错误，App 尚未安装 | 第 3、11 节 | 不用先盯 Logcat |
| 构建成功，但手机没有 App 页面 | 第 4、6 节 | 不要把 Build 当作 Run |
| App 打开后闪退 | 第 9 节 | 不要只截图最后的 Gradle 行 |
| App 不崩溃，但数值或页面不对 | 第 10、12 节 | 不要先 Clean 全项目 |
| 需要交 APK | 第 5 节 | 不要只找桌面上的 App 图标 |
| 模拟器打不开 | 第 6—8 节 | 不要重复启动同一个 AVD |
| 终端命令无法执行 | 第 8 节 | 不要混用 CMD 和 PowerShell 语法 |

## 1. 最常用按钮与快捷键

下表是 Windows 默认键位；自定义 Keymap、键盘 Fn 设置可能影响实际按键。找不到按钮时按菜单路径操作。[官方：快捷键](https://developer.android.com/studio/intro/keyboard-shortcuts)

| 目的 | 菜单/按钮 | 常见快捷键 | 你应看到的结果 |
|---|---|---|---|
| 看项目目录 | View → Tool Windows → Project | `Alt + 1` | 左侧项目树出现 |
| 查找一个类 | Navigate → Class | `Ctrl + N` | 输入 MainActivity 可定位类 |
| 查找一个文件 | Navigate → File | `Ctrl + Shift + N` | 输入 activity_report.xml 可定位文件 |
| 搜索当前文件 | Edit → Find → Find | `Ctrl + F` | 当前编辑器搜索框 |
| 搜索整个工程 | Edit → Find → Find in Files | `Ctrl + Shift + F` | 跨文件搜索结果 |
| 搜索 IDE 操作 | Help → Find Action | `Ctrl + Shift + A` | 可搜索 Sync、Device Manager 等操作 |
| 保存 | File → Save All | `Ctrl + S` 常用于保存 | 编辑内容写入文件 |
| 构建 | Build 菜单中的 Make/Assemble/Build 配置 | `Ctrl + F9` | Build 窗口出现结果 |
| 构建、安装、启动 | Run → Run 'app'，绿色三角形 | `Shift + F10` | 模拟器启动 App |
| 调试启动 | Run → Debug 'app'，调试按钮 | `Shift + F9` | 可在断点暂停 |
| 单步跳过当前语句 | Debug 窗口 Step Over | `F8` | 执行当前行，移动到下一行 |
| 进入被调用方法 | Step Into | `F7` | 进入方法内部 |
| 继续执行 | Resume Program | `F9` | 执行到下一断点或正常运行 |
| 下一个代码错误 | 编辑器错误导航 | `F2` | 光标定位下一错误 |

**Run、Debug、Apply Changes 是不同操作。** 本系列从零练习优先用 Run；修改布局、Manifest、初始化逻辑后也先完整 Run，不依赖热替换判断结果。

## 2. Sync Now：什么时候点，怎样点

### 2.1 Sync 做什么

Sync 让 Android Studio 重新读取 Gradle 配置、模块、依赖和相关构建信息。它不是“把代码上传到哪里”，也不等于启动 App。

通常需要 Sync 的改动：

- `app/build.gradle` 或 `app/build.gradle.kts` 中的依赖、SDK、applicationId。
- 根目录插件配置、`settings.gradle` 或 `settings.gradle.kts`。
- Gradle wrapper 配置。
- 某些版本目录 `gradle/libs.versions.toml` 中影响构建的配置。

仅修改 Java、XML、strings、menu、Manifest 后，一般保存并 Build/Run 即可。

### 2.2 从提示栏同步

1. 打开你修改过的 Gradle 文件。检查点：编辑器上方可能有“Gradle files have changed”提示。
2. 点击 **Sync Now**。检查点：底部出现同步进度。
3. 等待同步结束。检查点：不再有失败提示。
4. 打开 **Build** 窗口检查结果。检查点：同步没有因某个组件缺失或版本不兼容中止。

### 2.3 没有 Sync Now 提示栏

1. 点击 **File**。检查点：文件菜单展开。
2. 点击 **Sync Project with Gradle Files**。检查点：同步开始。

若菜单里暂时找不到：

1. 按 `Ctrl + Shift + A`。检查点：出现 Find Action。
2. 输入 `Sync Project with Gradle Files`。检查点：结果中出现对应操作。
3. 选择该操作。检查点：开始同步。

### 2.4 同步失败时怎样取出真正错误

1. 点击底部 **Build**，或通过 **View → Tool Windows → Build** 打开。检查点：看到任务树和输出。
2. 选择失败的同步任务。检查点：右侧显示具体信息。
3. 展开最早出现的失败节点。检查点：能读到组件名、版本号或路径。
4. 记录第一条说明原因的错误。检查点：不是只有“BUILD FAILED”四个字。
5. 按下表修正对应项目。检查点：一次只处理一类原因。

| 具体错误 | 先核对 |
|---|---|
| SDK location not found | SDK Manager 中的实际路径、工程 local.properties |
| Failed to find Platform SDK / android-XX | compileSdk 对应平台是否安装 |
| Could not resolve / Could not find 某依赖 | 依赖坐标、仓库、网络和缓存；不要随手改一串版本 |
| Android Gradle plugin requires Java XX | 当前项目 AGP 与 Gradle JDK 是否匹配 |
| Unsupported class file major version | Gradle 与运行它的 JDK 是否相容 |
| Unexpected tokens / expecting ... | 是否把 Groovy 语法粘进 .kts，或反过来 |
| Namespace not specified | app 模块中是否按当前 AGP 语法配置 namespace |
| Minimum supported Gradle version is ... | Gradle wrapper 与当前 AGP 的配对关系 |

**保留可运行环境。** 新示例中的 AGP 7.3.1/Gradle 7.4 是旧兼容配置；不要为了照抄示例覆盖一个已经成功构建的新版项目。

## 3. Build、Make、Assemble：把源代码编译出来

### 3.1 旧版 Android Studio

1. 点击 **Build**。检查点：构建菜单展开。
2. 点击 **Make Project**。检查点：底部开始编译。
3. 等待任务结束。检查点：看到成功信息或具体错误。

### 3.2 新版 Android Studio

1. 点击 **Build**。检查点：构建菜单展开。
2. 点击 **Assemble Project**，或只构建当前配置时选择 **Build 'app' Run Configuration**。检查点：开始构建对应模块。
3. 等待任务结束。检查点：Build 窗口显示构建结果。

较新版已将 Make Project 改名为 Assemble Project，并调整了 Ctrl+F9 的默认构建动作。**菜单名字不一样可以正常操作，不需要回退 IDE。** [官方：菜单更名](https://developer.android.com/studio/releases/past-releases/as-meerkat-release-notes)

### 3.3 构建成功说明了什么

构建成功说明当前源代码、资源和构建配置通过了这次构建流程。它不证明：

- 点击按钮后的行为一定正确。
- Intent 中的数据类型一定符合你的预期。
- BMI 公式、单位或分类边界一定正确。
- 数据库插入或筛选一定符合题意。
- APK 已经启动在你指定的模拟器上。

下一步通常是 Run 并输入具体样例。

### 3.4 什么时候才考虑 Clean

Clean 会删除构建生成的中间结果，需要重新生成。它不会替你补齐 strings，也不会修正 Java 语法。

只有在错误明确指向陈旧构建产物、文件已修正但结果仍异常等情况下再考虑 Clean。正常改代码后直接 Build/Run，不把 Clean 当成每一步的固定动作。

## 4. Run：选 app、选设备、点三角形

1. 点击顶部运行配置下拉框。检查点：看到 `app`。
2. 选择 `app`。检查点：当前配置不是测试类或其他模块。
3. 点击目标设备下拉框。检查点：看到已运行的 AVD。
4. 选择 `Pixel_6_API_33` 对应设备。检查点：不再显示 No Devices。
5. 点击绿色 **Run** 三角形。检查点：开始构建、安装、启动。
6. 等待模拟器出现 App 页面。检查点：看到本轮的新页面，而非仅 Android 桌面。

如果工具栏没有 Run 配置：

1. 等待 Gradle Sync 完成。检查点：工程模块被识别。
2. 确认打开的是含 `settings.gradle` 的工程根目录。检查点：不是只打开 app/src/main。
3. 打开 **Run → Edit Configurations**。检查点：查看是否已有 Android App 的 app 配置。
4. 若确实没有，新增 **Android App** 配置并选择 app 模块。检查点：运行目标对应当前模块。

[官方：构建与运行](https://developer.android.com/studio/run)

## 5. 生成并找到 APK

**Run 成功不等于你已经准备好符合提交要求的 APK。** 要交文件时使用生成 APK 的操作或命令行 assembleDebug，并检查题目要求的是 debug 还是 release。[官方：生成 APK](https://developer.android.com/build/build-for-release)

### 5.1 旧版菜单

1. 点击 **Build**。检查点：菜单展开。
2. 指向 **Build Bundle(s) / APK(s)**。检查点：出现子菜单。
3. 点击 **Build APK(s)**。检查点：开始生成。
4. 等待成功通知。检查点：通知里通常有 **locate** 链接。
5. 点击 **locate**。检查点：文件管理器打开输出目录。

### 5.2 新版菜单

1. 点击 **Build**。检查点：菜单展开。
2. 指向 **Generate Bundle(s) / APK(s)**。检查点：出现子菜单。
3. 点击 **Generate APK(s)**。检查点：开始生成。
4. 等待成功通知。检查点：可定位生成的 APK。

### 5.3 本系列常见输出位置

当前 MyApplication 的标准 debug 构建：

`D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\build\outputs\apk\debug\app-debug.apk`

新练习工程：

`D:\AndroidProjects\BMIPractice\app\build\outputs\apk\debug\app-debug.apk`

以上对应没有 product flavor 的普通 app 模块。若你添加了 flavor 或改变模块名，输出子目录会变化。

打开文件所在目录，检查修改时间和本次构建对应。只给旧 APK 改名，不会让里面自动包含最新代码。签名 release APK 的流程与 debug APK 不同；按老师的提交要求选择。

## 6. SDK Manager 与 Device Manager

### 6.1 看清 SDK 路径

1. 点击 **Tools → SDK Manager**。检查点：打开 Android SDK 设置页。
2. 查看 **Android SDK Location**。检查点：你的现有环境应对应 `D:\Android\Sdk`。
3. 查看 **SDK Platforms** 标签。检查点：确认项目 compileSdk 对应的平台。
4. 查看 **SDK Tools** 标签。检查点：能查看 Android SDK Platform-Tools、Build-Tools、Emulator 等组件。

某些版本通过 **File → Settings → Languages & Frameworks → Android SDK** 或旧版 **Appearance & Behavior → System Settings → Android SDK** 打开；也可在 Settings 搜索框输入 Android SDK。[官方：SDK Manager](https://developer.android.com/studio/intro/update)

**compileSdk、targetSdk、minSdk、AVD API 是四件事。** 例如旧示例 compileSdk 32，在 API 33 的模拟器上运行，并不要求把所有数字都改成 33。

### 6.2 local.properties 如何填写

仅当错误明确提示 SDK 路径缺失时检查工程根目录的 `local.properties`。你的路径可以写为：

~~~properties
sdk.dir=D:/Android/Sdk
~~~

这是本机配置。网页示例不应把另一台电脑的 SDK 路径强行替代你的路径。

### 6.3 启动已有 AVD

1. 打开 **View → Tool Windows → Device Manager**。检查点：出现设备列表。
2. 找到 `Pixel_6_API_33`。检查点：确认它不是另一个 API 或另一个用户配置。
3. 点击该行的启动按钮。检查点：模拟器开始启动。
4. 等待到系统桌面。检查点：设备可以接受触摸和输入。
5. 回到 Run 的设备下拉框。检查点：能选择这个运行中的设备。

### 6.4 没有 AVD 时创建

1. 在 Device Manager 点击 **+** 或 **Create Device**。检查点：出现创建入口。
2. 选择 **Create Virtual Device**。检查点：打开硬件配置列表。
3. 选择 **Phone → Pixel 6**。检查点：右侧显示设备信息。
4. 点击 **Next**。检查点：显示系统镜像列表。
5. 选择已安装且符合练习要求的 **API 33** 镜像。检查点：镜像可继续使用；如缺失先按实际环境安装。
6. 点击 **Next**。检查点：出现 AVD 最终配置。
7. 将 AVD Name 设为 `Pixel_6_API_33`，或记录实际名称。检查点：名称与后续命令对应。
8. 点击 **Finish**。检查点：设备出现在列表。
9. 点击启动按钮。检查点：系统能启动。

实验室考试使用实验室已准备的组件及允许的操作。允许浏览网页，不等于可临时假定任意系统镜像、构建依赖都能安装成功。

### 6.5 Cold Boot 与 Wipe Data 的区别

- **Cold Boot Now：** 不载入原快速启动快照，重新启动虚拟设备；适合检查快照导致的启动问题。
- **Wipe Data：** 重置该模拟器的数据，会移除其中 App 数据。验证持久化时不要把它当成普通重启。

先尝试正常关闭再启动；确有快照问题再 Cold Boot。无需一遇到代码错误就 Wipe Data。

## 7. 检查 Gradle JDK，不要只看 Java 代码版本

1. 点击 **File → Settings**。检查点：打开设置窗口。
2. 展开 **Build, Execution, Deployment**。检查点：看到 Build Tools。
3. 展开 **Build Tools**。检查点：看到 Gradle。
4. 点击 **Gradle**。检查点：看到 Gradle JDK 设置，具体新版可能显示 JVM criteria 配置。
5. 记录当前 JDK。检查点：知道实际是 11、17、21 或其他版本。

旧示例 AGP 7.3.x 的官方最低 JDK 是 11，最低 Gradle 是 7.4；“最低 11”不表示任意更高 JDK 都能配旧 Gradle。要同时核对 Gradle 的 Java 兼容范围。**保持你已经成功构建的配对，只有明确出现版本错误时再改。** [AGP 7.3 兼容表](https://developer.android.com/build/releases/agp-7-3-0-release-notes) · [Gradle 官方兼容表](https://docs.gradle.org/current/userguide/compatibility.html)

`sourceCompatibility JavaVersion.VERSION_1_8` 是代码语言级别，和“运行 Gradle 的 JDK 必须是哪一版”不是同一个设置。

Android Studio 按钮使用的 JDK 与终端中的 JAVA_HOME/PATH 可能不同。若 IDE 构建成功而终端失败，先核对两边实际 JDK，不要先改业务代码。[官方：Android 构建中的 Java 版本](https://developer.android.com/build/jdks)

## 8. CMD 和 PowerShell：按你当前窗口选择一组

### 8.1 怎么辨认

- CMD 常见提示符：`C:\Users\...>`。
- PowerShell 常见提示符：`PS C:\Users\...>`。
- Android Studio 的 Terminal 可能使用其中任意一个；看提示符，不看窗口名称猜测。

### 8.2 CMD：列出 AVD

1. 按 `Win + R`。检查点：打开运行窗口。
2. 输入 `cmd`。检查点：文本框显示 cmd。
3. 按回车。检查点：出现命令提示符。
4. 输入下面一行并回车。检查点：输出 AVD 名称。

~~~cmd
"D:\Android\Sdk\emulator\emulator.exe" -list-avds
~~~

只有列表确实包含 `Pixel_6_API_33`，才使用下面这个名称。若它已经运行，不要重复启动。

~~~cmd
"D:\Android\Sdk\emulator\emulator.exe" -avd "Pixel_6_API_33" -no-snapshot-load
~~~

保持这个窗口运行。在另一个 CMD 窗口检查设备：

~~~cmd
"D:\Android\Sdk\platform-tools\adb.exe" devices
~~~

预期出现类似：

~~~text
List of devices attached
emulator-5554    device
~~~

编号不一定是 5554；重点是状态为 `device`。`offline` 表示当前连接尚不可用，空列表表示未发现设备。

### 8.3 PowerShell：相同操作

带引号的可执行文件路径前需要调用运算符 `&`：

~~~powershell
& "D:\Android\Sdk\emulator\emulator.exe" -list-avds
~~~

~~~powershell
& "D:\Android\Sdk\emulator\emulator.exe" -avd "Pixel_6_API_33" -no-snapshot-load
~~~

~~~powershell
& "D:\Android\Sdk\platform-tools\adb.exe" devices
~~~

这是针对你已有 SDK 的备用操作。[官方：Emulator 命令行](https://developer.android.com/studio/run/emulator-commandline) · [官方：adb](https://developer.android.com/tools/adb)

### 8.4 CMD：构建当前 MyApplication

先进入工程根目录：

~~~cmd
cd /d "D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication"
~~~

检查目录中有 wrapper：

~~~cmd
dir gradlew.bat
~~~

运行构建：

~~~cmd
gradlew.bat assembleDebug
~~~

检查实际 Gradle/JVM：

~~~cmd
gradlew.bat --version
~~~

如果需要更完整的失败堆栈：

~~~cmd
gradlew.bat assembleDebug --stacktrace
~~~

### 8.5 PowerShell：构建当前 MyApplication

~~~powershell
Set-Location "D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication"
~~~

~~~powershell
Get-Item .\gradlew.bat
~~~

~~~powershell
.\gradlew.bat assembleDebug
~~~

~~~powershell
.\gradlew.bat --version
~~~

~~~powershell
.\gradlew.bat assembleDebug --stacktrace
~~~

如果实际工程是 `D:\AndroidProjects\BMIPractice`，只替换进入目录那一行。不要把根目录路径、Java 文件路径和 APK 输出路径混用。[官方：命令行构建](https://developer.android.com/build/building-cmdline)

### 8.6 常见命令行错误

| 错误 | 意味着什么 | 下一步 |
|---|---|---|
| gradlew.bat 不是内部或外部命令 | 当前目录不是工程根目录，或 wrapper 文件缺失 | 先 dir gradlew.bat |
| PowerShell 找不到 gradlew.bat | 未写当前目录前缀，或目录不对 | 用 .\gradlew.bat |
| 引号路径被当成普通文字 | PowerShell 没有调用它 | 在前面加 & |
| JAVA_HOME is not set | 终端没有配置可用 JDK | 核对 IDE 使用的 JDK，再配置终端 |
| Could not find or load GradleWrapperMain | wrapper JAR 缺失/损坏 | 核对 gradle/wrapper；不要只复制一个 gradlew.bat |
| emulator 名称不存在 | 命令中的 AVD 名称和实际不符 | 重新运行 -list-avds |

## 9. Logcat：App 闪退时看这里

Logcat 显示设备上的日志和异常。编译失败时尚未运行应用，应先看 Build；运行后崩溃才重点看 Logcat。[官方：Logcat](https://developer.android.com/studio/debug/logcat)

### 9.1 打开并限定当前应用

1. 点击 **View → Tool Windows → Logcat**。检查点：出现日志窗口。
2. 选择当前运行的模拟器。检查点：设备与 Run 目标一致。
3. 选择当前 App 进程，或使用新版查询框。检查点：不会只看到别的 App。
4. 若使用新版查询框，输入下面条件。检查点：保留本 App 的错误及更严重日志。

~~~text
package:com.example.myapplication level:ERROR
~~~

如果你在第 01 篇改了 applicationId 为 `com.example.myapplication.practice`，这里也改成那个实际安装身份。Java package 不一定等于日志中的 App 包名。

旧版没有这类查询框时，使用进程下拉框、**Show only selected application** 和 Error 级别筛选。

### 9.2 重现并读错误

1. 点击 Run 重新启动 App。检查点：能够重现刚才的路径。
2. 执行导致闪退的那一个操作。检查点：Logcat 出现新的异常。
3. 找到 `FATAL EXCEPTION`。检查点：看到本次崩溃线程和异常类型。
4. 找到相关 `Caused by`。检查点：看到更具体的根因，可能有多层。
5. 找到第一个指向你自己源文件的行，例如 `ReportActivity.java:42`。检查点：不是只停留在 android.framework 类。
6. 点击该文件行。检查点：编辑器跳转到相应源码。
7. 检查这一行涉及的变量、资源或页面。检查点：能说出是哪一个对象为空、类型不符或页面未注册。

不要只复制“Unable to start activity”这一句；它通常还没有说明最终原因。

### 9.3 新手最常遇到的异常

| 异常/信息 | 优先检查 |
|---|---|
| NullPointerException，发生在 setText/setOnClickListener | 是否先 setContentView；ID 是否在当前布局；横屏布局是否漏控件 |
| NumberFormatException | 空输入、非数字输入、错误小数格式是否先处理 |
| ActivityNotFoundException | Manifest 中有无目标 Activity；Intent 指向哪个类 |
| ClassCastException | XML 实际控件类型与 Java 强转/变量类型是否一致 |
| You need to use a Theme.AppCompat theme | Activity 父类与 Manifest 主题是否配套 |
| Resources$NotFoundException | 资源是否存在；是否把普通 int 直接传给 setText(int) |
| SQLiteException: no such column/table | 表结构、SQL、数据库版本与实际已安装数据库是否一致 |

例如 `textView.setText(22)` 会把 22 当作资源 ID；若想显示数字，应使用 `String.valueOf(22)` 或格式化字符串。

## 10. 用断点亲眼看 BMI 怎么计算

本节对应[基础 BmiCalculator.java](../examples/01-basic/app/src/main/java/com/example/myapplication/model/BmiCalculator.java)。

### 10.1 放一个断点

1. 在 Android Studio 打开 `app/src/main/java/com/example/myapplication/model/BmiCalculator.java`。检查点：看到 calculate 方法。
2. 找到 `double bmi = weightKg / (heightM * heightM);`。检查点：上一行已完成厘米转米。
3. 点击这一行左边的行号边栏。检查点：出现红点。

只在可执行代码行放断点，不要把类声明、注释或空行当作计算步骤。

### 10.2 使用 Debug 启动

1. 选择 app 运行配置。检查点：目标仍为当前应用。
2. 选择 Pixel_6_API_33。检查点：目标设备正确。
3. 点击 **Debug**，或按 `Shift + F9`。检查点：启动调试会话。
4. 在 App 输入年龄 21、身高 175、体重 68。检查点：输入框中确实有值，非仅 hint。
5. 点击计算按钮。检查点：IDE 暂停在断点，当前行高亮。
6. 查看 Variables 区域。检查点：`heightCm = 175.0`、`heightM = 1.75`、`weightKg = 68.0`。
7. 按 `F8`。检查点：执行 BMI 赋值，bmi 约为 22.2040816。
8. 按 `F9`。检查点：继续执行。

基础版 Main 为了提前校验会调用一次计算器，Report 显示时又会调用一次。因此同一个断点可能停两次。第二次停下时再按 F9，不代表 App 卡死。

### 10.3 用断点回答三个问题

- 身高从 175 变成 1.75 是在哪一行？
- 如果 Main 提前除以 100，计算器又除一次，会出现怎样的值？
- 结果两位小数是在计算器里被截断，还是在 Report 显示时格式化？

### 10.4 结束调试

1. 点击 Debug 工具栏的 Stop。检查点：调试会话结束。
2. 再点击红色断点圆点。检查点：红点消失。
3. 使用普通 Run 启动。检查点：计算过程不再暂停。

[官方：调试、断点与变量](https://developer.android.com/studio/debug)

## 11. 编译错误：按第一条有效错误修

### 11.1 大量 R 变红

1. 打开 Build 输出。检查点：找到资源编译是否先失败。
2. 找到最前面的 XML、string、drawable 具体错误。检查点：有文件名和行号。
3. 打开 `app/src/main` 下对应源文件。检查点：不是 build/intermediates 下的生成文件。
4. 修复这一处。检查点：XML 标签、资源名称或缺失内容正确。
5. 重新 Build。检查点：观察是否自动消除一批 R 错误。

不要自行创建 R.java。也不要因为自动补全推荐就误导入 `android.R`；本 App 资源通常来自你自己 namespace 下的 R。

### 11.2 XML 编辑常见坑

| 报错/现象 | 具体检查 |
|---|---|
| Premature end of file | 文件是否完全为空或复制截断 |
| 未闭合标签 | 起始标签和结束标签是否配对 |
| Content is not allowed in prolog | 是否粘入 Markdown 标记、网页标题或非 XML 内容 |
| resource string/xxx not found | 默认 values/strings.xml 是否有同名资源 |
| resource drawable/xxx not found | 资源是否真实存在；名称是否去掉扩展名引用 |
| Duplicate resources | 同一配置下是否在不同 values 文件重复声明同名资源 |
| XML 中显示 `~~~xml` 或三反引号 | 复制了文档代码围栏；只保留真实源码 |
| 横屏才崩溃 | layout-land 同名布局是否漏了 Java 要找的 ID |

### 11.3 Java 编辑常见坑

| 报错 | 检查 |
|---|---|
| public class ... should be declared in a file named ... | 文件名与 public class 名是否一致 |
| package ... does not exist | 类是否放在正确包；依赖是否存在 |
| cannot find symbol BmiCalculator | 是否创建 model 包和该类；import 是否正确 |
| duplicate class | 是否同时放了基础、旧A2和增强版本的同名类 |
| ';' expected / illegal start of expression | 是否漏分号、括号，或把方法放到另一个方法里面 |
| 字符串无法转换为 double | Intent/方法参数两端类型是否一致 |
| R.id.main 不存在 | 是否换了 XML，却留下向导自动生成、引用旧 main ID 的代码 |

### 11.4 包名不是“随便改第一行”就结束

本系列新示例是 `com.example.myapplication`。旧 ULTIMATE 多数是 `com.example.bmi`。

跨套参考时需要共同检查：

- Java 的 `package` 和 `import`。
- app 模块的 namespace。
- Manifest 中的类名。
- 自定义 View 在布局 XML 里的完整类名。
- 每个文件中的资源 ID、Intent key 和数据类型。

先从同一套完整文件学起，再迁移单个功能。[旧资料的适配检查表](../ULTIMATE/EXAM_REFERENCE/34_复制模板后的适配检查表.md)

## 12. 不崩溃但结果不对：按数据流查

| 错误结果 | 第一个检查位置 |
|---|---|
| BMI 小得离谱 | cm 有没有转成 m；有没有把 175 直接平方 |
| BMI 大得离谱 | 是否重复除以 100 |
| 21/2 得到 10 | 两个操作数是否都为整数；需要时用 2.0 |
| Report 总是收到 0 | putExtra 和 get...Extra 的 key、类型是否一致 |
| 男/女切中文后规则改变 | 内部值是否错误依赖当前显示语言 |
| 分类边界差一档 | 使用 < 还是 <=；题目规定 18 岁属于哪组 |
| 更改输入后历史未变化 | 保存时机是否发生；异步成功后是否刷新 |
| 同一天多次记录只留一条 | 是否用了日期 PRIMARY KEY + 替换策略 |
| 月度统计混入别的用户 | SQL 条件是否包含当前用户 |
| 图表顺序奇怪 | 数据是否按日期排序；X 轴是日期距离还是列表位置 |

推荐在纸上写这一条路线，然后逐段核对：

**输入框文本 → 数值和单位 → 校验/公式 → Intent/状态 → 数据库 → 显示格式。**

一次修正后，用同一组样例重跑，确认变化确实由这次修改导致。

## 13. 截图与描述问题的最小模板

考前排错时，保留下面信息可以快速定位：

~~~text
当前工程：
我刚做的操作：
错误发生阶段：Sync / Build / 安装 / 启动 / 点击后 / 数值错误
第一条具体错误：
涉及文件和行号：
我的输入：
我预期看到：
实际看到：
~~~

截图尽量包含编辑器文件标签、报错窗口和完整关键行。仅拍“程序不行了”的红色横条通常不足以定位问题。

## 14. 考前真实复建检查

- [ ] 在实际练习环境从 New Project 建立 Java/XML 工程。
- [ ] 默认 App 运行成功，再加入 BMI。
- [ ] 知道 Java/XML 修改后直接 Build/Run，Gradle 修改后先 Sync。
- [ ] 能通过 Build 定位编译错误。
- [ ] 能通过 Logcat 定位运行崩溃。
- [ ] 能用断点看到 175 cm → 1.75 m → 22.20。
- [ ] 能找到当前生成的 APK。
- [ ] 知道 CMD 与 PowerShell 各自的命令写法。
- [ ] 练习条件与老师最新通知一致；不再把旧资料中的“全离线”当成当前规则。
- [ ] 资料网页访问不依赖考试时下载或克隆整个 GitHub 项目。

## 官方资料

- [Android Studio 快捷键](https://developer.android.com/studio/intro/keyboard-shortcuts)
- [构建与运行](https://developer.android.com/studio/run)
- [Build 菜单变化](https://developer.android.com/studio/releases/past-releases/as-meerkat-release-notes)
- [生成 APK](https://developer.android.com/build/build-for-release)
- [命令行构建](https://developer.android.com/build/building-cmdline)
- [SDK Manager](https://developer.android.com/studio/intro/update)
- [Device Manager 与 AVD](https://developer.android.com/studio/run/managing-avds)
- [Emulator 命令行](https://developer.android.com/studio/run/emulator-commandline)
- [adb](https://developer.android.com/tools/adb)
- [Logcat](https://developer.android.com/studio/debug/logcat)
- [调试与断点](https://developer.android.com/studio/debug)
- [构建中的 JDK](https://developer.android.com/build/jdks)
- [AGP 7.3 兼容要求](https://developer.android.com/build/releases/agp-7-3-0-release-notes)
- [Gradle 官方 Java 兼容表](https://docs.gradle.org/current/userguide/compatibility.html)

