# 14｜三种架构怎么拼完整，以及 RecyclerView / Fragment / 权限 / Service / Receiver

[返回首页](../README.md) · [组件完整文件包](../examples/04-ui-components/README.md) · [基础 BMI](../examples/01-basic/README.md) · [增强 BMI](../examples/02-enhanced/README.md)

本章分为两条路线。前半讲怎样准确使用 ULTIMATE 原有 MVP / MVVM / MVI；后半讲怎样在当前 `com.example.myapplication` 工程里实际加组件。先判断题目需要什么，再选一条；不要把三种架构的同名 Activity 同时粘进一个包。

## 1. 看到题目中的词，应该打开哪里

| 题目要求 | 本章位置 | 完整参考代码 |
|---|---|---|
| MVP / Presenter / View interface | 第 3–5 节 | [原 MVP 文件夹](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVP/) |
| MVVM / LiveData / ViewModel | 第 3–5 节 | [原 MVVM 文件夹](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVVM/)，或 [新增完整增强工程](../examples/02-enhanced/) |
| MVI / Intent / State / Store / dispatch | 第 3–5 节 | [原 MVI 文件夹](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/) |
| 可滚动列表、每行两个字段、点击一行 | 第 7–9 节 | [RecyclerDemoActivity.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/RecyclerDemoActivity.java) |
| 一个 Activity 内放 Fragment | 第 7–9 节 | [FragmentDemoActivity.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/FragmentDemoActivity.java) |
| 动态申请 CAMERA 权限 | 第 7–9 节 | [RuntimePermissionExample.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/RuntimePermissionExample.java) |
| Service 启动、停止、工作线程 | 第 7–9 节 | [SimpleStartedService.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/SimpleStartedService.java) |
| 应用内部发送 / 接收广播 | 第 7–9 节 | [SimpleBroadcastReceiver.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/SimpleBroadcastReceiver.java) |

## 2. 三种架构究竟差在哪里

同样输入 21 岁、Male、175 cm、68 kg，都应得到 22.20。架构变化主要影响“谁接收操作、谁计算、谁通知界面”，不要求 BMI 数值变成不同结果。

| 架构 | 这套旧模板的真实调用顺序 | 核心文件职责 |
|---|---|---|
| MVP | ReportActivity → BmiPresenter.calculateBMI → BmiCalculator → View.showResult | Activity 实现 Presenter 的 View 接口；Presenter 主动回调 |
| MVVM | ReportActivity → BmiViewModel.calculateBMI → Model → LiveData → Activity 观察并显示 | ViewModel 管状态；Activity 观察状态 |
| MVI | ReportActivity → store.dispatch(new BmiIntent.Calculate) → Model → BmiState → render | 操作用自定义 Intent 表达，结果作为 State 渲染 |

这里 MVI 的 `BmiIntent` 是本项目自己的动作类；Android 页面跳转用的 `android.content.Intent` 是另一个类。两者名称相近，不能互相替代。

原 MVI 的 Store 继承 ViewModel，借助其生命周期保存状态；这不等于项目变成 MVVM。区分时看实际 API：MVI 的用户操作通过 dispatch(action) 进入，界面统一处理 State。原模板是同步 BMI 教学示例；它没有假装实现复杂网络任务的完整生产状态机。

## 3. 先统一包名：旧资料和本次新示例是两套命名

| 内容 | 旧 ULTIMATE 架构模板 | 新示例 01 / 02 / 03 / 04 |
|---|---|---|
| Java 基础包 | `com.example.bmi` | `com.example.myapplication` |
| Java 根位置 | `app/src/main/java/com/example/bmi/` | `app/src/main/java/com/example/myapplication/` |
| R 的 namespace | `com.example.bmi` | `com.example.myapplication` |
| Main → Report 数值 extras | 原架构模板四项用 String，接收时再解析 | 新 01 / 02 的 age=int，height/weight=double |
| 示例作用 | 保留原 A3 架构对照 | 一条新建、复制、运行的配套路线 |

**最容易失败的组合：新 Main（typed extras）配旧 Report（getString）。** 两个文件都叫 MainActivity / ReportActivity，不代表协议相同。使用原架构时，发送端和接收端成套采用该架构目录的文件。

### 新建专门架构练习工程

1. File → New → New Project，选择 Java + Views/XML 模板。
2. Package name 填 `com.example.bmi`，这样旧代码不需逐行改包名。
3. 先运行空白页面，确认环境能工作。
4. 后面按第 4 节复制资源，再按第 5 节选择一个架构复制 Java。
5. 对照旧基线：AGP 7.3.1、Gradle 7.4、JDK 11、compile/target 32；本次练习 minSdk 24。环境已经有学校要求的可用组合时保留它，依赖按需增加。

### 继续用当前 MyApplication 工程

1. 以已运行的基础版为起点；不要一边覆盖成 A3 资源，一边留下依赖 A5 资源的 HistoryActivity 等类。
2. 复制每个 Java 后，在该文件按 Ctrl+R。
3. 查找 `com.example.bmi`，替换为 `com.example.myapplication`，点击 Replace All；这会同时改正确的 `package` 和 import 前缀。
4. 确认 `app/build.gradle` 里的 namespace 为 `com.example.myapplication`。
5. `applicationId` 是设备上识别 App 的 ID，不负责生成 Java 的 R 包名。它可以用不同后缀让练习 App 并存，但不要靠修改它来修 `R` 报错。[官方说明](https://developer.android.com/build/configure-app-module)
6. 子包文件仍要放到对应目录。例如 Presenter 放 `.../myapplication/presenter/BmiPresenter.java`；不能全堆在包根目录。

## 4. 三种架构共用的资源：照这个源→目标表复制

源文件夹：[shared_resources](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/shared_resources/)。所有目标路径均相对新工程根目录。

| 要复制的源 | 目标 | 为什么不可缺 |
|---|---|---|
| `shared_resources/layout/activity_main.xml` | `app/src/main/res/layout/activity_main.xml` | Main 的 ageET 等控件 |
| `shared_resources/layout/activity_report.xml` | `app/src/main/res/layout/activity_report.xml` | Report 的 report_result 等控件 |
| `shared_resources/layout-land/activity_main.xml` | `app/src/main/res/layout-land/activity_main.xml` | 主界面横屏版本 |
| `shared_resources/layout-land/activity_report.xml` | `app/src/main/res/layout-land/activity_report.xml` | 报告横屏版本 |
| `shared_resources/menu/options_menu.xml` | `app/src/main/res/menu/options_menu.xml` | 语言 / About 菜单 |
| `shared_resources/menu/context_menu.xml` | `app/src/main/res/menu/context_menu.xml` | 复制 / 分享菜单 |
| `shared_resources/values/strings.xml` | `app/src/main/res/values/strings.xml` | 默认英文字符串和 gender_options |
| `shared_resources/values-zh-rCN/strings.xml` | `app/src/main/res/values-zh-rCN/strings.xml` | 中文相同 key |
| `shared_resources/values/colors.xml`、`themes.xml` | `app/src/main/res/values/` 下同名文件 | `Theme.BMI` 所需颜色与带 ActionBar 的主题 |
| `shared_resources/values-night/themes.xml` | `app/src/main/res/values-night/themes.xml` | 夜间主题资源 |
| `shared_resources/xml/backup_rules.xml`、`data_extraction_rules.xml` | `app/src/main/res/xml/` 下同名文件 | 原 Manifest 引用了它们 |
| `shared_resources/AndroidManifest_A3.xml` | `app/src/main/AndroidManifest.xml` | **目标文件去掉 `_A3` 后缀**，注册 Main、Report |

### 图片也可以直接阅读 XML 后创建

原 shared_resources 有 PNG；为了方便网页查阅，可以改用本次同名矢量资源：

| 点开完整 XML | 在目标 res/drawable 下新建 |
|---|---|
| [icon_128.xml](../examples/02-enhanced/app/src/main/res/drawable/icon_128.xml) | `icon_128.xml` |
| [bot_thin.xml](../examples/02-enhanced/app/src/main/res/drawable/bot_thin.xml) | `bot_thin.xml` |
| [bot_fit.xml](../examples/02-enhanced/app/src/main/res/drawable/bot_fit.xml) | `bot_fit.xml` |
| [bot_fat.xml](../examples/02-enhanced/app/src/main/res/drawable/bot_fat.xml) | `bot_fat.xml` |

这些文件保留相同资源名，因此 `R.drawable.bot_fit` 不需要改。**同一 drawable 目录只选同名 XML 或 PNG 一份，避免重复资源。** 创建方法：右键 res/drawable → New → Drawable Resource File，填不带扩展名的名字，打开 Code，全文替换。

### Gradle 放什么

当前旧版本模板参考：[app_build.gradle](../ULTIMATE/EXAM_REFERENCE/templates/00_gradle/app_build.gradle)、[root_build.gradle](../ULTIMATE/EXAM_REFERENCE/templates/00_gradle/root_build.gradle)、[gradle-wrapper.properties](../ULTIMATE/EXAM_REFERENCE/templates/00_gradle/gradle-wrapper.properties)。这些是不同目标文件，不要合并成一个文件。

| 选择的架构 | 此示例需要的依赖 |
|---|---|
| MVP | AppCompat 1.4.1；共享 Material 主题需要 Material 1.5.0；原配置还含 ConstraintLayout 2.1.3 |
| MVVM | 上述基础依赖 + lifecycle-viewmodel 2.5.1 + lifecycle-livedata 2.5.1 |
| MVI | 上述基础依赖 + lifecycle-viewmodel 2.5.1 + lifecycle-livedata 2.5.1，因为原 Store 用这两个库 |

改 Gradle 后 Sync。若文件后缀是 `.gradle.kts`，不要直接粘 Groovy；先用本资料的 Gradle 对照章节。只改 Java/XML 不需要每次 Sync。

## 5. 每种架构到底创建哪几个 Java 文件

### 5.1 MVP：4 个业务 Java

| 完整代码源 | 目标（以旧包名为例） |
|---|---|
| [MVP/MainActivity.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVP/MainActivity.java) | `app/src/main/java/com/example/bmi/MainActivity.java` |
| [MVP/ReportActivity.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVP/ReportActivity.java) | `app/src/main/java/com/example/bmi/ReportActivity.java` |
| [MVP/BmiPresenter.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVP/BmiPresenter.java) | `app/src/main/java/com/example/bmi/presenter/BmiPresenter.java` |
| [MVP/model/BmiCalculator.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVP/model/BmiCalculator.java) | `app/src/main/java/com/example/bmi/model/BmiCalculator.java` |

创建子包：左侧找到 `com.example.bmi` → 右键 → New → Package → 输入 `presenter`。再右键新包 → New → Java Class → BmiPresenter → 全文替换。model 同理。

Report 的 `implements BmiPresenter.View` 对应 Presenter 中的接口。接口要求 `showResult(...)`、`showError(...)`；实现方法需 public。不能把它误改成 private 然后怀疑 Activity 注册有问题。

### 5.2 MVVM：4 个业务 Java

| 完整代码源 | 目标（以旧包名为例） |
|---|---|
| [MVVM/MainActivity.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVVM/MainActivity.java) | `.../bmi/MainActivity.java` |
| [MVVM/ReportActivity.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVVM/ReportActivity.java) | `.../bmi/ReportActivity.java` |
| [MVVM/BmiViewModel.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVVM/BmiViewModel.java) | `.../bmi/viewmodel/BmiViewModel.java` |
| [MVVM/model/BmiCalculator.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVVM/model/BmiCalculator.java) | `.../bmi/model/BmiCalculator.java` |

上表 `.../bmi/` 完整展开为 `app/src/main/java/com/example/bmi/`。Activity 用 `new ViewModelProvider(this).get(BmiViewModel.class)` 获取状态持有者。先观察，再在状态为空时计算。不要在每次观察回调里又调用 calculateBMI，形成重复通知循环。

如果题目还要求 A4 / A5，直接使用 [02-enhanced](../examples/02-enhanced/) 的配套教学路线更完整；原 A3 的 4 个类本身没有 SQLite 或 AI。

### 5.3 MVI：6 个业务 Java

| 完整代码源 | 目标（以旧包名为例） |
|---|---|
| [MVI/MainActivity.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/MainActivity.java) | `.../bmi/MainActivity.java` |
| [MVI/ReportActivity.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/ReportActivity.java) | `.../bmi/ReportActivity.java` |
| [MVI/BmiIntent.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/BmiIntent.java) | `.../bmi/mvi/BmiIntent.java` |
| [MVI/BmiState.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/BmiState.java) | `.../bmi/mvi/BmiState.java` |
| [MVI/BmiStore.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/BmiStore.java) | `.../bmi/mvi/BmiStore.java` |
| [MVI/model/BmiCalculator.java](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/MVI/model/BmiCalculator.java) | `.../bmi/model/BmiCalculator.java` |

`BmiIntent.Calculate` 带计算参数；`dispatch` 判断动作类型后计算；`BmiState` 区分 IDLE、SUCCESS、ERROR；`render` 根据状态显示。若加“清空”动作，应同时补动作类、Store 处理、State 结果以及界面按钮调用，不是只添加一个叫 MVI 的文件夹。

### 5.4 三种架构装完都要做的验证

1. Sync 完成后 Build，确认没有 missing resource / missing class。
2. Run → Run 'app'，输入 21、Male、175、68，应显示 22.20。
3. 返回，改 70，应显示 22.86；空输入、0 身高不能进入有效报告。
4. 旋转主页面检查输入；旋转报告检查结果；上下文菜单仍可长按。
5. 在代码里亲手找到该架构的入口：Presenter.calculateBMI / ViewModel.calculateBMI / Store.dispatch。只看到一样的 UI 不能证明架构已经换成功。

## 6. 旧语言实现与新 LocaleHelper 怎么组合

旧架构的 Main 使用了历史式 `updateConfiguration` 切换语言。它适合作为原作业对照；如果你要沿用本次“保存选择、在每个 Activity 包装语言上下文”的方案，请按下面步骤做，且保持 Main / Report 的 Intent 类型不变。

1. 复制 [旧包名 LocaleHelper.java](../ULTIMATE/EXAM_REFERENCE/templates/03_ui/LocaleHelper.java) 到 `app/src/main/java/com/example/bmi/LocaleHelper.java`。若项目是 MyApplication，按第 3 节替换包名前缀。
2. 在 MainActivity 的 imports 处补 `import android.content.Context;`，Report 已有这行时不要重复。
3. 在 **MainActivity 与 ReportActivity 的类体内、onCreate 方法外**，都添加：

```java
@Override
protected void attachBaseContext(Context newBase) {
    super.attachBaseContext(LocaleHelper.wrap(newBase));
}
```

4. 找到 Main 中整个 `private void changeLanguage(...)` 方法，以此完整方法替换：

```java
private void changeLanguage(String languageCode) {
    LocaleHelper.setLanguage(this, languageCode);
    recreate();
}
```

5. Build / Run：Main 切中文→新开报告应中文→退出再打开仍按所选语言。未修改 ViewModel / Presenter / Store，因为这些类不负责把文案翻译成资源。

## 7. 新组件包：先插到已运行的基础 BMI

[04-ui-components](../examples/04-ui-components/README.md) 是插入包，不是独立 Android 工程。它不含完整 Gradle，也不让你覆盖现有 Main。完成下面操作后，BMI 首页会多一个“Component examples”入口。

### 第 1 步：增加 RecyclerView 依赖

左侧切到 Project，展开 app，双击 `app/build.gradle`。在 `dependencies { ... }` 里面加入：

```groovy
implementation 'androidx.recyclerview:recyclerview:1.2.1'
```

这是旧环境的参考版本；实验室现有已验证版本优先。点 Sync Now。当前 AppCompat 工程已具备本示例所用的 AndroidX Fragment 能力。RecyclerView 1.2.1 的发布记录可在 [官方版本页](https://developer.android.com/jetpack/androidx/releases/recyclerview) 核对。

### 第 2 步：先创建 5 个资源文件

右键 `res/values` → New → Values Resource File → 名字 `components_strings` → Code → 全文替换。

然后右键 `res/layout` → New → Layout Resource File，逐个创建下面 4 个名字；Root element 可以先用 LinearLayout，创建后都用完整文件覆盖。

| 文件名 | 点击完整代码 | 目标 |
|---|---|---|
| components_strings.xml | [完整字符串](../examples/04-ui-components/app/src/main/res/values/components_strings.xml) | `app/src/main/res/values/components_strings.xml` |
| activity_recycler_example.xml | [列表页面](../examples/04-ui-components/app/src/main/res/layout/activity_recycler_example.xml) | `app/src/main/res/layout/activity_recycler_example.xml` |
| row_simple_item.xml | [列表单行](../examples/04-ui-components/app/src/main/res/layout/row_simple_item.xml) | `app/src/main/res/layout/row_simple_item.xml` |
| activity_fragment_host.xml | [Fragment 宿主](../examples/04-ui-components/app/src/main/res/layout/activity_fragment_host.xml) | `app/src/main/res/layout/activity_fragment_host.xml` |
| fragment_example.xml | [Fragment 内部](../examples/04-ui-components/app/src/main/res/layout/fragment_example.xml) | `app/src/main/res/layout/fragment_example.xml` |

全部演示文案已集中在组件自己的 strings 文件；这不会覆盖 BMI 的 `strings.xml`。演示默认英文，需要正式双语时添加同名中文资源及应用语言包装。

### 第 3 步：创建九个完整 Java 文件

左侧展开 `app → src → main → java → com → example → myapplication`。如果在 Android 视图，展开 `app → java → com.example.myapplication`。每次右键该包 → New → Java Class → 输入下表类名（不要手动加 `.java`）→ Enter → Ctrl+A → 粘贴完整代码。

| 类名 | 完整代码 |
|---|---|
| ComponentsDemoActivity | [ComponentsDemoActivity.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/ComponentsDemoActivity.java) |
| RecyclerDemoActivity | [RecyclerDemoActivity.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/RecyclerDemoActivity.java) |
| SimpleItem | [SimpleItem.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/SimpleItem.java) |
| SimpleItemAdapter | [SimpleItemAdapter.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/SimpleItemAdapter.java) |
| FragmentDemoActivity | [FragmentDemoActivity.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/FragmentDemoActivity.java) |
| ExampleFragment | [ExampleFragment.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/ExampleFragment.java) |
| RuntimePermissionExample | [RuntimePermissionExample.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/RuntimePermissionExample.java) |
| SimpleStartedService | [SimpleStartedService.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/SimpleStartedService.java) |
| SimpleBroadcastReceiver | [SimpleBroadcastReceiver.java](../examples/04-ui-components/app/src/main/java/com/example/myapplication/SimpleBroadcastReceiver.java) |

目标前缀一律 `app/src/main/java/com/example/myapplication/`。这些类全在基础包内，R 属于同一包；原 ULTIMATE 的一些组件在 `com.example.bmi.exam` 下，直接复制会缺少 `com.example.bmi.R` import，新组件包已消除这一混用点。

### 第 4 步：合并 Manifest，别替换 launcher

打开 `app/src/main/AndroidManifest.xml`，并在浏览器打开 [manifest-snippet.xml](../examples/04-ui-components/manifest-snippet.xml)。

- 把 `uses-permission CAMERA` 和 `uses-feature` 两行复制到 `<manifest>` 里面、`<application>` 外面。
- 把四条 activity、service、receiver 标签复制到你现有的 `<application>` 里面。
- 保留原 MainActivity 的 MAIN / LAUNCHER intent-filter。
- **ExampleFragment 不注册到 Manifest**；由 FragmentManager 放入宿主容器。
- `.SimpleBroadcastReceiver` 和 `.SimpleStartedService` 均为 `exported="false"`，仅本应用显式调用。

### 第 5 步：给 BMI 主页面加按钮

打开 `app/src/main/res/layout/activity_main.xml`，找到 `reportBtn`，在该按钮之后、内层 LinearLayout 结束前插入：

```xml
<Button
    android:id="@+id/componentsDemoButton"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="@string/component_hub_title" />
```

若还有 `layout-land/activity_main.xml`，同步加同 ID 按钮。一个横屏资源漏掉 ID，横屏时 findViewById 就可能得到 null。

### 第 6 步：绑定按钮

打开 `MainActivity.java`，找到 onCreate，放在 setContentView 之后、onCreate 结束前：

```java
findViewById(R.id.componentsDemoButton).setOnClickListener(v -> {
    startActivity(new android.content.Intent(
            MainActivity.this, ComponentsDemoActivity.class));
});
```

原来的 BMI reportBtn 监听保持存在；两个按钮各有一个监听。这里只改 Java/XML，不需要再次改 Gradle。

### 第 7 步：Build 然后运行

1. Build → Make Project / Assemble Project。
2. 如果出错，先展开 Build 面板读第一条错误；不要先删 SDK 或换 JDK。
3. BUILD SUCCESSFUL 后，设备选模拟器，Run → Run 'app'。
4. 看到 BMI 首页后，点 Component examples，进入总入口。
5. 后续全部从总入口点按钮，避免试图从系统外部启动 exported=false 的 Activity。

## 8. 每个组件如何亲手验收

### RecyclerView：数据、行布局、Adapter、宿主四者要配齐

打开 RecyclerView 演示，初始 4 行。点 Add 后 5 行；点第 2 行，Toast 应给出当前行位置与标题；长按一行后数目减 1。旋转后仍保留当前列表，这是 Bundle 保存状态，不是 SQLite 持久化。

`getBindingAdapterPosition()` 可能暂时返回 NO_POSITION，所以新 Adapter 在回调前检查它，且重新读取当前 item；不能闭包抓住旧 position 再对已经变化的列表删行。[官方 API](https://developer.android.com/reference/androidx/recyclerview/widget/RecyclerView.ViewHolder)

如果页面完全空白，先看 RecyclerView 是否设置 LayoutManager；然后看 adapter 是否 setAdapter、items 是否有数据、控件高度是否为 0 且缺 layout_weight。

### Fragment：宿主只创建一次

打开 Fragment 演示，按 Increase 3 次，应显示 3；旋转后仍为 3，且页面没有叠加第二份 Fragment。Host 在 savedInstanceState 为 null 时才 add，其余情况交给 FragmentManager 恢复。Fragment 有公开无参数构造器，参数通过 Bundle 传入。[官方创建与恢复说明](https://developer.android.com/guide/fragments/create)

Activity 使用 `findViewById` 查自己的页面；Fragment 内部使用 `onViewCreated` 提供的 `view.findViewById`。查错根视图可能得到 null。

### CAMERA：拒绝也是正常分支

打开权限演示不会立刻请求。点 Request 才检查并申请；允许时显示 granted，拒绝 / 取消时显示未获得权限。返回 BMI 仍能计算。若系统不再弹框，可以主动点 Open this app in Settings 查看权限；不把 shouldShowRequestPermissionRationale=false 单独等同于“永久拒绝”。[官方权限流程](https://developer.android.com/training/permissions/requesting)

本例没有相机预览和拍照代码，因此“获得权限”不等于“照片已生成”。INTERNET 不使用这种运行时弹窗流程。

### Service：前台启动短任务并停止

停留在总入口，点 Start short Service task，稍后点 Refresh。应看到 `1 + ... + 100000 = 5000050000`。Service 用单线程执行器做计算，随后 stopSelf(startId)，START_NOT_STICKY；这个 Demo 不提供永久后台运行保证。

Service 生命周期函数默认在应用主线程，需自行把阻塞任务移到工作线程；本示例已经这样做。现代系统限制后台启动与长期运行，因此这里明确从可见 Activity 按钮启动短任务。[官方 Service 说明](https://developer.android.com/develop/background-work/services)

### Receiver：显式发给自己的类

点 Send explicit internal broadcast，稍后 Refresh，最后广播应显示 `Hello from ComponentsDemoActivity`。打开 Android Studio 下方 Logcat，选应用进程，搜索 ComponentsDemo 可看到 Received 日志。

这里 `new Intent(this, SimpleBroadcastReceiver.class)` 已指定接收者；Manifest receiver 为 exported=false，onReceive 快速返回，没有 HTTP 或长循环。[官方广播说明](https://developer.android.com/develop/background-work/background-tasks/broadcasts)

## 9. 出错时按这个顺序定位

| 现象 | 优先检查 | 具体处理 |
|---|---|---|
| RecyclerView 类全红 | app 模块依赖 | 确认 dependencies 内有 RecyclerView，Sync 成功 |
| Fragment 类全红 | import | 选 androidx.fragment.app.Fragment，别混 android.app.Fragment |
| 找不到 R | 包名 / namespace / XML错误 | 先修 XML 第一个错误；检查不是 import android.R；子包应导入宿主 R |
| Duplicate resources | 同名图 | bot_fit.png 与 bot_fit.xml 只保留所选的一种 |
| Cannot resolve component_* | components_strings.xml | 创建到 res/values，名字不是 layout 文件 |
| 打开演示崩溃 ActivityNotFoundException | Manifest activity | 合并对应 activity 标签；包名匹配 |
| 权限从不弹窗 | CAMERA Manifest 与当前授权 | 确认声明；若已经允许无需再弹；拒绝后检查设置 |
| 旋转出现两份 Fragment | add 条件 | 只在 savedInstanceState == null 时 add |
| 点列表后位置错误或越界 | Adapter 回调 | 检查当前 position 与 NO_POSITION，再读取 item |
| Service 后台启动异常 | 启动时机 | 在可见 Activity 点按钮；别移到随意后台回调 |
| 新 Main + 旧 Report 显示无效输入 | Intent 类型 | 对照 String 旧协议和 typed 新协议，整套一致 |
| 有 Java 文件却找不到类 | 文件路径与 package | `package ...presenter` 的类放 presenter 子包；确认 public class 与文件名一致 |

本章新组件源码按当前旧工具链编写，已做静态检查；最终 Android 资源链接、依赖解析和设备行为需要在目标 Android Studio 完成。不要把纯 Java 或 XML 检查当成模拟器验收通过。
