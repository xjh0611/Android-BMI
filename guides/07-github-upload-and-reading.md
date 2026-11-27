# 07｜考前上传到 GitHub，考试时用浏览器查阅

[回首页](../README.md) · [排错](06-troubleshooting.md) · [考试演练](08-three-hour-rehearsal.md)

**本章分成两段：A 是现在考前上传；B 是之后在浏览器里找资料。** 上传只准备一次。考试时不需要 GitHub Desktop、`git clone` 或下载整包。

这份资料用于考前学习与编程参考。老师给出的规则明确允许 GitHub 网页访问，禁止下载/克隆整个项目，禁止考试使用 AI 生成答案或远程协助。操作范围以老师通知和当次题目为准；这里的“复制代码到自己工程”的练习步骤属于考前演练，不把通知中没有明确写出的复制权限自行扩大。

## A1. 先认识你下载的文件

压缩包解压后，正式资料目录叫 `EE5415_BMI_WEB_REFERENCE`。仓库根目录最终应该直接看到 `README.md` 和 `guides`、`examples`、`ULTIMATE` 等目录。

| 看到的内容 | 用途 | 应否直接作为仓库根目录内容 |
|---|---|---|
| `README.md` | GitHub 首页导航 | 是 |
| `guides/` | 新增逐步教学、排错、上传指南 | 是 |
| `examples/` | 新配套完整代码文件 | 是 |
| `ULTIMATE/` | 旧版全部资料与模板 | 是 |
| 其他随包提供的源码/索引目录 | 查看根目录说明 | 是，按包内结构保留 |
| `UPLOAD_BATCHES/batch-01/` 等 | 为浏览器分批上传准备的分组 | **只上传每个 batch 里面的内容，不上传 batch 这一层** |
| ZIP 文件本身 | 方便你考前下载和解压 | 不作为网页查阅的唯一文件 |

**不要只把一个 ZIP 上传到 GitHub。** 用户点开 ZIP 无法像 Markdown/Java 一样直接按索引逐页阅读。也不要在根目录外面多套一层 `EE5415_BMI_WEB_REFERENCE`，否则本教程的仓库首页和查找方式会不同。

## A2. 为什么本包要分批上传

GitHub 官方浏览器上传限制：**一次最多 100 个文件，每个文件最多 25 MiB**。本包文件较多，`UPLOAD_BATCHES` 将文件按不超过 90 个一组拆分，同时保留各文件相对仓库根目录的路径。

举例：

- 第1批里有 `guides/01-new-project.md`。
- 第2批里也可能有 `guides/06-troubleshooting.md`。
- 两批上传完成后，GitHub 上它们属于同一个 `guides` 文件夹。

重复出现的文件夹名称不代表要删除前一批。上传的是分批文件内容；GitHub 将同一路径下的新文件加入已有目录。

**准备哪一种方案：**能拖文件夹就用 A3–A6 的浏览器方案。浏览器持续无法保留子目录时，考前改用 A8 的 GitHub Desktop 方案，不要把源码全部摊平到根目录。

## A3. 注册/登录并新建仓库

1. 在你自己的电脑浏览器打开 [GitHub](https://github.com/)。
2. 已有账户点击 **Sign in**；没有则按 **Sign up** 创建。登录资料自己保管。
3. 登录后打开 [新建仓库页面](https://github.com/new)。也可点右上角 `+` → **New repository**。
4. **Owner** 选择你自己的账号。
5. **Repository name** 填 `ee5415-bmi-reference`。
6. **Description** 可以填 `Android Java/XML study notes and BMI examples`。
7. 选择可见性：

| 选择 | 谁能看 | 考前要验证的事 |
|---|---|---|
| Public | 任何人可阅读，不必登录 | 确认你愿意公开这些笔记/代码，文件没有真实Key或个人敏感内容 |
| Private | 只有获授权账号可阅读 | 确认实验室能正常登录自己的GitHub，且登录验证不依赖考试中禁止使用的设备 |

通知没有要求资料必须公开，也没有单独禁止私有仓库。你按访问需要选择，不能因为“私人”就上传真实密钥。

8. 为了马上出现普通文件列表，可开启 **Add a README file**。后面第1批的 README 会更新它。
9. `.gitignore` 与 License 先保持默认未选；正式资料中已有忽略规则时按包内版本使用。不确定代码授权来源时不要随便给整包加开放许可。
10. 不使用 Copilot 生成仓库内容的选项。
11. 点击 **Create repository**。
12. 检查网页地址类似 `https://github.com/你的用户名/ee5415-bmi-reference`。

**到这里完成的是空仓库，不代表资料已经上传。**

## A4. 上传第1批：只拖 batch-01 里面的内容

1. 在 Windows 找到下载的资料压缩包。
2. 右键 → **全部解压缩**，选择你容易找到的文件夹，例如桌面 `BMI_Reference_Upload`。
3. 进入解压目录，找到 `UPLOAD_BATCHES`。
4. 双击 `batch-01`。
5. 在这个窗口按 `Ctrl+A`，选中 **batch-01 里面的文件和文件夹**。
6. 浏览器返回刚创建的仓库首页，确保路径位于仓库根，不在 `guides` 等子目录。
7. 点击文件列表上方 **Add file → Upload files**。
8. 将资源管理器中已选内容拖到网页上传区域。
9. 等待所有文件上传完成，不要中途关闭页面。
10. 看网页待提交文件清单，确认示例路径是 `README.md` 或 `guides/01-new-project.md`，不是 `batch-01/README.md`、`UPLOAD_BATCHES/batch-01/...`。
11. 在 **Commit changes** 区域填写说明，例如 `Add reference batch 01`。
12. 若可以选择，个人练习仓库选直接提交到 `main`。
13. 点击 **Commit changes**。某些界面文案为 **Propose changes**；若是新分支流程，按 A7 合并。
14. 返回根目录，点击 `README.md`，检查是否已经显示这套资料首页。

如果新建仓库时没有初始化 README，空仓库页面通常有 **uploading an existing file** 链接，点击它进入上传页，再执行上面的拖入和提交。

### 拖错了怎样处理

- **还没 Commit：**移除上传列表中的错误文件或离开上传页，重新在根目录上传。
- **已 Commit，而且多了一层 batch-01：**网页导航不会按预期工作。可以删除错误层后重新上传，或使用 A8 的 Desktop 方案调整文件结构并提交。
- **全部文件扁平到根目录：**停止下一批。Java、XML同名文件很多，扁平化会覆盖或重名；应使用能保留文件夹路径的拖放方式。

## A5. 上传第2批及后面的所有批次

每一批重复下面同一套动作：

1. 点 GitHub 顶部仓库名称，回到根目录。
2. 点 **Add file → Upload files**。
3. Windows 打开下一批，例如 `UPLOAD_BATCHES/batch-02`。
4. 进入 batch 文件夹里面，`Ctrl+A` 选择它的全部内容。
5. 拖入网页。
6. 查看待上传路径是否仍从 `guides/`、`examples/`、`ULTIMATE/` 等正确目录开始。
7. Commit message 填 `Add reference batch 02`。
8. 点击提交，等完成。
9. 按批次编号继续，直到最后一批。

**不需要在 GitHub 手工先创建空目录。** Git 通过文件记录目录结构；上传带路径的文件后目录会出现。

批次中只含代码/资料文件，不需要将 `UPLOAD_BATCHES` 目录本身上传。正式内容以仓库根目录中的 README 和包内清单为准。

## A6. 上传完，用这份清单检查

请实际逐项点击，不要只看“上传成功”提示。

- [ ] 仓库根目录直接显示 `README.md`。
- [ ] 首页链接能打开 `guides/01-new-project.md`。
- [ ] 基础示例链接能打开 `examples/01-basic` 的文件树。
- [ ] 能打开基础版的 `MainActivity.java`，网页中看见 `package com.example.myapplication;`。
- [ ] 增强示例目录可以打开。
- [ ] `ULTIMATE` 里面的旧 Markdown 与模板目录都在。
- [ ] 在旧模板中能找到 SharedPreferences、SQLite、三种架构等文件。
- [ ] 页面没有真实 API Key；示例使用空值/占位符或运行时配置。
- [ ] 仓库根目录没有意外多出的 `batch-01` 等上传包装层。
- [ ] 换一个浏览器窗口检查访问方式：Public 未登录能看；Private 用自己的授权账号能看。
- [ ] 保存仓库 URL，并练习在没有聊天助手帮助时自己找到三个指定文件。

文件存在但某个链接404时先看大小写、目录层级、分支是否 `main`，再看该批是否漏传。

## A7. 页面显示新分支 / Pull request，为什么主页面还没变

GitHub 有时会将上传内容提交到新的分支。你看到文件上传完成，但 `main` 还没有它们。

1. 看网页是否提示 **Compare & pull request**，或点击 **Pull requests** 找刚创建的请求。
2. 打开请求，核对 base 是 `main`，compare 是你的上传分支。
3. 浏览 **Files changed**，确认本次只有预期资料。
4. 点击 **Merge pull request** → **Confirm merge**。
5. 回仓库 **Code** 页面，分支下拉选 `main`。
6. 再点 README 链接。

个人资料库若可直接提交 `main`，可以简化掉这段；被仓库规则要求走分支时按界面完成。不要为上传绕过别人设置的保护规则。

## A8. 备用：GitHub Desktop 一次上传整个资料树（仅考前）

浏览器上传不方便时，可以在自己的电脑现在完成。**不要把这一段当成考试时克隆项目的步骤。**

### 方案选择

- 若浏览器方案已成功，不用再做 Desktop。
- 若尚未建远程仓库，可用下面的新建本地仓库→Publish路线。
- 若已经建了同名远程仓库，不能再发布一个同名仓库；可在考前用 Desktop 打开/克隆自己已有仓库后复制资料进去，或为新的资料库选不同名字。考试不使用这个克隆流程。

### 新建并发布

1. 从 [GitHub Desktop 官方网站](https://desktop.github.com/) 下载并安装。
2. 打开 Desktop，按引导登录自己的 GitHub。
3. 点击 **File → New repository**。
4. Name 填 `ee5415-bmi-reference`。
5. Local path 选择你存练习资料的目录；注意 Desktop 会在它下面创建仓库文件夹。
6. 点击 **Create repository**。
7. 点击 **Repository → Show in Explorer** 打开这个本地仓库。
8. 另开窗口进入本包正式目录 `EE5415_BMI_WEB_REFERENCE`，选择里面的内容。
9. 复制到刚才的本地仓库根目录。不要复制压缩包、UPLOAD_BATCHES 或多余外层目录。
10. 回 Desktop，左侧 **Changes** 应显示本次新增文件。
11. 在 Summary 填 `Add Android study reference`，点击 **Commit to main**。
12. 点击上方 **Publish repository**。
13. 检查名称，选择是否 **Keep this code private**，再点击发布。
14. 发布完成点 **Repository → View on GitHub**。
15. 按 A6 逐项验证网页链接。

后续改文件时：保存 → Desktop 查看 Changes → 写 Summary → Commit → **Push origin**。本地 Commit 不是已上传；Push 后网页才更新。

## B1. 考试/练习时，从首页找资料

浏览器输入仓库 URL 后：

1. 留在 **Code** 页面。
2. 向下看 README 首页导航。
3. 按需求点链接，例如“从零新建”“SharedPreferences”“SQLite”“排错”。
4. 文档会在 GitHub 网页渲染，不需要另装 Markdown 查看器。
5. 根据文档的源文件链接打开 Java/XML。
6. 根据文档的目标路径定位自己工程中对应文件。

网页阅读与把整个仓库下载到本地是不同操作。考试时不要点 **Code → Download ZIP**，不要执行 `git clone`，不要使用 Studio 的 **Get from VCS / Clone Repository** 下载此仓库。

## B2. 知道文件名时，最快怎么找

### 方法1：文件查找器

1. 先点击网页空白位置，确保没有在搜索框输入。
2. 在仓库页面按 `t`；也可以找 **Go to file**。
3. 输入文件名的一部分，例如 `BmiHistoryDbHelper`。
4. 点击结果，核对上方路径是你要的那一套版本。

### 方法2：按目录点开

例如找基础版 Main：点 `examples` → `01-basic` → `app` → `src` → `main` → `java` → `com` → `example` → `myapplication` → `MainActivity.java`。

有些界面会把只有一个子目录的路径折叠为 `app/src/main`，这只是显示方式，点击即可。

### 方法3：浏览器 Ctrl+F

打开当前 Markdown 文档后按 `Ctrl+F` 搜索“JDK”“SQLite”“横屏”等。

**Ctrl+F 只搜索当前网页，不会搜索整个仓库。** 找不到时先换到对应文档或使用文件查找器。

## B3. Preview、Code、Raw 分别是什么

| 按钮 | 用途 |
|---|---|
| Preview / 渲染视图 | 以排版后的方式读 Markdown 指南 |
| Code / 源码视图 | 查看 Markdown 原始文本或Java/XML源码 |
| Raw | 在浏览器查看文件原始内容；无需整项目下载 |
| Copy raw file 等复制按钮 | 考前练习时用来取纯文本，避免复制行号/格式符号 |
| Download raw file | 下载单个文件的操作，与查看不同；考试按规则执行，不将它当作规避限制的方法 |

如果 Raw 页面没有排版，这是纯文本的正常表现。考前复制整文件时，复制文件正文，切到 Android Studio 正确目标文件，`Ctrl+A` → `Ctrl+V` → 保存。再次强调：这段描述的是练习工作流，考试操作遵守现场要求。

## B4. 找到很多同名 MainActivity，选哪一个

先判断自己正在走哪条路线：

| 目的 | 选哪个 |
|---|---|
| 第一次从零学输入→计算→Report | `examples/01-basic` 的配套整组文件 |
| 已完成基础，升级语言、菜单、MVVM、存储、AI | `examples/02-enhanced` 的配套整组文件 |
| 比较MVP/MVVM/MVI差异 | `ULTIMATE/templates/02_architecture` 中选定的一种 |
| 对照你原来的A5 | 根首页列出的原A5源码目录 |
| 单独查一个小知识点 | 旧ULTIMATE专题文档与新guides的功能映射 |

**不要因为名字一样就混用。** ID、extras 类型、package、资源、依赖是一起配套的。

## B5. GitHub 常见问题

| 问题 | 处理 |
|---|---|
| 仓库404 | 检查用户名/仓库名、Private是否登录正确账号 |
| 只有ZIP可下载 | 现在考前解压后上传文件树，不能指望考试时整包下载 |
| 新文档没出现 | 确认Commit后已Push/合并到当前分支 |
| 上传超过100文件 | 换用UPLOAD_BATCHES，或考前Desktop上传 |
| 路径多了batch-XX | 上传包装层拖错，需调整目录 |
| README链接404 | 查目标文件是否漏批、大小写、目录层级 |
| 登录要求手机验证 | 考前解决账号访问方式；考试不能自行拿手机完成验证，按监考安排 |
| 上传被提示含秘密 | 查Key/Token并移除，不能点击绕过来公开真实凭据 |
| 文档搜索出现Copilot入口 | 使用普通文件导航/文本搜索；考试不调用AI答案 |

## 官方参考（已核对浏览器上传限制）

- [GitHub：创建仓库](https://docs.github.com/en/repositories/creating-and-managing-repositories/creating-a-new-repository)
- [GitHub：通过网页上传文件，100文件/25 MiB限制](https://docs.github.com/en/repositories/working-with-files/managing-files/adding-a-file-to-a-repository)
- [GitHub：查找文件](https://docs.github.com/en/search-github/searching-on-github/finding-files-on-github)
- [GitHub：浏览代码与符号](https://docs.github.com/en/repositories/working-with-files/using-files/navigating-code-on-github)
- [GitHub：Desktop添加本地仓库](https://docs.github.com/en/desktop/adding-and-cloning-repositories/adding-a-repository-from-your-local-computer-to-github-desktop)
- [GitHub：Desktop新建、发布和推送仓库](https://docs.github.com/en/desktop/overview/creating-your-first-repository-using-github-desktop)
- [GitHub Desktop 官方下载](https://desktop.github.com/)

考试限制依据：老师 2026-11-27 的 Week 13 Programming Examination Rules 及新增说明。通知没有要求必须使用公开仓库，也没有明确写所有题必须从空项目开始；当次题目若有更具体要求，以题目为准。
