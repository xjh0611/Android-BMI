# 04 UI 与 Android 组件：插入现有 BMI 工程

[回资料首页](../../README.md) · [完整架构与组件教程](../../guides/14-architecture-and-components.md)

这是一组完整的可插入文件，**不是另一个完整 Gradle 工程**。默认插入 [01-basic](../01-basic/README.md)；统一包名 `com.example.myapplication`，每个 Java 类首行与目标包一致。没有真实 API、没有网络调用。

## 本包包括什么

| 功能 | 入口 | 组成 |
|---|---|---|
| 总入口 | ComponentsDemoActivity | 用按钮打开下面的演示 |
| RecyclerView | RecyclerDemoActivity | SimpleItem、SimpleItemAdapter、activity_recycler_example、row_simple_item |
| Fragment | FragmentDemoActivity | ExampleFragment、activity_fragment_host、fragment_example |
| 运行时权限 | RuntimePermissionExample | CAMERA 授权检查；不拍照 |
| 短任务 Service | 总入口的 Start 按钮 | SimpleStartedService；做完停止 |
| 显式内部广播 | 总入口的 Send 按钮，或 Service 完成 | SimpleBroadcastReceiver，exported=false |

所有演示文字放在 `values/components_strings.xml`，采用 `component_` 前缀避免与 BMI 资源冲突。本包默认英文；正式多语言页面应在 `values-zh-rCN/components_strings.xml` 提供同名中文条目，并使用应用的语言切换机制。单独的 RecyclerView / Fragment 计数只示范 UI 状态，不声称已写入 SQLite。

## 先增加一个依赖

在 `app/build.gradle` 的 **dependencies 大括号里面**加入：

```groovy
implementation 'androidx.recyclerview:recyclerview:1.2.1'
```

这是配合当前旧工具链的参考版本；若实验室已有适配版本，应优先使用已验证的版本，不要盲目升级。AppCompat 1.4.1 工程本身已引入所用的 AndroidX Fragment 支持。不要加入 Compose 依赖。修改后点 **Sync Now** 或 **File → Sync Project with Gradle Files**。

## 复制顺序与具体位置

1. 创建下表的 `values/components_strings.xml` 与四个 `layout/*.xml`，全文复制。
2. 在 `app/src/main/java/com/example/myapplication/` 创建九个 Java 类，全文复制。所有类都在同一个包，不需要额外 `R` import。
3. 打开 [manifest-snippet.xml](manifest-snippet.xml)，将 `uses-permission` / `uses-feature` 放到现有 `<manifest>` 下且在 `<application>` 外；将四个 activity、service、receiver 放进现有 `<application>`。**不覆盖已有 Main launcher，不注册 ExampleFragment。**
4. 按下一节在当前 BMI Main 加一个入口按钮。
5. Build → Make Project / Assemble Project，再 Run → Run 'app'，从 BMI 首页进入。

| 完整文件 | 新工程中的目标路径 |
|---|---|
| [ComponentsDemoActivity.java](app/src/main/java/com/example/myapplication/ComponentsDemoActivity.java) | `app/src/main/java/com/example/myapplication/ComponentsDemoActivity.java` |
| [ExampleFragment.java](app/src/main/java/com/example/myapplication/ExampleFragment.java) | `app/src/main/java/com/example/myapplication/ExampleFragment.java` |
| [FragmentDemoActivity.java](app/src/main/java/com/example/myapplication/FragmentDemoActivity.java) | `app/src/main/java/com/example/myapplication/FragmentDemoActivity.java` |
| [RecyclerDemoActivity.java](app/src/main/java/com/example/myapplication/RecyclerDemoActivity.java) | `app/src/main/java/com/example/myapplication/RecyclerDemoActivity.java` |
| [RuntimePermissionExample.java](app/src/main/java/com/example/myapplication/RuntimePermissionExample.java) | `app/src/main/java/com/example/myapplication/RuntimePermissionExample.java` |
| [SimpleBroadcastReceiver.java](app/src/main/java/com/example/myapplication/SimpleBroadcastReceiver.java) | `app/src/main/java/com/example/myapplication/SimpleBroadcastReceiver.java` |
| [SimpleItem.java](app/src/main/java/com/example/myapplication/SimpleItem.java) | `app/src/main/java/com/example/myapplication/SimpleItem.java` |
| [SimpleItemAdapter.java](app/src/main/java/com/example/myapplication/SimpleItemAdapter.java) | `app/src/main/java/com/example/myapplication/SimpleItemAdapter.java` |
| [SimpleStartedService.java](app/src/main/java/com/example/myapplication/SimpleStartedService.java) | `app/src/main/java/com/example/myapplication/SimpleStartedService.java` |
| [activity_fragment_host.xml](app/src/main/res/layout/activity_fragment_host.xml) | `app/src/main/res/layout/activity_fragment_host.xml` |
| [activity_recycler_example.xml](app/src/main/res/layout/activity_recycler_example.xml) | `app/src/main/res/layout/activity_recycler_example.xml` |
| [fragment_example.xml](app/src/main/res/layout/fragment_example.xml) | `app/src/main/res/layout/fragment_example.xml` |
| [row_simple_item.xml](app/src/main/res/layout/row_simple_item.xml) | `app/src/main/res/layout/row_simple_item.xml` |
| [components_strings.xml](app/src/main/res/values/components_strings.xml) | `app/src/main/res/values/components_strings.xml` |

## 在当前基础 Main 加入口：只需两个插入点

### 插入点 A：activity_main.xml

文件：`app/src/main/res/layout/activity_main.xml`。打开 Code 模式，找到现有 `reportBtn` 按钮，在它后面、**内层 `</LinearLayout>` 前面**加入：

```xml
<Button
    android:id="@+id/componentsDemoButton"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="@string/component_hub_title" />
```

若你的工程还有 `layout-land/activity_main.xml`，同样加一个 ID 为 `componentsDemoButton` 的按钮。这样旋转后 `findViewById` 仍能找到它。

### 插入点 B：MainActivity.java

文件：`app/src/main/java/com/example/myapplication/MainActivity.java`。找到 `onCreate`，在 `setContentView(...)` 之后、**onCreate 最后的右大括号之前**加入：

```java
findViewById(R.id.componentsDemoButton).setOnClickListener(v -> {
    startActivity(new android.content.Intent(
            MainActivity.this, ComponentsDemoActivity.class));
});
```

这里用了完整的 `android.content.Intent`，不用再猜是否缺 import。不要把这些行放到类的最外层，也不要替换原来 BMI 的 `reportBtn` 点击逻辑。

## 必测操作与结果

| 演示 | 操作 | 预期 |
|---|---|---|
| RecyclerView | 打开；Add；点某行；长按某行；旋转 | 初始 4 行，加后 5 行；点击显示当前位置，长按删除；旋转保持当前列表 |
| Fragment | 连点 Increase 3 次，再旋转 | count 为 3，仍只有一个 Fragment |
| CAMERA | 点请求并拒绝；再次请求/去设置授权 | 显示真实权限状态；拒绝不影响 BMI；不会拍照 |
| Service | 在可见总入口点 Start；稍后点 Refresh | `1 + ... + 100000 = 5000050000`；短任务后服务停止 |
| Receiver | 点 Send；稍后点 Refresh | `Hello from ComponentsDemoActivity` 出现在最后广播；Logcat tag 为 ComponentsDemo |

Receiver 的 `onReceive` 只做快速处理；Service 的计算放到工作线程，因为 Service 本身并不会自动把所有代码移到后台线程。这里从前台按钮启动短任务，不作为无限后台保活或长期下载实现。INTERNET 是普通 Manifest 权限，不能照搬 CAMERA 的运行时申请流程。

## 验证范围

已实际完成：6 个 XML 解析；9 个 Java 用 JDK 编译器的 Java 8 语法解析模式检查；本包 Java 的 R.id / R.layout / R.string 引用均找到对应资源。语法解析不做 Android 类型链接。本环境没有 Android SDK，不声称这些模块已在模拟器运行。将它们按教程并入已运行的基础工程后完成上表操作。

## 官方参考

- [RecyclerView 版本记录](https://developer.android.com/jetpack/androidx/releases/recyclerview)
- [ViewHolder 当前 position 与 NO_POSITION](https://developer.android.com/reference/androidx/recyclerview/widget/RecyclerView.ViewHolder)
- [创建和恢复 Fragment](https://developer.android.com/guide/fragments/create)
- [请求运行时权限](https://developer.android.com/training/permissions/requesting)
- [Service 与停止生命周期](https://developer.android.com/develop/background-work/services)
- [广播与 receiver](https://developer.android.com/develop/background-work/background-tasks/broadcasts)
