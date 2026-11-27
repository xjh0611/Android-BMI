# 16｜ViewModel、LiveData、Repository 与线程

## 1. MVVM 分工

- View：Activity / Fragment，只负责 UI 和接收点击。
- ViewModel：页面状态、业务操作。
- Repository：数据来源统一入口，例如 SQLite、SharedPreferences、HTTP。
- Model：实体 / 计算逻辑。

## 2. 获取 ViewModel 和观察状态

```java
BmiViewModel viewModel =
        new ViewModelProvider(this).get(BmiViewModel.class);

viewModel.getState().observe(this, state -> {
    if (state == null) return;
    if (state.error != null) {
        // 显示错误
    } else if (state.result != null) {
        // 更新 UI
    }
});
```

## 3. LiveData

```java
private final MutableLiveData<String> message = new MutableLiveData<>();

public LiveData<String> getMessage() {
    return message;
}
```

- `MutableLiveData`：ViewModel 内部可修改。
- `LiveData`：对外只读。
- `setValue()`：主线程调用。
- `postValue()`：可从后台线程调用。

## 4. 后台线程与主线程

数据库 / 网络在后台线程执行；更新 UI 在主线程。

```java
private final ExecutorService executor =
        Executors.newSingleThreadExecutor();
private final Handler mainHandler =
        new Handler(Looper.getMainLooper());

public void loadData() {
    executor.execute(() -> {
        List<Record> result = repository.loadRecords();
        mainHandler.post(() -> records.setValue(result));
    });
}
```

## 5. 不要把 Activity 引用放进 ViewModel

不要保存 `MainActivity activity` 字段，否则可能造成 Activity 泄漏。让 ViewModel 暴露 LiveData，由 Activity observe。

## 6. ViewModel 不是永久存储

旋转屏幕时 ViewModel 通常保留；进程被杀或 App 重启后，状态不保证保留。长期保存使用 SharedPreferences / SQLite。

## 7. A5 对应文件

- `templates/05_ai/BmiViewModel_A4_A5.java`
- `templates/04_storage/HistoryViewModel.java`
- `templates/04_storage/BmiHistoryRepository.java`
