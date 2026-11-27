# 19｜Service、BroadcastReceiver、Fragment（Android Components 补充）

课程组件主题包含 Activity、Service、Broadcast Receiver、Intent、Manifest、Fragment、View。

## 1. Activity

有 UI 的页面组件。常见生命周期：onCreate、onStart、onResume、onPause、onStop、onDestroy。

## 2. Service

Service 没有自己的 UI，是组件，不代表自动有后台线程。耗时工作仍要放后台线程。现代 Android 对后台 Service 有限制；考试题目明确要求 Service 时再用。

模板：
`templates/06_components/SimpleStartedService.java`

Manifest 片段：
`templates/06_components/manifest_components_snippet.xml`

启动：
```java
Intent intent = new Intent(this, SimpleStartedService.class);
intent.putExtra("task", "sync");
startService(intent);
```

## 3. BroadcastReceiver

接收广播。`onReceive()` 应快速返回，不要执行长时间任务。

模板：
`templates/06_components/SimpleBroadcastReceiver.java`

可通过动态注册或 Manifest 静态注册。Android 新版本对 exported、广播限制有要求，按题目和 API 版本设置。

## 4. Fragment

Fragment 是 Activity 内可复用 UI 部分。

```java
getSupportFragmentManager()
        .beginTransaction()
        .replace(R.id.fragmentContainer, new ExampleFragment())
        .commit();
```

模板：
- `templates/06_components/ExampleFragment.java`
- `templates/06_components/fragment_example.xml`
- `templates/06_components/activity_fragment_host.xml`

需要 AppCompat / AndroidX Fragment 依赖。

## 5. Intent 的不同用法

- 显式 Activity 跳转：`new Intent(this, TargetActivity.class)`。
- 系统隐式动作：`ACTION_SEND` / `ACTION_VIEW`。
- 广播：`sendBroadcast(intent)`。

都用 Intent 类，但目标组件不同。
