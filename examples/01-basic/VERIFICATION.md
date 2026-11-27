# 验证范围

- XML：本目录 AndroidManifest 与资源文件已用 XML 解析器逐个检查。
- Java 模型：`BmiCalculator.java` 与 `verification/ModelSmokeTest.java` 已用 JDK 21 自带编译器模块、`-source 8 -target 8` 编译；执行得到 `PASS: 27 model assertions`。两个示例模型内容一致。
- 测试覆盖：175 cm / 68 kg 的 22.20、70 kg 的 22.86、成人阈值、儿童表边界与性别差别、结果数值溢出/下溢、年龄下/上界、0/负数/NaN/Infinity 等输入。
- 没有调用真实 LLM API，没有使用真实 key；没有在本环境构建 APK或运行模拟器，因为当前缺 Android SDK。
- Java 8 的 source/target 编译在 JDK 21 上出现 bootstrap class path 提示，不等于 Android 平台运行验证。App 的 AndroidX 依赖、资源链接、设备生命周期仍需按 README 在目标环境验收。

## 本机复查模型

在当前示例根目录打开 CMD，使用已安装的 JDK：

```bat
mkdir model-check
javac -source 8 -target 8 -d model-check app\src\main\java\com\example\myapplication\model\BmiCalculator.java verification\ModelSmokeTest.java
java -cp model-check ModelSmokeTest
```

`verification` 测试不修改业务数据。模型分类阈值沿用课程原作业，只验证代码行为一致性。
