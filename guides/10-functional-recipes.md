# 10｜功能配方：看到一个要求，知道从哪层下手

本篇帮助你从“照着文件复制”进到“知道题目改变后该改哪里”。完整文件见每节链接；短代码只用于解释局部连接，不要把它当整份 MainActivity。

## 1. 五种文件先认清

| 文件 | 负责什么 | 出问题的典型现象 |
|---|---|---|
| res/layout/*.xml | 输入框、按钮、文字、排列和ID | 布局报错、找不到ID、横屏挤压 |
| MainActivity / ReportActivity | 绑定控件、接收点击、打开页面、渲染状态 | 按钮无反应、跳页崩溃、显示不更新 |
| model/BmiCalculator | 数据校验、公式、分类 | 计算不对、临界值错误 |
| ViewModel | 保存页面状态、调用业务层、更新LiveData | 旋转后重做任务、状态错乱 |
| Repository / SQLiteOpenHelper | 偏好、数据库、网络 | 关掉软件后数据没了、重复行、网络卡UI |

判断要改哪一层：文字显示变了，先看资源；公式变了，先看模型；记录规则变了，先看数据库；操作发生时机变了，先看 Activity/状态层。

## 2. 一个输入框从 XML 到计算要走几步

假设新题让你加“目标体重 targetWeight”。

1. 布局加 EditText，ID为targetWeightET；横屏同名布局也加同一个ID。
2. strings.xml加标签，中文资源也补同名key。
3. MainActivity声明EditText targetWeightET。
4. setContentView之后findViewById(R.id.targetWeightET)。
5. 点击时getText().toString().trim()。
6. 检查空串，再parseDouble，捕获NumberFormatException。
7. 检查有限、>0及题目规定范围。
8. 要跨页就putExtra("target_weight", value)，报告用getDoubleExtra读取。
9. 要持久化就增加profile字段或数据库列；数据库已有安装时还要迁移。
10. 报告、历史列表、图表若用到该字段，也更新相应模型和显示。

只完成第1步，程序还不会使用这个值。只改Java而不改横屏XML，竖屏可能能跑，横屏却会空指针。

完整输入链路：[基础 Main](../examples/01-basic/app/src/main/java/com/example/myapplication/MainActivity.java)、[基础 Report](../examples/01-basic/app/src/main/java/com/example/myapplication/ReportActivity.java)。

## 3. 常见控件与最小读值动作

| 控件 | XML类型 | Java读值/事件 | 典型用途 |
|---|---|---|---|
| 单行文字 | EditText | getText().toString() | 用户名、备注 |
| 数字 | EditText + number/numberDecimal | parseInt/parseDouble + 校验 | 年龄、体重 |
| 下拉选择 | Spinner | getSelectedItemPosition() | 性别、类别 |
| 多选 | CheckBox | isChecked() | 勾选项目 |
| 单选组 | RadioGroup | getCheckedRadioButtonId() | 一组互斥选项 |
| 开关 | Switch/兼容控件 | isChecked() | 提醒启用 |
| 滑条 | SeekBar | getProgress() | 难度、强度 |
| 日期 | DatePickerDialog | year, month从0开始, day | 测量日期 |
| 时间 | TimePickerDialog | hourOfDay, minute | 提醒时间 |
| 列表 | ListView/RecyclerView | 点击项的对象或稳定ID | 历史记录 |
| 状态 | ProgressBar/TextView | visibility / setText | 加载、无数据、失败 |

inputType只是帮助选择键盘，不替代校验。程序、粘贴或不同输入法仍可能产生你没预期的内容。

金额完整例子：[Money.java](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/Money.java)。它按整数分存储，最多两位小数，拒绝科学计数和溢出。不要把它直接用于需要任意小数的温度或BMI。

## 4. 公式改变：只改计算模型还不够吗

BMI公式是weightKg / (heightCm / 100)^2；先统一单位再计算。成绩平均、利息或温度转换也遵循同一顺序：读值→校验→单位转换→计算→格式化。

模型返回的是数值与类别，界面决定怎么显示文字。这样换语言不用改公式，改公式不用重写按钮。

例如题目给三科成绩和三个权重：

    weighted = (s1*w1 + s2*w2 + s3*w3) / (w1+w2+w3)

你要检查分母>0、各分数和权重范围、题目是否要求权重总和100，以及舍入发生在计算最后。不要无依据固定为BMI的年龄范围或分类阈值。

本包BmiCalculator中的儿童表和成人分类沿用旧作业代码；其他题必须使用题干的数据，不能把它当通用健康标准。

## 5. 两个页面传数据：键名和类型同时一致

本次新BMI示例约定：

| key | Main写入 | Report读取 |
|---|---|---|
| age | int | getIntExtra |
| gender | String Male/Female | getStringExtra |
| height | double，厘米 | getDoubleExtra |
| weight | double，千克 | getDoubleExtra |

如果你从旧聊天拿的是全String版，必须两个页面一起使用旧协议，或两端同时改成新协议。Bundle里叫height，接收端写heightCm，读不到的不是公式错误。

新增页面最低需要：一个Activity类、一个对应布局、Manifest中一项activity、从现有按钮打开它的Intent。Activity类的setContentView必须指向自己那张布局。

## 6. 中英文的三个独立部分

1. 默认values/strings.xml提供完整资源。
2. values-zh-rCN/strings.xml提供同名中文资源。
3. 想在App里切换语言，需要LocaleHelper/配置更新并重建页面，光建中文文件只保证资源存在。

本增强例子的[LocaleHelper](../examples/02-enhanced/app/src/main/java/com/example/myapplication/LocaleHelper.java)和[MainActivity](../examples/02-enhanced/app/src/main/java/com/example/myapplication/MainActivity.java)配套使用。不要只复制菜单中文项，漏掉点击处理。

界面显示“男/女”，内部仍存Male/Female。数据库和判断逻辑使用稳定值，避免语言变化后把“男”当成未知性别。

金额、日期等机器存储值使用固定格式。显示格式可以本地化；不要把本地化后的“1,75”直接送给仅接受小数点的Double.parseDouble。

官方参考：[资源本地化](https://developer.android.com/guide/topics/resources/localization)。

## 7. 菜单为何不显示

Options Menu需要三件事一起到位：

- res/menu/options_menu.xml定义项目。
- onCreateOptionsMenu中inflate。
- 页面有ActionBar或你自己配置的Toolbar。

Context Menu还需要registerForContextMenu(具体View)，并在onCreateContextMenu、onContextItemSelected中处理。长按Report的BMI文字，与长按输入框的系统选中文本菜单不是同一个功能。

完整菜单参考：[增强Main](../examples/02-enhanced/app/src/main/java/com/example/myapplication/MainActivity.java)、[增强Report](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ReportActivity.java)、[menu目录](../examples/02-enhanced/app/src/main/res/menu/)。

官方参考：[菜单](https://developer.android.com/develop/ui/views/components/menus)。

## 8. 横屏与保存状态是两件事

layout-land/activity_main.xml解决的是横屏排列。输入不丢失需要状态恢复。

所有供同一Activity使用的布局，至少包含Java会findViewById的全部ID。横屏可以换位置、宽度和嵌套，但不能随意把reportBtn改成submitBtn。

恢复方式选择：

| 情况 | 用什么 |
|---|---|
| 输入框短文本、选中项、当前日期 | View自动保存或onSaveInstanceState |
| 旋转期间保留计算/网络状态 | ViewModel |
| 退出应用，下次还要读到设置 | SharedPreferences |
| 多条记录、长期历史 | SQLite |

ViewModel不能保证系统杀死进程后仍存在；数据库写入成功才是持久化。状态观察者只负责显示，不应顺便反复执行“保存当天测量”。

官方参考：[Activity生命周期](https://developer.android.com/guide/components/activities/activity-lifecycle)。

## 9. SharedPreferences：存在哪里、何时存

本例路径：[UserPreferencesRepository](../examples/02-enhanced/app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java)。

它保存年龄、性别、身高。有效测量保存时写入；启动Main时读取并填回输入框；体重每天可能变化，因此本作业不要求自动保留。

如果要加“目标体重”，同步改UserProfile字段、构造器、saveProfile、loadProfile以及Main恢复位置。putString存的key，用getInt读取会类型冲突；改变已有key类型时，要迁移或使用新key，不要让旧安装直接崩溃。

apply更新内存后异步落盘；commit同步写入并返回成功标志。一般设置用apply；如果后台流程需要确认成功再继续，才考虑后台commit并检查返回值。不要在主线程做大量同步写入。

官方参考：[SharedPreferences](https://developer.android.com/training/data-storage/shared-preferences)。

## 10. SQLite：先问清“哪些记录算同一条”

| 题目 | 唯一规则 | 应用例子 |
|---|---|---|
| 每天只保留最后BMI | 日期唯一 | [增强BMI](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java) |
| 每个用户每天最后BMI | 用户+日期唯一 | [SQL配方](13-sql-and-state-recipes.md) |
| 一天多笔支出 | 每笔独立ID | [RecordsDb](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/RecordsDb.java) |
| 一名学生每科一条成绩 | 学生+科目唯一 | 按同样联合唯一规则设计 |

把所有题都用date PRIMARY KEY，会把同一天第二笔支出覆盖掉。反过来，BMI若只用自增ID而不限制日期，就不能保证每日最新一条。

完整SQL变更步骤见[13](13-sql-and-state-recipes.md)。

## 11. 图表：数据对了，坐标也要对

折线图至少要处理：空数据、一个点、所有值相同、负数、不同日期间隔、月份边界、图例与单位。

本BMI增强图按日历差距定位横轴；记录工具按当月实际日期1–月末定位。不要把1日、2日和30日放成等距三个点后，声称横轴是按日期比例。

改成温度图时，要扩展Y轴到负数；记录工具目前金额>0、Y轴从0开始，所以不能只把金额标签改成温度就完成迁移。

完整文件：[BMI趋势图](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java)、[每日合计图](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/DailyChartView.java)。

官方参考：[Canvas与自定义View](https://developer.android.com/develop/ui/views/layout/custom-views/custom-drawing)。

## 12. HTTP与JSON：看懂A4，才能改普通接口题

新增强版的[AiRepository](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ai/AiRepository.java)完整展示：

1. 后台线程创建HttpURLConnection。
2. 设置URL、POST、超时、Content-Type、Authorization。
3. 用JSONObject/JSONArray构造请求体，而不是手工拼接有引号的JSON。
4. 写UTF-8字节。
5. 检查HTTP状态码；非2xx读错误流并报告失败。
6. 解析响应并提取需要的字段。
7. 回主线程更新界面。
8. 释放流和连接，页面状态层结束后取消不再需要的回调。

改普通GET接口通常是去掉请求体和不需要的鉴权头、改方法、按实际JSON字段读取。不要把choices[0].message.content搬到返回items数组的天气/课程接口上。

完整模拟接口例：[旧MockAdviceRepository](../ULTIMATE/EXAM_REFERENCE/templates/05_ai/MockAdviceRepository.java)。模拟数据必须标注为模拟，不能当实际网络成功。A4调用LLM的练习在考前进行；考试不使用AI辅助作答。

## 13. 列表、Fragment、Service和Receiver

完整接线见[14 架构与组件](14-architecture-and-components.md)。在复制前确认：

- ListView：数据列表改变后同步Adapter，不能只改数据库不刷新界面。
- RecyclerView：还需LayoutManager与Adapter，依赖要Sync。
- Fragment：通过宿主Activity容器添加，不在Manifest注册Fragment。
- Service：不是自动获得后台线程，仍要自己把耗时工作放后台；也不是无限制后台运行。
- Receiver：onReceive只做短任务；显式广播要指向正确类。
- INTERNET是普通权限；CAMERA等危险权限要结合平台版本和实际API请求运行时授权。

## 14. 开始改题前，写一张字段表

在草稿上写四列：字段名 / 类型 / 来自哪个控件 / 保存和展示在哪里。写完再打开代码。

例如支出：owner String，day yyyy-MM-dd String，title String，amountCents long。你能从XML一路追踪到Record、RecordsDb、ViewModel、列表和图，就能有条理地加类别或改成别的题。
