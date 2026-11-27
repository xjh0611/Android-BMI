# 11｜前面几次作业的知识地图

本表基于本对话中提供的作业要求，以及原ULTIMATE和A5源码。A1完整题干未在当前资料中得到核实，因此不编造A1的具体评分项；环境建立部分作为基础主题保留。

| 阶段 | 已知目标/知识 | 现在去哪里练 |
|---|---|---|
| A1 / 环境基础 | Android Studio、SDK/AVD、项目结构、Java/XML、构建运行；具体A1题干需看老师原文件 | [01新建](01-new-project.md)、[05按钮](05-android-studio-buttons.md)、[原环境材料](../ULTIMATE/EXAM_REFERENCE/01_环境版本与A1基础.md) |
| A2 基础BMI | 输入年龄/性别/身高/体重，计算并显示报告；旧源码含成人/儿童分类与严重提示 | [02基础BMI](02-basic-bmi-step-by-step.md)、[01-basic完整文件](../examples/01-basic/README.md) |
| A3 Enhanced BMI | 中英、Options/Context Menu、横屏；MVP/MVVM/MVI三套 | [03增强](03-enhanced-bmi-step-by-step.md)、[14架构](14-architecture-and-components.md)、[原三架构](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/) |
| A4 API | 发送BMI+年龄+性别，报告里显示LLM建议，语言跟随App，选一种架构 | [AiRepository](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ai/AiRepository.java)、[10网络配方](10-functional-recipes.md) |
| A5 Storage | SharedPreferences记住年龄/性别/身高；SQLite每日最新BMI；一月趋势至少4数据点 | [03增强](03-enhanced-bmi-step-by-step.md)、[09验收](09-test-and-submit.md)、[13SQL](13-sql-and-state-recipes.md) |

## A3四张截图在验证什么

1. Report中文竖屏：报告文字与语言资源正确。
2. Main英文横屏：主布局横屏可用，字段和按钮可见。
3. Menu中文横屏：ActionBar/Toolbar、Options Menu和资源翻译配套。
4. Context Menu英文竖屏：在指定View长按触发你自己的上下文菜单。

新练习以MVVM为主线，不需要为了学习同时打开三个同名工程。老师题目若指定其他架构，再按14章选对应组合。

## A4真正可迁移到考试的知识

HTTP请求、JSON、后台线程、加载/成功/失败状态、语言字段、超时、权限、生命周期。接口服务换了以后，请求URL、鉴权和JSON结构必须按实际接口改。旧资料中的模型名称和服务地址是原例子配置，不代表所有账号/地区都能用。

## A5最容易误判的完成条件

- 只填过一次输入框，还不证明下次启动能恢复。
- 只看到历史行，还不证明第二次同日计算会覆盖旧值。
- 同一天计算四次，日期唯一表里仍应只有一条。
- 图上四个点应该代表四个不同日期；示例数据应标注。
- 报告旋转不应重新保存旧测量。
- 最近30天与同一个自然月是两个查询范围，按题目所需选择。

## 把五次内容串起来

界面输入 → 校验/模型 → 页面传值 → 多语言与布局 → 架构分层 → 网络/数据库 → 状态显示 → 测试与APK。

更难的题通常是在这条链上增加字段、列表、筛选、统计或异步状态，并不需要每次从完全陌生的技术开始。练习时至少把[记录工具](12-records-lab-step-by-step.md)完整做一遍。

## 提交文件名不要沿用旧作业

A3、A4曾用StudentID_StudentName_AssignmentID.zip；你提供的A5题干却写Assignment07_StudentName_StudentID.zip。考试最终命名要看考试题，不要因这个历史差异自行猜一个作业编号。

本参考仓库是学习资料包，不能直接当考试或A5答案ZIP提交。
