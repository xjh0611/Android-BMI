# 技术资料出处

整理日期：2026-11-27。具体软件界面会随版本改变，因此同时保留旧版课程环境与新版常见入口说明。以下优先使用Android、GitHub、SQLite和服务商的官方文档。

## 材料本身

- 原 EXAM_REFERENCE_ULTIMATE：本仓库 ULTIMATE/EXAM_REFERENCE，162个原文件的哈希清单在verification目录。
- 原A5源码：a5-source。新示例保留旧BMI计算表，同时协调包名、Intent类型与资源依赖。
- 考试规则：用户提供的2026-11-27 Canvas公告原文，查阅方式摘要见REFERENCE_STATUS.md。
- 新增范例与教程：考前AI辅助整理，本仓库明确区分实际测试和未执行的Android验证。

## Android环境与构建

- [创建项目](https://developer.android.com/studio/projects/create-project)
- [AGP 7.3版本兼容说明](https://developer.android.com/build/releases/agp-7-3-0-release-notes)
- [Java/JDK版本](https://developer.android.com/build/jdks)
- [构建与运行](https://developer.android.com/studio/run)
- [命令行构建](https://developer.android.com/build/building-cmdline)
- [准备发布构建](https://developer.android.com/build/build-for-release)
- [模拟器命令行](https://developer.android.com/studio/run/emulator-commandline)
- [ADB](https://developer.android.com/tools/adb)
- [模拟器截图](https://developer.android.com/studio/run/emulator-take-screenshots)
- [Database Inspector](https://developer.android.com/studio/inspect/database)

## Android功能

- [Activity生命周期](https://developer.android.com/guide/components/activities/activity-lifecycle)
- [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [LiveData](https://developer.android.com/topic/libraries/architecture/livedata)
- [本地化资源](https://developer.android.com/guide/topics/resources/localization)
- [菜单](https://developer.android.com/develop/ui/views/components/menus)
- [SharedPreferences](https://developer.android.com/training/data-storage/shared-preferences)
- [SQLite存储](https://developer.android.com/training/data-storage/sqlite)
- [自定义View绘图](https://developer.android.com/develop/ui/views/layout/custom-views/custom-drawing)
- [RecyclerView](https://developer.android.com/develop/ui/views/layout/recyclerview)
- [Fragment](https://developer.android.com/guide/fragments)
- [运行时权限](https://developer.android.com/training/permissions/requesting)
- [Service](https://developer.android.com/guide/components/services)
- [Broadcast](https://developer.android.com/develop/background-work/background-tasks/broadcasts)

## SQL

- [SQLite冲突解决](https://www.sqlite.org/lang_conflict.html)
- [事务](https://www.sqlite.org/lang_transaction.html)
- [ALTER TABLE](https://www.sqlite.org/lang_altertable.html)

## API

- [百炼文本生成API参考](https://help.aliyun.com/zh/model-studio/qwen-api-reference/)

接口地址、可用模型、Key所属区域与额度以账号和当前服务文档为准。本包不使用真实Key调用接口，也不提供价格/额度保证。

## GitHub网页使用与上传

- [新建仓库](https://docs.github.com/en/repositories/creating-and-managing-repositories/creating-a-new-repository)
- [上传文件与浏览器限制](https://docs.github.com/en/repositories/working-with-files/managing-files/adding-a-file-to-a-repository)
- [查找文件](https://docs.github.com/en/search-github/searching-on-github/finding-files-on-github)
- [GitHub Desktop首次仓库](https://docs.github.com/en/desktop/overview/creating-your-first-repository-using-github-desktop)

本次分批上传设计对应官方浏览器一次至多100文件、每文件至多25MiB的规则；每批保留90文件上限余量。上传在考前完成，考试只按教师允许的网页查阅方式使用。
