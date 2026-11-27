# 28｜权限、Manifest、测试与调试

## 1. Manifest 的位置和层级

路径：
`app/src/main/AndroidManifest.xml`

基本结构：
```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!-- permissions belong here, before application -->
    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:allowBackup="true"
        android:label="@string/app_name"
        android:theme="@style/Theme.AppCompat.Light">

        <activity
            android:name=".ReportActivity"
            android:exported="false" />

        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

## 2. 普通权限 vs 危险权限

- `INTERNET`：普通权限，只在 Manifest 声明。
- `CAMERA`、部分位置、麦克风等：危险权限，通常还要运行时请求。
- Android 13 通知权限：特定版本需要运行时请求。

运行时权限模板：
`templates/06_components/RuntimePermissionExample.java`

Manifest 还要添加：
```xml
<uses-permission android:name="android.permission.CAMERA" />
```

不要为题目没有用到的权限申请权限。

## 3. JUnit 单元测试

模板：
`templates/07_testing/BmiCalculatorTest.java`

目标路径：
`app/src/test/java/<package>/BmiCalculatorTest.java`

测试纯 Java Model 最容易。右键测试类 → Run。也可 Gradle `test`。

## 4. 手动测试矩阵

| 测试 | 输入 | 预期 |
|---|---|---|
| 正常输入 | 有效年龄 / 数值 | 成功计算 |
| 空输入 | 留空一个字段 | Toast / setError，不崩溃 |
| 非数字 | 输入字母 | 捕获 NumberFormatException |
| 0 / 负数 | 身高或金额 <= 0 | 拒绝 |
| 超范围 | 年龄极大 | 显示错误 |
| 页面跳转 | 点击按钮 | 目标 Activity 打开 |
| 持久化 | 保存后重启 | 资料 / 历史仍存在 |
| 同日覆盖 | 同日期保存两次 | 只有一条最新记录 |
| 旋转屏幕 | portrait ↔ landscape | 不崩溃、状态按要求保留 |
| 空历史 | 无记录 | 显示 Empty State |
| API 错误 | Mock Error / HTTP 非 2xx | 显示错误，不崩溃 |

## 5. Logcat 如何定位崩溃

1. Android Studio 底部打开 Logcat。
2. 设备选当前 Pixel Emulator。
3. App 过滤选你的 package。
4. 搜索 `FATAL EXCEPTION`。
5. 从第一条 `Caused by:` 往下找你自己的 Java 文件和行号。
6. 修复最早的根因，不要只修最后一条连锁错误。

## 6. Build Output vs Logcat

- Build Output：编译期错误（XML、Java、Gradle、资源）。
- Logcat：运行期错误（NullPointerException、数据库错误、崩溃）。
- Run：安装 / 启动任务的输出。
