# 06｜遇到错误时：按现象找原因，一步一步修

[回首页](../README.md) · [从零新建](01-new-project.md) · [基础 BMI](02-basic-bmi-step-by-step.md) · [按钮位置](05-android-studio-buttons.md)

本章针对 Windows、Java + XML，以及你之前使用过的 Android Studio 工程。示例电脑路径是 `D:\Android\Sdk`；实验室电脑必须以 SDK Manager 显示的真实路径为准。**先保存，再改一处，再验证；不要同时重装 Studio、升级 Gradle、删除模拟器。**

## 0. 先判断是哪一类失败

| 眼前的现象 | 第一件事 | 看本章 |
|---|---|---|
| 项目还没建立连接，Sync failed | 点底部 Build / Sync，找第一条具体错误 | 1–5 |
| Build failed，红字 XML / resource / Java | 打开 Build Output，找文件名和行号 | 6–12 |
| BUILD SUCCESSFUL，但手机没开或没连上 | 先检查设备列表和 `adb devices` | 13–16 |
| 手机打开后一闪就退出 | 打开 Logcat，找 `FATAL EXCEPTION` | 17 |
| 能打开，按钮没反应或数值不对 | 检查事件、IDs、类型和计算顺序 | 18–20 |
| 程序正常，历史/语言/旋转不对 | 检查状态来源和保存时机 | 21–24 |
| GitHub打不开或链接404 | 检查登录、分支和路径 | [上传与查阅](07-github-upload-and-reading.md) |

### 每次拿到报错，都做这五步

1. 按 `Ctrl+S` 保存当前文件。
2. 点击底部 **Build**。如果没看到：顶部 **View → Tool Windows → Build**。
3. 在左侧任务列表点失败的那一项，展开右侧文字输出。某些版本要点 **Build Output**。
4. 找第一条包含具体文件路径、行号或原因的错误。末尾 `BUILD FAILED` 只是结果。
5. 按报错定位到源文件，只修一个根因，再执行 Build。

例如 `:app:mergeDebugResources FAILED` 不是让你改 Gradle 任务；若下面出现 `app/src/main/res/menu/options_menu.xml:1:1`，先检查这个 XML。

## 1. 绿色运行三角形是灰色

**依次检查：**

1. 看底部是否还在 **Gradle Sync / Indexing / Downloading**。正在工作时先等完成。
2. 若已经出现 **Sync failed**，先修 Sync 的具体错误。
3. 顶部运行配置应选 **app**。如果不是，点下拉框选择 `app`。
4. 顶部设备框应选一个已启动设备。没有设备时去 **Tools → Device Manager** 启动。
5. 确认打开的是工程根目录：该目录应同时有 `settings.gradle` 或 `.kts`、`app`、`gradlew.bat`。不要只打开 `app/src/main/java`。
6. 若根目录正确且 Sync 成功，点 **Run → Edit Configurations**。应有 **Android App** 类型配置、Module 为 `app`。确实缺失时点 `+` → Android App → 名称 `app` → Module 选 `app` → Apply → OK。

**检查结果：**设备与 `app` 配置可选择，Build 无错误；点 **Run → Run 'app'** 能启动构建。不要通过反复点击灰按钮解决 Sync 失败。

## 2. Gradle JDK 未定义 / invalid JDK

1. 点击 **File → Settings**。
2. 展开 **Build, Execution, Deployment → Build Tools → Gradle**。
3. 找 **Gradle JDK**。
4. 若下拉框已有可用且匹配当前工程的 JDK，选它。
5. 若没有，选择 **Add JDK**，选择 JDK 根目录：里面应有 `bin/java.exe`，不是直接选择 `java.exe`。
6. 点击 **Apply → OK**。
7. 点击 **File → Sync Project with Gradle Files**。

### 不能一律选“最新 JDK”

| 工程情况 | 处理 |
|---|---|
| 这套旧组合：AGP 7.3.1 / Gradle 7.4 | JDK 11 是课程旧组合的稳妥基线；已有正常工作的兼容 JDK 可保留 |
| AGP 8.x 工程 | AGP 8.x 要求至少 JDK 17；同时核对该版本 Gradle 要求 |
| 更高版本新工程 | 以该工程 Gradle / AGP 配套要求为准，不强行降为 JDK 11 |
| 看不到 Embedded JDK / jbr | 名称因 Studio 版本不同而变化；可选本机已有 JDK 根目录，不代表必须重装 |

`sourceCompatibility JavaVersion.VERSION_1_8` 表示项目源码使用的 Java 语言级别，与运行 Gradle 的 JDK 版本不是同一个设置。

**检查结果：**Sync 日志不再出现 JDK 路径无效；然后看是否还有另一个独立报错。终端里的 `java -version` 不一定就是 Studio 当前所选 Gradle JDK。

## 3. “SDK location not found”或系统找不到路径

1. 打开 **Tools → SDK Manager**；某些版本入口为 **File → Settings → Languages & Frameworks → Android SDK**。
2. 读取上方 **Android SDK Location**，记录实际路径。
3. 在 Windows 资源管理器地址栏输入这个目录，检查确实存在 `platforms`、`platform-tools` 等文件夹。
4. 工程根目录的 `local.properties` 应填写本机路径。例如：

```properties
sdk.dir=D:/Android/Sdk
```

5. 保存，重新 Sync。

这里用正斜杠避免 Windows 反斜杠转义问题。`local.properties` 是本机配置，不把你电脑的 D 盘路径当成实验室所有电脑的固定配置。

**你以前遇到的具体情况：**

- 正确的模拟器程序：`D:\Android\Sdk\emulator\emulator.exe`。
- `D:\Android\emulator\emulator.exe` 少了 `Sdk`，所以“系统找不到指定的路径”。

## 4. 新建项目什么也没改，却出现几十条依赖错误

先读第一条真正原因。你之前的失败组合是：工程用 `compileSdk 32`、AGP `7.3.1`，依赖却自动填入较新的 AppCompat / Material / ConstraintLayout。依赖可能要求更高 compileSdk 或 AGP，**新建项目本身不会消除版本不匹配**。

1. 左侧切换到 **Project**。
2. 打开根目录 `build.gradle`，读取 Android 插件版本。
3. 打开 `gradle/wrapper/gradle-wrapper.properties`，读取 Gradle 版本。
4. 打开 `app/build.gradle`，读取 `compileSdk` 和 `dependencies`。
5. 对照报错中“requires …”的条件处理。

针对本资料旧兼容配置，使用下列配套版本：

| 项目 | 值 |
|---|---|
| Android Gradle Plugin | 7.3.1 |
| Gradle Wrapper | 7.4 |
| compileSdk / targetSdk | 32 / 32 |
| AppCompat | 1.4.1 |
| Material | 1.5.0 |
| ConstraintLayout | 2.1.3 |
| Lifecycle（增强版使用） | 2.5.1 |

完整配套配置在 [基础示例](../examples/01-basic/README.md) 和 [增强示例](../examples/02-enhanced/README.md)。**只在确认为旧配置不匹配时按教程修正；已经能运行的工程不要为“统一版本”而全部重写。** 新实验室工程若采用新配置，优先保留老师要求、已安装且兼容的组合。

改 Gradle 后点 **Sync Now**；若没提示条，点 **File → Sync Project with Gradle Files**。Sync 成功后再 Build。

## 5. Could not resolve / 缺少依赖 / Offline mode

1. 看报错缺少的是 Maven 依赖、Gradle distribution，还是 Android SDK platform。
2. Maven 依赖缺失：核对依赖拼写和仓库配置是否有 `google()`、`mavenCentral()`。
3. Wrapper 缺失：读取 `gradle-wrapper.properties` 的 `distributionUrl`，确认课程允许且网络可访问；这不是修改 Java 能解决的。
4. SDK 缺失：去 SDK Manager，安装工程所需的平台，不只是创建同 API 的模拟器。
5. 若勾选了 **Gradle Offline Mode**，只有本机缓存足够时才可构建。需要下载且网络可用时关闭离线模式，再 Sync。
6. 实验室网络受限时先用已安装、已缓存的课程版本。不要临时加入新的图表库、网络库造成额外下载。

新通知允许网页查阅，不等于所有 Maven/Gradle 下载站一定可达；考前的实验室构建演练仍有必要。

## 6. `Premature end of file` / XML 第 1 行第 1 列错误

这是你以前在 `options_menu.xml` 遇到过的情况。

1. 根据 Build 输出打开 **`app/src/main/res/menu/options_menu.xml`**。
2. 切到编辑器的 **Code**，不要停留在 Design。
3. 检查文件是不是空的、只有半个标签、或有聊天复制残留。
4. `Ctrl+A` 选中整个文件内容。
5. 从同一套示例复制完整的 XML 文本；不要复制 Markdown 的三个反引号。
6. `Ctrl+V` 替换，确认第一行从 `<?xml` 或根标签开始。
7. `Ctrl+S` 保存，再 Build。

完整 XML 应只有一个根元素。菜单根元素是 `<menu>`，字符串文件是 `<resources>`。不要编辑 `app/build/intermediates/...` 里的自动生成副本；应该编辑 `app/src/main/...` 的源文件。

## 7. `illegal character: '\u00b7'` / `\` / `**` / `&#x20;`

聊天富文本或复制边界可能把多余符号带进代码。

1. 双击报错的 `MainActivity.java:1` 等路径。
2. 第一行正常应类似 `package com.example.myapplication;`。
3. 删除 `·`、反斜杠、代码围栏、加粗用的 `**`、HTML 实体等文本。
4. 若整份代码都污染，打开 GitHub 的源代码文件或 Raw 纯文本，再重新复制；不要逐行猜着清理。
5. 检查 XML 命名空间值应该是普通 URL，不应是 Markdown 链接语法 `[http://...](http://...)`。
6. 保存并 Build。

**检查结果：**编译器不再报非法字符。红色字体不等于要把粗体标记复制进去。

## 8. 所有 `R` 都红 / `cannot find symbol R`

按这个顺序找：

1. 先看 Build 输出有没有资源 XML 错误。一个 XML 错误可能使整个 `R` 无法生成。
2. 看 import 有没有错误的 `import android.R;`。项目自己的资源应使用项目 namespace 对应的 `R`。
3. 看当前 Java 的 `package`、`app/build.gradle` 的 `namespace`、Java 子包中的 `import ...R` 是否配套。
4. 看布局名是否存在。例如 `R.layout.activity_report` 对应 `res/layout/activity_report.xml`。
5. 看资源文件名是否含大写、空格或横线。常规资源名用小写字母、数字、下划线。
6. 修复源错误后 Build，让 `R` 重新生成。

不要手工新建 `R.java`。不要一开始就删除整个项目或清空 Gradle 缓存。

## 9. `R.id.xxx` 找不到 / 控件为 null

### 编译阶段找不到 ID

检查 XML 是否有 `android:id="@+id/xxx"`。Java 使用 `R.id.xxx` 时不写 `@+id/`。

### 编译通过，运行时 `NullPointerException`

1. 看 Activity 的 `setContentView(R.layout.某布局)`。
2. 在这个布局里找相同 ID。
3. 如果横屏才崩溃，打开 `res/layout-land/同名布局.xml`，那里也必须有 Java 会寻找的 IDs。
4. 确认 `findViewById` 在 `setContentView` 之后。
5. 确认没把另一套版本的 XML 配进当前 Java。

本套基础版 Report 用 `report_information`、`report_result`、`report_advice`、`report_warning`、`backButton`。你之前聊天练习的一版用过 `reportAge`、`reportBmi` 等 ID。**换到本套时请同时替换配套 Java 与 XML。**

## 10. 新建 `ReportActivity` 后点击按钮崩溃

若 Logcat 包含 `ActivityNotFoundException`：

1. 打开 `app/src/main/AndroidManifest.xml`。
2. 在 `<application>` 内检查是否注册了 ReportActivity。
3. `android:name` 应指向实际类，例如 `.ReportActivity`。
4. 这个类的 package 与应用 namespace 对应；若放在 `ui` 子包，应写 `.ui.ReportActivity`。
5. 保存并 Build / Run。

```xml
<activity
    android:name=".ReportActivity"
    android:exported="false" />
```

这只是用于说明的单个元素，不要用它覆盖整个 Manifest。

主入口 Activity 带 `MAIN` / `LAUNCHER` 的 intent-filter，针对 Android 12 及以后目标要求应显式设置 `android:exported="true"`；普通内部页面可设 `false`。Manifest 合并错误优先看具体哪一个组件缺属性。

## 11. XML 能编译但界面拥挤 / 按钮看不到

1. 先缩小键盘：按 Android 返回键收起软键盘。
2. 若纵向内容超出屏幕，将内容放到 `ScrollView` 中。
3. `ScrollView` 只能有一个直接子 View；把多个控件放进同一个 `LinearLayout` 再放进去。
4. 竖向 LinearLayout 的控件通常 `layout_width="match_parent"`、`layout_height="wrap_content"`。
5. 横向 LinearLayout 多列等分时常用 `layout_width="0dp"` + `layout_weight="1"`，不能每列都占 `match_parent`。
6. 用 `dp` 表示尺寸，用 `sp` 表示文字大小。
7. 横屏布局应与竖屏布局同名，目录是 `layout-land`，不是文件名后面随便加 `land`。

**检查结果：**竖屏、横屏、键盘弹出后，都能到达提交按钮或可滚动到它。

## 12. Java 类型报错 / multi-catch 报错

### `NumberFormatException` 与 `IllegalArgumentException`

`NumberFormatException` 已经是 `IllegalArgumentException` 的子类，不能把二者一起放进同一个并列捕获：

```java
// 不要这样写：catch (NumberFormatException | IllegalArgumentException e)
```

如果想统一处理二者，使用：

```java
catch (IllegalArgumentException e) {
    // 显示输入不合法；不要继续使用未得到的结果。
}
```

### public class 文件名不一致

`public class MainActivity` 必须放在 `MainActivity.java`。旧模板的 `MainActivity_A5.java` 是资料标签；复制到工程时应按目标名重命名，不是把 `_A5` 原样当成 Activity 名。

### duplicate class

先找是否同时复制了 MVP/MVVM/MVI 的多份同名 Activity。一个工程、一个完整类名只能有一份定义。

## 13. Android Studio 正常，模拟器卡死

这是设备运行问题，不必重建 Java 项目。

1. 先等一小段时间，判断它是否还在首次开机。
2. 若持续无响应，关闭模拟器窗口。
3. 打开 **Tools → Device Manager**。
4. 在该 AVD 右侧更多操作中选择 **Cold Boot Now**（不同版本可能在下拉菜单）。
5. 等到手机桌面可正常操作，再点 Run。
6. 仍失败时查看设备启动错误；再检查磁盘空间、虚拟化和系统镜像。

**不要默认选 Wipe Data。** 它会清空这个模拟器里的应用数据，包括你要展示的 SharedPreferences 和 SQLite 历史。若确实需要重置，先知道数据会丢失，再重建演示记录。

## 14. 用 CMD 启动你电脑上的模拟器

下面是 **CMD** 命令，不是 PowerShell。每次复制一行，按回车，查看结果再执行下一行。

### 打开 CMD

1. 按 Windows 键。
2. 输入 `cmd`。
3. 点击 **命令提示符**。
4. 提示符通常类似 `C:\Users\某人>`。

不需要为了运行普通模拟器默认选择“管理员”。

### 先确认文件路径

```bat
dir "D:\Android\Sdk\emulator\emulator.exe"
```

应看到文件信息。看不到就返回 SDK Manager 读真实路径。

### 设置你已迁移的 AVD 目录，仅影响当前 CMD 窗口

```bat
set "ANDROID_AVD_HOME=D:\Android\AVD"
```

实验室电脑如未使用此目录，不执行这行；让它使用现有配置。

### 列出已有模拟器

```bat
"D:\Android\Sdk\emulator\emulator.exe" -list-avds
```

记下输出名字。如果实际不是 `Pixel_6_API_33`，以下命令改成输出的名字。

### 启动

```bat
"D:\Android\Sdk\emulator\emulator.exe" -avd Pixel_6_API_33
```

需要跳过损坏的快速启动快照时，先关闭同一个 AVD，再尝试：

```bat
"D:\Android\Sdk\emulator\emulator.exe" -avd Pixel_6_API_33 -no-snapshot-load
```

`-no-snapshot-load` 不等于清空应用数据。已经启动的同一 AVD 不要再启动第二份。

## 15. PowerShell 对应命令，以及与 CMD 的区别

PowerShell 提示符通常以 `PS` 开头。它与 CMD 是两种命令解释器；很多程序都能运行，但变量赋值、调用带引号路径和内置命令不同。

### 在 PowerShell 中检查文件、设 AVD 路径、列设备并启动

```powershell
Test-Path "D:\Android\Sdk\emulator\emulator.exe"
```

应显示 `True`。

```powershell
$env:ANDROID_AVD_HOME = "D:\Android\AVD"
```

```powershell
& "D:\Android\Sdk\emulator\emulator.exe" -list-avds
```

```powershell
& "D:\Android\Sdk\emulator\emulator.exe" -avd Pixel_6_API_33
```

这里 `&` 是执行操作符。在 CMD 中不要照抄这个前缀。

| 目的 | CMD | PowerShell |
|---|---|---|
| 查看文件夹 | `dir "D:\Android"` | `Get-ChildItem "D:\Android"` |
| 当前窗口设置环境变量 | `set "NAME=value"` | `$env:NAME = "value"` |
| 执行带空格/引号程序路径 | `"完整路径\程序.exe" 参数` | `& "完整路径\程序.exe" 参数` |
| 执行当前目录 wrapper | `gradlew.bat assembleDebug` | `.\gradlew.bat assembleDebug` |

你之前在 `C:\Windows\System32>` 输入 `Get-ChildItem` 失败，就是把 PowerShell 命令放进 CMD 了。

## 16. 模拟器已经亮屏，Studio 仍连接不上

先在 CMD 运行：

```bat
"D:\Android\Sdk\platform-tools\adb.exe" devices
```

| 输出 | 含义 / 下一步 |
|---|---|
| `emulator-5554 device` | 连接正常；Studio 顶部选该设备，再 Run |
| 没有设备条目 | 等开机；检查是否使用同一 SDK 的 adb；必要时重启 adb 服务 |
| `offline` | 设备未就绪或 adb 会话异常；先等，然后重启 adb |
| 多个设备 | 指定目标序列号，避免装错模拟器 |
| `unauthorized` | 通常是真机授权问题；检查设备端授权提示，考试仍按老师设备规则 |

重启 adb 服务会断开当前调试连接，但不会删除应用数据：

```bat
"D:\Android\Sdk\platform-tools\adb.exe" kill-server
"D:\Android\Sdk\platform-tools\adb.exe" start-server
"D:\Android\Sdk\platform-tools\adb.exe" devices
```

仍不行时关闭模拟器，先开 adb，再重新启动模拟器。不要一边用另一套旧 SDK 的 adb，一边让 Studio 使用新 SDK。

### 已生成 APK，手动安装验证

先确认文件实际存在，再执行：

```bat
"D:\Android\Sdk\platform-tools\adb.exe" -s emulator-5554 install -r "D:\AndroidProjects\BMIPractice\app\build\outputs\apk\debug\app-debug.apk"
```

将序列号和项目路径改成你实际看到的值。`-r` 表示覆盖安装并尝试保留数据；若签名不一致，不能靠它强行兼容。不要为消除签名错误直接卸载还需要保留历史的应用。

## 17. App 闪退：用 Logcat 找到自己那一行

1. 保持模拟器打开。
2. 点击 **View → Tool Windows → Logcat**。
3. 选择正确设备和应用进程；新版本可用查询 `package:mine`。
4. 重新点击导致闪退的按钮。
5. 找到 `FATAL EXCEPTION` 以及下面的 `Caused by`。
6. 往下看第一条带你自己包名 `com.example.myapplication` 的栈信息。
7. 点击 `MainActivity.java:某行` 或 `ReportActivity.java:某行` 跳到代码。
8. 根据异常类型检查对应数据，而不是只抄最外层异常名。

| 异常关键词 | 常见原因 |
|---|---|
| `NumberFormatException` | 空字符串、小数年龄、单位文字，直接拿去 parse |
| `NullPointerException` | ID不属于当前布局、对象未初始化、extra缺失 |
| `ActivityNotFoundException` | 页面未注册或指向错误类 |
| `ClassCastException` | 控件类型或对象类型不一致 |
| `SQLiteException` | 表/列拼写、SQL语法、数据库版本与旧schema不一致 |
| `NetworkOnMainThreadException` | 在主线程直接联网 |
| `IllegalStateException` 与 ScrollView | 多个直接子控件等布局问题 |

## 18. 点击“计算”没有反应

1. 确认运行的是刚刚改的工程与正确应用，尤其基础版和增强版 applicationId 不同。
2. 在 MainActivity 找 `reportBtn` / 按钮变量的 `setOnClickListener`。
3. 确认按钮 ID 对上当前 `activity_main.xml`。
4. 暂时观察已有错误提示：如果校验失败就 `return`，不会跳页，这是正常逻辑。
5. 输入实际文字；灰色的 `hint="175"` 只是提示，不是已经填写的值。
6. 每个输入框都填好，再点按钮。
7. 想知道事件有没有进入，可考前临时加一个 `Toast.makeText(...).show()` 或打断点；验证后移除无用提示。

## 19. BMI 总是 0、很大，或得到 Infinity / NaN

按数据链检查：输入字符串 → parse → 单位换算 → 公式 → 格式化。

- 身高 cm 转 m：`heightCm / 100.0`，用浮点数。
- BMI：`weightKg / (heightM * heightM)`。
- `^` 在 Java 中不是乘方。
- 身高、体重必须大于 0；拒绝非有限数。
- 不要先把 BMI 转成 `int` 再显示两位小数。
- 21 岁、175 cm、68 kg 的公式结果约为 `22.2040816`，显示两位为 `22.20`。

年龄和性别影响题目指定的分类/建议；BMI 数值公式本身由身高与体重计算。儿童分类要用课程给定表，不能套成人阈值当作正确答案。

## 20. Report 没有收到 Main 的数据

发送和接收必须同时匹配 **key 与类型**：

| 字段 | Main发送 | Report接收 |
|---|---|---|
| 年龄 | `putExtra("age", int值)` | `getIntExtra("age", 默认值)` |
| 性别 | `putExtra("gender", "Male")` | `getStringExtra("gender")` |
| 身高 | `putExtra("height", double值)` | `getDoubleExtra("height", 默认值)` |
| 体重 | `putExtra("weight", double值)` | `getDoubleExtra("weight", 默认值)` |

这里是本次新示例的合同。你早前某版用全部 String 传值，单独复制它的 Main 后，新的 Report 不会自动变成 String 接收。

检查顺序：Main 的 `putExtra` → Report 的 `get...Extra` → key拼写 → type → `startActivity(intent)` 是否使用刚创建的同一个 intent。

## 21. SharedPreferences 看起来没有保存

1. 输入年龄、身高、性别后，完成一次有效提交。
2. 退出 App，再从同一个应用图标重新打开。
3. 检查是否读写同一个 preferences 文件名和相同的 key。
4. 写入后是否调用了 `apply()` 或 `commit()`。
5. 读取默认值是否在加载完成后又被代码覆盖。
6. 检查是否换了 `applicationId`、卸载 App、清除数据或换了另一台模拟器；这些都会导致你看到不同的数据空间。

保留体重与否按题目决定。A5明确要记住身高、年龄、性别，不能因为体重没自动填就认定整个持久化失败。

## 22. SQLite 同一天出现多条 / 昨天数据被覆盖

1. 看日期 key 是否包含时分秒。如果每次是不同时间戳，就不是“每天一条”。
2. 单用户按天存储可用 `yyyy-MM-dd` 作为唯一键；多用户应让 `(user_id, date)` 组合唯一。
3. 保存新测量时对该日期做更新或冲突替换，而不是无条件新增任意 ID。
4. 查询时 `ORDER BY date ASC`，保持折线顺序。
5. 旋转、返回历史、只重绘 Report 不应生成新测量；保存应该挂在明确的有效提交事件上。
6. 日期变化后，真正的新测量使用当日日期；不能用“页面创建次数”代表测量次数。

改表结构后旧数据库不会因改 `CREATE TABLE` 字符串自动重建。需要正确升级 `DB_VERSION` 与 `onUpgrade`。学习时重装能重建但会丢数据，不是保留已有数据的迁移方案。

## 23. 中英文切换只变一半

1. 检查 `res/values/strings.xml` 与 `res/values-zh-rCN/strings.xml` 是否使用相同 resource key。
2. 检查界面是否还有 `android:text="中文"` 或 Java `setText("固定英文")`。
3. 性别存储用稳定值如 Male/Female 或枚举；显示时再取对应本地化字符串。
4. 菜单标题也应使用 `@string/...`。
5. 切换语言需要让界面按新配置重建/重新加载，不能只改一个 TextView 就当整个App切换。
6. LLM请求的语言应读取当前应用语言；不能因手机系统是中文，就忽略App自己选的英文。

## 24. 横屏丢输入 / 旋转后重复请求 AI

1. 先检查每个需要恢复的 View 是否有固定 ID。
2. 简单表单可通过系统 View 状态、`onSaveInstanceState` 恢复；长期默认值放 Preferences。
3. 正在展示的结果与加载状态可由 ViewModel 管理；进程重建与仅旋转不是同一件事。
4. 不要在每次 `onCreate` 都无条件重新发网络请求、再次保存同一天旧结果。
5. 让用户点击/首次有效提交触发操作，重绘页面读取已有状态。
6. 新版本如使用 `SavedStateHandle`，确认参数与初始值一致；不要只添加一个类名就假定进程死亡也已解决。

## 25. AI 401 / 403 / 429 / 超时 / 无网络

| 症状 | 检查 |
|---|---|
| 401 | Key是否有效，Authorization格式，是否多余空格/换行 |
| 403 | 当前账户/区域/模型权限是否允许 |
| 429 | 请求频率、配额或余额；避免按钮连点和旋转重复请求 |
| 404 | URL与model名称是否匹配当前服务 |
| 超时/UnknownHost | 网络连通、域名、超时配置、模拟器网络 |
| 没有响应文字 | 检查HTTP状态、JSON结构、choices/message/content解析 |

真实 API Key 不写进 GitHub。练习时按示例配置说明填写；缺 Key 就显示真实的未配置状态。断网时不要把本地固定字符串冒充服务返回。考试若不要求联网部分，先完成题目要求的本地功能。

## 26. 修改后什么时候 Sync、Build、Run

| 修改内容 | 操作 |
|---|---|
| Java业务逻辑、XML布局、strings | 保存 → Build → Run检查 |
| Gradle依赖、插件、SDK配置 | 保存 → Sync → Build → Run |
| Manifest组件或权限 | 保存 → Build → Run；按具体错误补配置 |
| 只想安装最新修改到模拟器 | 选设备 → Run；Run会触发必要构建 |
| 要提交可安装 APK | 显式 Build APK(s) 或 `assembleDebug`，取输出目录文件 |

不要为了按钮文案变化每次清空所有缓存。只有证据指向缓存/索引异常，才考虑更重的修复。

## 27. 还不能解决时，最小定位材料

考前向别人求助时提供：第一条具体错误、相关源文件、Gradle配套版本、点击后期望/实际结果、必要Logcat栈。**不提供真实Key**。考试中遵守独立作答要求，不使用远程协助或AI来调试。

## 官方参考

- [Android：构建使用的 Java/JDK](https://developer.android.com/build/jdks)
- [Android：命令行构建](https://developer.android.com/build/building-cmdline)
- [Android：APK 构建与输出位置](https://developer.android.com/build/build-for-release)
- [Android：模拟器命令行](https://developer.android.com/studio/run/emulator-commandline)
- [Android：adb](https://developer.android.com/tools/adb)
- [Android：管理虚拟设备](https://developer.android.com/studio/run/managing-avds)

资料以官方功能说明和本次练习工程的实际配置为依据。Studio菜单在新旧版可能更名；找不到时用 `Ctrl+Shift+A` 搜索相同操作名。上述 Windows 旧版 emulator 命令适用于你现有安装，不要求为本次练习迁移工具链。
