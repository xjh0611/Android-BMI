# 开始使用：先判断你现在在哪一步

## A. 我只想先把材料放到 GitHub

1. 在自己的电脑下载并解压这次提供的 ZIP。这是考前准备。
2. 解压后会看到真正的仓库目录 EE5415_BMI_WEB_REFERENCE，以及另一个 UPLOAD_BATCHES 文件夹。
3. 打开 [GitHub 上传教程](guides/07-github-upload-and-reading.md)。
4. 新建仓库 ee5415-bmi-reference。
5. 从 UPLOAD_BATCHES/batch-01 开始，一批一批上传里面的内容。
6. 不要把 ZIP 本身当作网页资料上传；也不要把 batch-01 这一层当成仓库目录。
7. 上传完打开仓库首页的 README，看能否点击到这篇 START_HERE。

## B. Android Studio 还没打开

打开 [01 新建项目](guides/01-new-project.md)，从第一个鼠标操作开始做。若你已经有能运行的 MyApplication，不必再删掉它；先做备份或新建独立练习项目。

## C. 已经有 Hello World，可以点绿色运行按钮

打开 [02 基础 BMI](guides/02-basic-bmi-step-by-step.md)。本次只使用 examples/01-basic 这套代码。

你会按顺序完成：

1. 确认包名为 com.example.myapplication。
2. 打开 app/src/main/res/values/strings.xml，放入配套字符串。
3. 修改 activity_main.xml，看到年龄、性别、身高、体重和按钮。
4. 创建 activity_report.xml，准备显示结果。
5. 创建 model 包与 BmiCalculator 类。
6. 创建 ReportActivity 类。
7. 在 AndroidManifest.xml 注册 ReportActivity。
8. 修改 MainActivity，读取输入并传到报告页。
9. Build 后运行：年龄 21，Male，身高 175，体重 68，BMI 应显示约 22.20。
10. 验证空输入、0 身高、小数体重、返回修改后重新计算。

详细步骤中每一项都有源码链接、目标路径和成功现象。不要跳到原 ULTIMATE 随意取同名文件来替换。

## D. 基础 BMI 已跑通，准备学 A3–A5

打开 [03 增强 BMI](guides/03-enhanced-bmi-step-by-step.md)，切换到 examples/02-enhanced 这套配套文件。先了解完整文件清单，再按文档顺序接入。

重点观察这条数据流：

输入 → 校验 → 计算模型 → 后台保存资料和当天结果 → 打开报告 → 显示结果 → 可选请求 AI → 历史页面查询数据库 → 折线图。

报告页面重画不等于“提交一条新测量”。语言切换和横竖屏也不应反复保存结果。

## E. 我担心题目比 BMI 难

先看 [04 题目变了怎么改](guides/04-modify-for-new-questions.md)，再做 [12 记录工具实战](guides/12-records-lab-step-by-step.md)。

这个练习要求你真正完成多条记录、不同用户、日期选择、修改、删除、筛选、排序、合计与图表；它使用与 BMI 相同的 Android 基础技术，却能练到 BMI 以外的组合。

## F. 我只会复制，不明白为什么

每复制一份 Java 文件，先回答四个问题：

1. 这个类是页面、模型、存储层，还是状态层？
2. 它从哪里收到数据？字段叫什么、类型是什么？
3. 它依赖哪个布局和哪些 R.id？
4. 它把结果交给谁？改变题目时该改哪一段？

然后在 [功能配方](guides/10-functional-recipes.md) 找同一个功能的最小解释。

## G. 哪里能看到所有完整代码

直接打开 [FILE_CATALOG.md](FILE_CATALOG.md)。它列出本包内的实际文件链接。原 ULTIMATE 的 44 份文档、118 个模板均保留在 [ULTIMATE/EXAM_REFERENCE](ULTIMATE/EXAM_REFERENCE/)。

源码文件中的三点省略号、TODO 若是归档里的局部示例，要结合该文说明使用。新 examples/01-basic、02-enhanced、03-records-lab 均提供完整文件，不需要自行猜补关键代码。

## 练习时最重要的节奏

完成一个小功能 → Build → Run → 输入一组数据 → 记录结果 → 再继续。

不要连续替换几十个文件后，才第一次运行。遇到错误，先看第一条具体错误，再打开 [排错手册](guides/06-troubleshooting.md)。
