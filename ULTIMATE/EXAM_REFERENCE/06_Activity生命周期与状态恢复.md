# 06｜Activity 生命周期与状态恢复

## 1. 常见生命周期

首次打开：
`onCreate → onStart → onResume`

被另一个 Activity 覆盖：
可能 `onPause → onStop`。

按 Home：
通常 `onPause → onStop`，不一定销毁。

旋转屏幕：
默认通常销毁旧 Activity，再创建新 Activity：
`onPause → onStop → onDestroy → onCreate → onStart → onResume`。

## 2. onCreate 放什么

- `setContentView`
- `findViewById`
- 设置点击监听
- 获取 Intent extras
- 创建 ViewModel
- 观察 LiveData
- 加载初始数据

不要把耗时网络请求放主线程。

## 3. 保存临时输入

```java
@Override
protected void onSaveInstanceState(@NonNull Bundle outState) {
    super.onSaveInstanceState(outState);
    outState.putString("age", ageET.getText().toString());
}
```

恢复：
```java
if (savedInstanceState != null) {
    ageET.setText(savedInstanceState.getString("age", ""));
}
```

## 4. ViewModel 与永久存储

ViewModel 通常在旋转屏幕时保留，但不是永久存储。进程被杀后不能保证还在。跨 App 重启保存用 SharedPreferences / SQLite。

## 5. 不要在 onDestroy 清空用户数据

Activity 销毁可能只是旋转屏幕。不要在 onDestroy 删除 SQLite 或清除 SharedPreferences。
