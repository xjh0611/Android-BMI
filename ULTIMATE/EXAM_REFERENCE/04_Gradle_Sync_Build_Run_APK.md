# 04｜Gradle、Sync Now、Build、Run、APK

## 1. 三个动作的区别

| 动作 | 做什么 | 什么时候用 |
|---|---|---|
| Sync Now | 重新解析 Gradle 文件、插件、依赖和模块模型 | 修改 build.gradle / settings.gradle / 插件 / 依赖后 |
| Build | 编译代码、资源、Manifest | 修改 Java / XML 后验证 |
| Run | 构建、安装到设备并启动 App | 想实际运行时 |

Java/XML 改动通常不必手动 Sync；Gradle 依赖 / 插件改动要 Sync。

## 2. 版本概念

- Android Studio：IDE。
- AGP：Android Gradle Plugin。
- Gradle：执行构建的工具，版本由 wrapper 指定。
- JDK：运行 Gradle / 编译 Java 的工具链。
- compileSdk：编译时可引用的 Android API。
- targetSdk：声明针对的 Android 行为版本。
- minSdk：最低支持系统版本。
- Emulator API：模拟器运行的系统版本。

A5 已验证配置：AGP 7.3.1、Gradle 7.4、compileSdk 32、targetSdk 32、minSdk 21、Java 8。

## 3. 依赖写在哪里

`app/build.gradle`：
```groovy
dependencies {
    implementation 'androidx.appcompat:appcompat:1.4.1'
    implementation 'com.google.android.material:material:1.5.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.3'
    implementation 'androidx.lifecycle:lifecycle-viewmodel:2.5.1'
    implementation 'androidx.lifecycle:lifecycle-livedata:2.5.1'
}
```
只有使用 MVVM / LiveData 时才需要 Lifecycle 依赖。添加依赖后点 Sync Now。

## 4. Build 菜单

- Make Project：增量构建。
- Rebuild Project：清理后重新构建，适合最终检查。
- Build APK(s)：生成 debug APK。
- Analyze APK：查看 APK 内容，不是生成 APK。

APK 默认位置：
`app/build/outputs/apk/debug/app-debug.apk`

## 5. 命令行

在有 `gradlew.bat` 的项目根目录：
```cmd
gradlew.bat assembleDebug
gradlew.bat test
gradlew.bat --offline assembleDebug
```

Offline 只能用本机缓存；没缓存的依赖无法下载。

## 6. 纯离线关键

- 先确认 A5 的 Gradle Sync / Rebuild 成功。
- 保留 Gradle 7.4 / AGP 7.3.1 和已缓存依赖。
- 不要临时升级插件。
