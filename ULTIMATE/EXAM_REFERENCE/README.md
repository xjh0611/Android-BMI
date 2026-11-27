# EE5415 Android Coding Exam Reference｜终极离线考试资料库

本资料库与 `BMI-Storage-MVVM` A5 工程一起打包。目标是在允许查阅已提交作业和本资料库的考试条件下，从零新建 Java + XML Android 项目，快速定位功能代码、准确路径、Gradle 操作和错误处理方法。

## 第一次使用

1. 先读 `00_终极考试导航_题目一看就知道.md`。
2. 再读 `00_READ_FIRST_考试时先看.md`。
3. 用 `CODE_INDEX.md` 找完整 Java / XML / Gradle 文件。
4. 通过 `30_MD查看器下载与使用.md` 安装 / 使用 VS Code 查看 Markdown。
5. 考试前按 `35_离线考试依赖缓存与新项目验证.md` 做断网演练。

## 文档总目录

| 文件 | 内容 |
|---|---|
| `00_终极考试导航_题目一看就知道.md` | 题干关键词 → 文件和技术 |
| `00_READ_FIRST_考试时先看.md` | 考试时执行总流程 |
| `01_环境版本与A1基础.md` | Setup PDF、课程环境版本 |
| `02_从零新建Java_XML项目.md` | Welcome → New Project → Hello World |
| `03_AndroidStudio界面导航.md` | Android / Project 视图、按钮和快捷键 |
| `04_Gradle_Sync_Build_Run_APK.md` | Sync、Build、Run、APK |
| `05_项目结构与文件定位.md` | Java / XML / Manifest / Resource 路径 |
| `06_Activity生命周期与状态恢复.md` | 生命周期、旋转、临时状态 |
| `07_Intent_Bundle_页面跳转.md` | 页面跳转和参数传递 |
| `08_XML布局与常用控件.md` | XML、EditText、Spinner、Button 等 |
| `09_输入校验_Toast_Dialog.md` | 校验、异常、Toast、Dialog |
| `10_中英文多语言.md` | strings、LocaleHelper |
| `11_OptionsMenu_ContextMenu.md` | Options / Context Menu、复制、分享 |
| `12_横竖屏适配.md` | layout / layout-land |
| `13_MVP_MVVM_MVI架构.md` | 三种架构对比与选型 |
| `14_SharedPreferences.md` | 用户设置持久化 |
| `15_SQLite数据库.md` | SQLite CRUD、唯一键、事务 |
| `16_ViewModel_LiveData_Repository.md` | MVVM、LiveData、后台线程 |
| `17_HTTP_API_JSON_线程.md` | HTTP、JSON、API、离线 Mock |
| `18_Canvas折线图.md` | Canvas、Paint、Path、坐标映射 |
| `19_Service_BroadcastReceiver_Fragment.md` | Android Components |
| `20_常见错误排查.md` | Gradle、XML、Java、ADB、SQLite、API |
| `21_考试从零到APK全流程.md` | 全流程执行清单 |
| `22_题目关键词映射与组合题.md` | 常见题目组合 |
| `23_A2-A5作业知识地图_A1资料说明.md` | 前五次作业知识地图与资料边界 |
| `24_离线考试注意事项.md` | 离线依赖、Mock API |
| `25_一页速查.md` | 高频路径和代码 |
| `26_A5当前工程核验报告.md` | A5 静态检查与待确认项 |
| `27_常用控件扩展与日期时间选择.md` | ListView、RecyclerView、DatePicker、TimePicker |
| `28_权限_Manifest_测试与调试.md` | 权限、JUnit、Logcat |
| `29_考试练习题与快速作答框架.md` | 组合练习场景 |
| `30_MD查看器下载与使用.md` | VS Code / Obsidian 下载和查看 Markdown |
| `31_考试题目拆解与功能决策树.md` | 需求拆解与技术决策 |
| `32_SQL数据库设计与查询速查.md` | SQL、Cursor、聚合、唯一键 |
| `33_考试时间分配与最终交付检查.md` | 时间管理、测试和提交 |
| `34_复制模板后的适配检查表.md` | package、R、Manifest、Gradle 适配 |
| `35_离线考试依赖缓存与新项目验证.md` | 断网演练和依赖缓存 |
| `36_常见功能组合配方.md` | 12 类常见组合任务 |
| `37_Android术语速查.md` | 高频 Android 术语 |
| `FINAL_PACKAGE_REPORT.md` | 本次打包和静态检查结果 |
| `CODE_INDEX.md` | 每个代码模板的准确目标路径 |
| `A5_SOURCE_MAP.md` | 当前 A5 真实源码路径 |
| `SOURCE_PROVENANCE.md` | A2–A5 与 Setup PDF 来源说明 |

## 完整代码在哪里

所有独立 Java / XML / Gradle 模板在 `templates/`：

- `00_gradle/`：项目级 / app 级 Gradle、Groovy / Kotlin DSL。
- `01_basic_bmi/`：基础 BMI MainActivity、ReportActivity、Model、XML、Manifest、strings。
- `02_architecture/MVP/`：MVP 完整架构源文件。
- `02_architecture/MVVM/`：MVVM 完整架构源文件。
- `02_architecture/MVI/`：MVI 完整架构源文件。
- `02_architecture/shared_resources/`：A3 三个版本共用的资源。
- `03_ui/`：LocaleHelper、菜单、横竖屏和资源。
- `04_storage/`：A5 SharedPreferences、SQLite、History、Canvas。
- `05_ai/`：A4/A5 AI Repository、ViewModel 和离线 Mock。
- `06_components/`：Service、BroadcastReceiver、Fragment、权限示例。
- `07_testing/`：JUnit 测试模板。
- `08_widgets/`：RecyclerView、Adapter、Row XML。

**必须先看 `CODE_INDEX.md`。** 不同模板的 Java package、资源 ID、Gradle 依赖可能不同；复制后要按 `34_复制模板后的适配检查表.md` 检查。

## 资料来源边界

- A2、A3、A4、A5 内容根据提供的作业 ZIP 提取或整理。
- A1 当前只有 Setup PDF，没有 A1 作业源码，因此不虚构 A1 作业题目。
- 课程版本信息来自 Setup PDF 和 A5 Gradle 配置，文档中明确区分两者。
- 考试题目未公开，组合题和练习题属于备考推演，不代表老师已确认的考试题。

## 离线提醒

VS Code Markdown Preview 内置，不需要额外插件。考试前先安装软件、解压资料、测试搜索和预览，并在断网状态下验证 Gradle 依赖是否已缓存。
