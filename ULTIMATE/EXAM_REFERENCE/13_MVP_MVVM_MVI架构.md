# 13｜MVP、MVVM、MVI：区别、文件组织和考试选型

## 1. 三种架构一句话记忆

- **MVP**：Activity/View 把用户动作交给 Presenter；Presenter 调 Model；Presenter 通过 View 接口更新界面。
- **MVVM**：Activity/View 调 ViewModel；ViewModel 暴露 LiveData/状态；Activity 观察状态并更新 UI。
- **MVI**：View 把用户动作转换成 Intent/Event；Store/Reducer 根据 Intent 生成新的 State；View 根据 State 统一渲染。

## 2. 你 A3 的真实文件

### MVP

A3 工程 `BMI-MVP`：
- `app/src/main/java/com/example/bmi/model/BmiCalculator.java`
- `app/src/main/java/com/example/bmi/presenter/BmiPresenter.java`
- `app/src/main/java/com/example/bmi/MainActivity.java`
- `app/src/main/java/com/example/bmi/ReportActivity.java`

代码模板：
`templates/02_architecture/MVP/`

### MVVM

A3 工程 `BMI-MVVM`：
- `model/BmiCalculator.java`
- `viewmodel/BmiViewModel.java`
- `MainActivity.java`
- `ReportActivity.java`

代码模板：
`templates/02_architecture/MVVM/`

### MVI

A3 工程 `BMI-MVI`：
- `model/BmiCalculator.java`
- `mvi/BmiIntent.java`
- `mvi/BmiState.java`
- `mvi/BmiStore.java`
- `MainActivity.java`
- `ReportActivity.java`

代码模板：
`templates/02_architecture/MVI/`

## 3. 对比表

| 维度 | MVP | MVVM | MVI |
|---|---|---|---|
| 中间层 | Presenter | ViewModel | Store / Reducer |
| View 如何发起操作 | 调 Presenter 方法 | 调 ViewModel 方法 | Dispatch Intent |
| UI 如何更新 | View Interface 回调 | LiveData / Observable | State 更新后统一 render |
| 数据流 | 可双向调用 | 通常 View → VM → View | 强调单向数据流 |
| 状态组织 | 可分散在 View/Presenter | ViewModel 持有状态 | 通常一个 State 表达页面状态 |
| 复杂度 | 中 | 中 | 相对高 |
| 适合 | 传统 Activity 项目 | 常见 Android 页面 | 事件多、状态变化复杂 |

## 4. 考试选型

- 题目指定架构：严格照题目。
- 题目没指定：MVVM 是你 A4/A5 最容易复用的选择。
- 题目要求 Presenter + View Interface：MVP。
- 题目要求 Intent/Event + 单一 State + 单向数据流：MVI。

**不要把三种架构混在一个 Activity 中。** 一个作业选一种，保持职责清楚。

## 5. MVVM 最小流程

1. 新建 Model：数据结构 / 计算。
2. 新建 Repository：数据读写。
3. 新建 ViewModel：调用 Model / Repository，暴露 LiveData。
4. Activity 获取 ViewModel。
5. Activity observe LiveData。
6. 用户点击时调用 ViewModel 方法。
7. ViewModel 更新状态，Activity 自动收到变化。

## 6. 常见考试误区

- ViewModel 不是 Android `View`。
- MVI 的 `BmiIntent` 不是 `android.content.Intent`。
- LiveData 不会自动创建 UI；Activity 仍然要 observe。
- 不要把 Activity 引用保存在 ViewModel。
- Repository 不应持有 Activity；通常用 Application Context 或构造时传入 Context 并立即转 applicationContext。
