# 实际验证与适用范围

核验日期：2026-11-27。结果针对本次资料包，不代表用户机器或实验室已完成安装与验收。

## 实际执行的检查

| 检查 | 实际结果 | 能证明什么 |
|---|---|---|
| 原ULTIMATE逐文件SHA-256 | 162/162与原归档一致 | 44份Markdown、118个模板/资源完整保留 |
| 新增Java语法解析 | 36个Java文件，0语法错误 | Java 8语法可解析；不包含Android类型链接 |
| 新增XML解析 | 36个XML文件，0解析错误 | XML结构完整，包括组件Manifest合并示例 |
| 新示例R与资源引用 | 没有发现缺失定义 | Java引用的自有ID/layout/string等在对应包内存在 |
| 新文档相对文件链接 | 最终校验无缺失，见[检查明细](verification/check-results.json) | 点击引用有对应文件或目录；不声称测试了远端网络 |
| 基础BMI纯Java | 27条断言通过 | 正常计算、原分类边界、儿童表、异常输入与数值边界 |
| 增强BMI纯Java | 27条断言通过 | 同一套模型在增强目录中的实际副本行为一致 |
| 金额纯Java | 15条断言通过 | 整数分、两位小数、空/非法/负数/溢出与上限 |
| 桌面SQLite语义 | 15条断言通过 | 日期/用户规则、同日最新、多条记录、更新删除、月份边界、LIKE字面值、事务回滚 |
| 常见密钥格式扫描 | 未发现命中 | 包内文本未出现扫描模式匹配的真实Key形态 |
| 上传分批 | 每批<=90文件，合并逐路径哈希等于仓库树 | 分批无丢失、无同一路径重复，符合官方100文件上限 |
| ZIP完整性 | testzip无损坏条目，文件名无路径越界 | 压缩包结构可正确解压 |

SQL测试使用从本次Java源文件抽出的CREATE TABLE语句；fixtures记录源文件哈希。测试平台为桌面Python SQLite，不能代替Android SQLiteOpenHelper集成测试。两套BMI各27项是对两个实际副本的运行，不是54个不同设计的测试案例。

## 没有执行的项目

- 未安装Android SDK、构建工具和模拟器，未执行assembleDebug或生成新APK。
- 未验证用户Windows/实验室本地的JDK、Gradle缓存、SDK和设备状态。
- 未调用真实Qwen API，不验证任何用户Key、账号额度或在线服务可用性。
- 没有代用户在GitHub创建仓库或发布文件。教程提供上传操作，仓库地址在用户实际创建后才存在。
- 未把新增资料写回Canvas，也未更改旧A5提交。

Java编译通过JDK21的编译器模块执行，使用-source 8 -target 8；本环境不提供完整--release 8平台符号表。该结果证明纯模型与金额逻辑能在当前JDK执行，不等于证明所有Android平台API兼容。

## 已完成的人工/交叉核对

- Main与Report的Intent key/type、包名和资源ID一致。
- 增强Main/Report的竖屏与横屏布局均包含Activity绑定的ID。
- Report渲染不写库，保存由有效提交触发；加载和错误有明确状态。
- Records查询切换/失败不显示上一用户旧行，回主线程时再次检查查询版本。
- 编辑草稿在观察状态前恢复，避免旋转恢复重新塞回已清空的旧值。
- 组件包Manifest只合并指定节点，不覆盖已有Launcher；Recycler点击检查NO_POSITION。
- 所有演示记录明确标注，不把模拟记录或模拟API数据称为真实结果。

## 用户机器最后要做什么

按guides/09-test-and-submit.md执行Build→Run→功能验收；遇到实际Gradle或Logcat错误，按guides/06-troubleshooting.md先看第一条具体错误。完成这些后，才把自己的工程称为能在该环境运行。

辅助文件：verification/validate_reference.py、JavaSyntaxCheck.java、sql_behavior_check.py及各示例verification中的纯Java测试。它们用于考前维护检查，不必复制进Android app/src/main。
