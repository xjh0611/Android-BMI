# 03｜Android Studio 界面导航：看哪里、点哪里

## 1. Android / Project / Project Files

左侧文件树顶部下拉框：

- **Android**：按 Android 概念分组（manifests / java / res / Gradle Scripts），日常开发方便。
- **Project**：按磁盘真实文件夹显示，适合考试找 `app/src/main/...` 和 Gradle 文件。
- **Project Files**：更接近文件系统展示，能看到隐藏配置等。

切换视图不会修改文件，只改变展示方式。

## 2. 两个 build.gradle

| 真实路径 | Android 视图显示 | 内容 |
|---|---|---|
| `项目根目录/build.gradle` | build.gradle (Project) | 插件版本、项目级配置 |
| `项目根目录/app/build.gradle` | build.gradle (Module: app) | applicationId、SDK、dependencies、Java 版本 |

找不到 app/build.gradle：
1. Android 视图展开 Gradle Scripts。
2. 找 `build.gradle (Module: app)`。
3. 或切换 Project 视图，展开 app 文件夹。

## 3. 常用工具窗口

- **Build**：编译 task、错误文件、行号。
- **Run**：App 安装和启动日志。
- **Logcat**：运行时崩溃、异常、Log.d。
- **Device Manager**：创建 / 启动虚拟设备。
- **Gradle**：查看 Gradle task。
- **Problems**：IDE 静态问题，不一定等于 Build 错误。

## 4. 常用菜单

| 目标 | 菜单 |
|---|---|
| 新建项目 | File → New → New Project |
| 打开工程 | File → Open，选包含 settings.gradle 的目录 |
| Gradle Sync | File → Sync Project with Gradle Files；或 Gradle 文件上方 Sync Now |
| Make | Build → Make Project |
| Rebuild | Build → Rebuild Project |
| Build APK | Build → Build Bundle(s) / APK(s) → Build APK(s) |
| 运行 | Run → Run 'app'，或绿色三角形 |
| 设置 | File → Settings |
| 搜索文件 | Ctrl+Shift+N |
| 全局搜索 | Ctrl+Shift+F |

## 5. 快捷键

- `Shift + F10`：Run 当前运行配置。
- `Ctrl + F9`：Make Project（默认 Windows Keymap；不确定时用菜单）。
- `Ctrl + Shift + N`：Go to File。
- `Double Shift`：Search Everywhere。
- `Ctrl + F`：当前文件查找。

## 6. CMD 与 PowerShell

CMD 提示符常见 `C:\Users\...>`；PowerShell 常见 `PS C:\Users\...>`。

CMD 启动：
```cmd
"D:\Android\Sdk\emulator\emulator.exe" -avd "Pixel_6_API_33"
```

PowerShell 启动：
```powershell
& "D:\Android\Sdk\emulator\emulator.exe" -avd "Pixel_6_API_33"
```

PowerShell 执行带引号的程序路径时通常要加调用运算符 `&`。
