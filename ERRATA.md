# 旧材料适配注意点

原ULTIMATE保留原样，避免旧内容遗漏。以下提示帮助你在新工程里使用它，而不是把归档当一套可以混贴的App。

## 1. 包名存在三种历史写法

- 原基础BMI/架构/A5主体多为com.example.bmi。
- 某些通用组件模板第一行是com.example.bmi.exam。
- 新examples统一com.example.myapplication。

namespace决定应用R类所在包，applicationId不同并不会自动改变Java包名。旧组件若直接放到另一个包，需要改package并正确import R；新04-ui-components已统一包名和依赖。

## 2. 同名文件不表示协议相同

旧A2原文件、旧基础模板、A5、这次新示例的Main/Report可能采用不同extras类型和不同资源ID。本次01-basic/02-enhanced统一int/double/String。旧A5原工程保留自己的String协议。

换Main要同时对照Report、布局、strings和Manifest。不要只因为文件名一样就互换。

## 3. 归档中的通用组件不都是整页

原Recycler模板有模型与Adapter、布局，但实际宿主Activity需要接线。原Fragment模板也需要宿主容器与事务。新04组件包提供完整宿主和统一入口，按14章练习。

## 4. 某些历史文件是片段

例如manifest_components_snippet.xml只把指定节点放进已有Manifest，不能替换整个文件。文件名带A2_original、_A5的历史模板有说明性后缀，复制到目标工程时按照CODE_INDEX中的目标文件名。

## 5. 原A5与改进教学副本不同

原A5在Report渲染时保存当天记录；新02增强版把保存放到Main的有效提交，由MeasurementViewModel在后台执行，Report只渲染。学习和新实验优先用新02整套，原A5用于对照。

原图按数据点序号排列；新图按日期间隔。请读对应实现，不把两者的行为混在一起描述。

## 6. 工具链不是越新越好

旧compileSdk32组合不能无条件采用最新AndroidX依赖；新AGP工程也不能随便换旧wrapper。配套版本见01、05、06章。已有正常运行环境先保留。

## 7. 考试准备假设已经更新

旧文档中的“纯离线”与“把额外资料夹进Canvas作业”准备方式已不适用2026-11-27通知。当前指南放在仓库根README、REFERENCE_STATUS和guides中。

## 8. A1和APK的完成声明

本包没有核实A1完整题干，也没有重新构建原A5 APK。新Android源码的验证边界见VERIFICATION。源文件齐全、纯Java测试通过，与Android构建成功、设备功能验收是不同层次。
