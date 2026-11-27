# 04｜把 BMI 改成新题目：字段、公式、页面、数据库和图表逐项迁移

> **用途：考前理解与变式练习。** 本篇所有新增代码与操作用于学习。考试中按老师允许的方式查阅网页与代码参考，不下载或克隆项目，不使用 AI。

[首页](../README.md) · [基础 BMI](02-basic-bmi-step-by-step.md) · [增强 BMI](03-enhanced-bmi-step-by-step.md) · [操作与排错](05-android-studio-buttons.md)

## 0. 新题目先写六行，写完才开始改

拿到成绩、购物、记账、温度或多用户题，先在草稿中填：

~~~text
输入：字段 / 类型 / 单位 / 控件
规则：合法范围 / 公式 / 分类边界 / 舍入顺序
输出：显示哪些值 / 一个还是多个页面
保存：保存什么 / 一天几条 / 多个用户是否隔离
查询：日期范围 / 筛选 / 排序 / 统计 / 图表
交付：要求的页面、截图、源码、APK及命名
~~~

例：**“记录每笔支出，允许同一天多笔，按月显示总额和折线图”**：

| 项目 | 本题应该写什么 |
|---|---|
| 输入 | 日期、金额、类别、备注 |
| 校验 | 日期合法；金额格式与正负含义按题目 |
| 保存 | 每笔有独立 ID；日期可以重复 |
| 查询 | 指定月份，按天汇总 |
| 统计 | 每日合计、全月合计 |
| 图表 | X 为日期，Y 为每日合计 |
| 与 BMI 的关键不同 | 不能继续用“日期主键＋同日替换” |

不要先把应用标题改成“记账”，然后沿用全部 BMI 数据结构。题目变化最容易出错的地方，往往在主键、字段类型和保存规则。

## 1. 改哪里：总定位表

| 题目变化 | 首先打开哪里 | 必须一起检查什么 |
|---|---|---|
| 改标签、按钮、提示 | `res/values/strings.xml` | 中文同名资源 |
| 增加输入框/按钮 | `res/layout/activity_main.xml` | Main 绑定、读取；增强版还检查 layout-land |
| 改输入为小数或负数 | EditText 的 inputType；Java 解析 | int/double、合法范围、错误提示 |
| 改公式/分类 | `model/BmiCalculator.java`，或新建业务计算类 | 原 BMI 校验是否已不适用 |
| 改报告内容 | `ReportActivity.java` 和 `activity_report.xml` | Intent key、类型、格式 |
| 新增页面 | 新 Java Activity、对应布局、Manifest | 导航入口、传入参数 |
| 改菜单行为 | `res/menu/*.xml` 和菜单事件方法 | 主题是否有 ActionBar/Toolbar |
| 记住一项设置 | `storage/UserPreferencesRepository.java` | 保存、读取、默认值、类型 |
| 增加数据库字段 | `history/BmiRecord.java`、DbHelper、Repository | 建表、迁移、写入、读取、UI |
| 多用户 | 模型、表约束、所有 CRUD/查询条件 | 当前用户 ID 的传递 |
| 支持选择日期 | 日期控件、事件、保存方法参数 | 不能在 DbHelper 中仍写死 today |
| 列表增删改 | Activity、Adapter、Repository、DbHelper | 稳定记录 ID、刷新 |
| 改图表指标 | 查询/聚合、记录模型、ChartView | 标题、单位、坐标、空值 |
| 改排序/筛选 | Repository/SQL、过滤控件 | 列表和统计是否使用同一条件 |
| 网络接口变化 | Repository 请求/解析和 ViewModel 状态 | 权限、后台执行、错误分支 |

新代码入口：

- [基础输入页](../examples/01-basic/app/src/main/res/layout/activity_main.xml)
- [基础 Main](../examples/01-basic/app/src/main/java/com/example/myapplication/MainActivity.java)
- [基础 Report](../examples/01-basic/app/src/main/java/com/example/myapplication/ReportActivity.java)
- [基础计算器](../examples/01-basic/app/src/main/java/com/example/myapplication/model/BmiCalculator.java)
- [增强记录模型](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiRecord.java)
- [增强数据库](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java)
- [增强提交 ViewModel](../examples/02-enhanced/app/src/main/java/com/example/myapplication/viewmodel/MeasurementViewModel.java)
- [增强图表](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java)

你当前工程的目标基准仍为：

`D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication`

例如修改默认输入布局，准确路径就是：

`D:\HuaweiMoveData\Users\wwwyy\Desktop\code\MyApplication\app\src\main\res\layout\activity_main.xml`

## 2. 每一个新字段都沿这条链检查

| 环节 | 问题 | “姓名”示例 |
|---|---|---|
| 布局 | 有没有控件？ID 是什么？ | nameET |
| 绑定 | Java 找的是当前布局里的控件吗？ | findViewById |
| 读取 | 获取到文本还是数值？ | String |
| 校验 | 空值是否允许？ | 必填时不能为空 |
| 业务 | 参与公式还是仅作为说明？ | 仅说明 |
| 传值 | 用什么 key、类型？ | "name"、String |
| 接收 | 另一页按相同合同读取了吗？ | getStringExtra |
| 显示 | 放在哪个控件/格式串？ | report_name |
| 暂时恢复 | 旋转后需要保留吗？ | 有稳定 ID，必要时保存状态 |
| 长期保存 | 要记住还是只本次使用？ | 按题意 |
| 数据库 | 每条记录需要保留这个值吗？ | 按题意 |
| 查询图表 | 是否参与筛选、分组？ | 可能用 userId，不宜只用姓名 |

“没有报红”不代表这条链已经接通。最常见的漏项是新增输入后没有 putExtra，或增加数据库列后没有在 Cursor 读取。

## 3. 最小迁移练习：给基础 BMI 加姓名

这一节严格以 **examples/01-basic** 为起点，演示完整字段流向。先不做数据库，避免一次混入过多改动。

### 3.1 给两种语言加资源

目标：`app/src/main/res/values/strings.xml`。

1. 打开默认 strings.xml。检查点：位于 values。
2. 在 `</resources>` 之前新增下面三项。检查点：没有再加第二个 resources 根标签。
3. 保存。检查点：三个名称没有重复。

~~~xml
<string name="person_name">Name</string>
<string name="name_required">Please enter your name.</string>
<string name="report_name_format">Name: %1$s</string>
~~~

目标：`app/src/main/res/values-zh-rCN/strings.xml`。

1. 打开中文 strings.xml。检查点：位于 values-zh-rCN。
2. 在根标签内新增同名资源。检查点：name 与英文一致。
3. 保存。检查点：只翻译值。

~~~xml
<string name="person_name">姓名</string>
<string name="name_required">请输入姓名。</string>
<string name="report_name_format">姓名：%1$s</string>
~~~

### 3.2 输入页新增姓名框

1. 打开 `res/layout/activity_main.xml`。检查点：是基础版输入页。
2. 切换到 **Code**。检查点：能看到 ScrollView 和里面的 LinearLayout。
3. 在里面的 LinearLayout 中、年龄标签之前插入下列控件。检查点：没有让 ScrollView 直接多出第二个子布局。
4. 保存。检查点：nameET 与现有 ID 不重复。

~~~xml
<TextView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="@string/person_name"
    android:labelFor="@id/nameET" />

<EditText
    android:id="@+id/nameET"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:minHeight="48dp"
    android:inputType="textPersonName" />
~~~

如果你在增强版做同一练习，还需要给 layout-land/activity_main.xml 增加同一个 ID，并按横屏布局的容器规则排列。不要把 LinearLayout 的位置习惯直接套进没有约束的 ConstraintLayout。

### 3.3 Main 读取姓名

1. 打开 `MainActivity.java`。检查点：属于主包。
2. 找到 `private void openReport()`。检查点：这是点击后的方法。
3. 在方法开头加入下面代码。检查点：放在方法内部，而不是 onCreate 内部再嵌套一个方法。
4. 保存。检查点：EditText 已有 import。

~~~java
EditText nameET = findViewById(R.id.nameET);
String name = nameET.getText().toString().trim();
if (name.isEmpty()) {
    nameET.setError(getString(R.string.name_required));
    return;
}
~~~

### 3.4 Main 把姓名传出去

1. 在同一个 openReport 方法中找到 `Intent intent = ...`。检查点：找到发送给 ReportActivity 的 Intent。
2. 在 Intent 创建之后、`startActivity(intent)` 之前加入这一行。检查点：使用 String 类型。
3. 保存。检查点：变量 name 在当前方法作用域内。

~~~java
intent.putExtra("name", name);
~~~

### 3.5 报告页新增姓名位置

1. 打开 `res/layout/activity_report.xml`。检查点：是基础版报告布局。
2. 在里面的 LinearLayout 中、report_information 前加入下面控件。检查点：不放到 resources 文件里。
3. 保存。检查点：report_name ID 存在。

~~~xml
<TextView
    android:id="@+id/report_name"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:textSize="20sp" />
~~~

### 3.6 Report 接收并显示

1. 打开 `ReportActivity.java`。检查点：找到 onCreate。
2. 在 setContentView 之后加入下面代码。检查点：布局已先加载。
3. 保存。检查点：TextView 已有 import。

~~~java
String name = getIntent().getStringExtra("name");
TextView nameView = findViewById(R.id.report_name);
nameView.setText(getString(
        R.string.report_name_format,
        name == null ? "" : name
));
~~~

### 3.7 验收

1. Build。检查点：新增资源、ID 和 Java 通过编译。
2. Run。检查点：输入页出现姓名框。
3. 输入姓名和合法 BMI 数据。检查点：姓名不是空白。
4. 点击报告。检查点：报告显示刚才输入的姓名。
5. 返回后清空姓名。检查点：再次提交会显示必填错误。

这轮只增加显示字段，BMI 公式不需要修改。如果题目说“再次打开仍记住姓名”，再把 name 接入 preferences；若说“历史里每条记录显示当时姓名”，还要决定数据库是否保存姓名快照或引用稳定 userId。

## 4. 控件怎样选，新增时要改哪里

| 题目输入 | 常用控件 | Java 读取方式 | 常见漏项 |
|---|---|---|---|
| 姓名、备注 | EditText | getText().toString() | 长度/空值校验 |
| 数量、人数 | EditText | Integer.parseInt | 不能用小数解析后静默取整 |
| 分数、身高 | EditText | Double.parseDouble | 范围与有限数校验 |
| 可为负的温度 | EditText | Double.parseDouble | inputType 要允许符号 |
| 类别、单位、用户 | Spinner | getSelectedItemPosition / 对应对象 | 显示文字与内部代码分开 |
| 单选规则 | RadioGroup | getCheckedRadioButtonId | 未选时可能为 -1 |
| 是否会员/开关 | CheckBox 或 Switch | isChecked | 默认值与保存状态 |
| 日期 | Button/TextView + DatePickerDialog | 回调的年、月、日 | 月份从 0 开始 |
| 多条记录 | ListView 或 RecyclerView | Adapter 数据列表 | 列表顺序不是数据库主键 |
| 加载进度 | ProgressBar | setVisibility | 成功和失败都要结束加载 |

新增资源时用 **右键 res → New → Android Resource Directory/File**；新增 Java 类用 **右键目标包 → New → Java Class**；编辑 XML 时先切 **Code**。新 ID 创建后，在对应 Activity 的 setContentView 之后绑定。[完整创建操作](02-basic-bmi-step-by-step.md)

旧资料入口：

- [布局与常用控件](../ULTIMATE/EXAM_REFERENCE/08_XML布局与常用控件.md)
- [输入校验、Toast、Dialog](../ULTIMATE/EXAM_REFERENCE/09_输入校验_Toast_Dialog.md)
- [列表、日期、时间选择](../ULTIMATE/EXAM_REFERENCE/27_常用控件扩展与日期时间选择.md)
- [RecyclerView 布局](../ULTIMATE/EXAM_REFERENCE/templates/08_widgets/activity_recycler_example.xml)
- [列表行布局](../ULTIMATE/EXAM_REFERENCE/templates/08_widgets/row_simple_item.xml)
- [SimpleItem.java](../ULTIMATE/EXAM_REFERENCE/templates/08_widgets/SimpleItem.java)
- [SimpleItemAdapter.java](../ULTIMATE/EXAM_REFERENCE/templates/08_widgets/SimpleItemAdapter.java)

这些旧模板的包名和 R import 要按第 14 节适配。使用 RecyclerView 时核对项目依赖；不要把旧讲义“离线缓存”一句当成当前考试禁止浏览的规则。

## 5. 变式一：加权成绩计算器

### 5.1 先改数据合同

假设题目要求输入两门课的分数和学分：

| 字段 | 类型 | 合法性示例 | XML ID |
|---|---|---|---|
| 第一门分数 | double | 0—100 | score1ET |
| 第一门学分 | double | 大于 0 | credit1ET |
| 第二门分数 | double | 0—100 | score2ET |
| 第二门学分 | double | 大于 0 | credit2ET |
| 加权平均 | double | 由公式产生 | report_average |

这是练习假设，真实题目给出不同满分、允许零学分或其他权重规则时要按题目调整。

公式：

`平均分 = Σ(分数 × 学分) / Σ学分`

不能把两个分数简单平均后称为加权平均。

### 5.2 具体改动顺序

1. 打开默认和中文 strings。检查点：准备成绩、学分、平均分、错误提示的新 key。
2. 将输入布局改成四个明确的输入框。检查点：ID 与上表对应。
3. 如保留横屏布局，同步改 layout-land。检查点：横屏仍包含四个 ID。
4. 打开 Main。检查点：找到旧 age、height、weight、gender 的绑定和读取。
5. 删除不再属于本题的年龄/性别处理。检查点：不会把成绩传给儿童 BMI 分类。
6. 将四个输入都按 double 读取。检查点：小数学分可以保留。
7. 在 model 包新建 `ScoreCalculator`。检查点：准确目标为 `app/src/main/java/com/example/myapplication/model/ScoreCalculator.java`。
8. 放入下方计算类。检查点：包名与目录相符。
9. 在提交时调用新的 weightedAverage。检查点：Main 不再调用 BmiCalculator 来验证分数。
10. 将报告合同改成平均分等本题字段。检查点：发送和接收的 key/类型一致。
11. 修改 Report 中的显示和分类。检查点：不再引用 UNDERWEIGHT 等 BMI 枚举。
12. Build 后 Run。检查点：用下面的加权样例验证。

### 5.3 可独立阅读的业务计算类

~~~java
package com.example.myapplication.model;

public final class ScoreCalculator {
    private ScoreCalculator() {}

    public static double weightedAverage(double[] scores, double[] credits) {
        if (scores == null || credits == null
                || scores.length == 0
                || scores.length != credits.length) {
            throw new IllegalArgumentException("Invalid course list");
        }

        double weightedSum = 0.0;
        double creditSum = 0.0;

        for (int i = 0; i < scores.length; i++) {
            if (!Double.isFinite(scores[i])
                    || scores[i] < 0 || scores[i] > 100
                    || !Double.isFinite(credits[i])
                    || credits[i] <= 0) {
                throw new IllegalArgumentException("Invalid score or credit");
            }
            weightedSum += scores[i] * credits[i];
            creditSum += credits[i];
        }

        double average = weightedSum / creditSum;
        if (!Double.isFinite(weightedSum)
                || !Double.isFinite(creditSum)
                || !Double.isFinite(average)) {
            throw new IllegalArgumentException("Invalid result");
        }
        return average;
    }
}
~~~

两门课的调用形状：

~~~java
double average = ScoreCalculator.weightedAverage(
        new double[]{score1, score2},
        new double[]{credit1, credit2}
);
~~~

这段调用中的四个变量应来自你读取并解析的四个输入框。在 MainActivity 的 import 区加入 `import com.example.myapplication.model.ScoreCalculator;`，或通过 IDE 自动导入确认是当前工程的这个类。catch 后显示题目对应的成绩提示，不能继续显示“年龄必须 6—120”。

### 5.4 报告合同例子

| Main | Report |
|---|---|
| `putExtra("average", average)` | `getDoubleExtra("average", Double.NaN)` |
| `putExtra("student_name", name)` | `getStringExtra("student_name")` |
| `putExtra("course_count", scores.length)` | `getIntExtra("course_count", 0)` |

如果题目要求报告列出每门课程，可传相应数组或根据记录 ID 查询；不要仅传平均分却期望另一页凭空恢复原始各科数据。

### 5.5 验收与加难

| 用例 | 预期 |
|---|---|
| 80 分、3 学分；90 分、1 学分 | 82.50 |
| 分数 0 | 按本练习合法 |
| 分数 101 | 拒绝 |
| 学分 0 | 按本练习拒绝 |
| 没有课程 | 显示无可计算课程 |
| 新增第三门课 | 公式自动纳入，不写死只算两门 |

加难为“任意课程数”时，再增加列表、添加/删除课程按钮和课程对象。加难为“同一学生多次考试”时，主键可能需要 student_id、course_id、exam_id 的组合，而不是日期唯一。

## 6. 变式二：温度换算

温度题最适合检验你是否真正摆脱了 BMI 的校验假设。

### 6.1 必须改变的部分

| BMI 假设 | 温度题改法 |
|---|---|
| 身高、体重必须大于 0 | 摄氏/华氏可以为 0 或负数 |
| 身高单位 cm | 输入单位由转换模式决定 |
| 两个正数参与公式 | 一个数值＋转换方向 |
| 性别 Spinner | 可改为 C → F / F → C 模式 Spinner |
| BMI 分类 | 若题目不要求分类，就不保留 BMI 分类 |
| 模型 age 6—120 | 删除不相关年龄限制 |

XML 输入类型：

~~~xml
android:inputType="numberDecimal|numberSigned"
~~~

公式：

~~~java
double fahrenheit = celsius * 9.0 / 5.0 + 32.0;
double celsius = (fahrenheit - 32.0) * 5.0 / 9.0;
~~~

使用 9.0、5.0 避免把整数除法放进公式。

### 6.2 逐步修改

1. 打开 strings，增加两种模式的显示文字。检查点：内部模式可用固定代码区分。
2. 修改布局为一个数值输入和一个模式 Spinner。检查点：ID 明确，如 temperatureET、modeSpinner。
3. 在 Main 读取数值与模式。检查点：不再读取年龄或性别。
4. 将校验改为空值、可解析、有限数以及题目另行指定的范围。检查点：-40 不会被原“必须大于 0”拒绝。
5. 在模型或独立方法中计算。检查点：只进行当前选中方向的一次转换。
6. 报告传递 inputValue、outputValue、mode。检查点：单位能够准确显示。
7. Run 以下样例。检查点：数值和单位同时正确。

| 输入 | 输出 |
|---|---|
| 0 °C | 32 °F |
| 100 °C | 212 °F |
| -40 °C | -40 °F |
| 98.6 °F | 37 °C |

如果另加 Kelvin，低于绝对零度的校验属于新增规则；不要为了一个模式把其他模式的合法负值全部拒绝。

## 7. 变式三：购物结算

### 7.1 先写清运算顺序

假设练习规则是：单价乘数量得到小计，先打折，再对折后金额计算税，最后加运费。

| 字段 | 建议表示 | 作用 |
|---|---|---|
| 单价 | 整数分或 BigDecimal | 避免把金额当普通二进制浮点 |
| 数量 | int | 必须是允许范围内的整数 |
| 折扣 | 明确表示为 0—100 百分比或折扣率 | 不能把 10% 与 0.1 混用 |
| 税率 | 明确百分比 | 税基按题目 |
| 运费 | 整数分 | 是否参与折扣/税按题目 |
| 商品/会员类型 | Spinner/CheckBox | 分支规则 |
| 最终金额 | 整数分或 BigDecimal | 格式化成两位小数 |

例如“100 元小计、减 10%、税率 10%、运费 5 元”，按上述规则是 `100 × 0.9 × 1.1 + 5 = 104` 元。如果先把运费纳入税基，结果就不同，因此先写规则再写公式。

### 7.2 具体修改位置

1. strings 改成单价、数量、折扣、运费、总价。检查点：错误提示也变成购物用语。
2. XML 新增对应控件。检查点：数量输入不允许当作小数数量，除非题目允许。
3. Main 读取输入。检查点：单价仍先是字符串。
4. 模型按题目顺序计算。检查点：金额精度和舍入点明确。
5. Report 显示小计、优惠、税、运费和总价。检查点：不能只显示总额却无法核对组成。
6. 若需保存购物记录，使用独立订单 ID。检查点：同日第二笔订单不会覆盖第一笔。
7. 用 0 优惠、最大优惠、空数量、数量 0 等边界测试。检查点：符合题目定义。

### 7.3 金额读入与显示的小片段

从字符串读为整数分：

~~~java
long priceCents = new java.math.BigDecimal(priceText)
        .movePointRight(2)
        .longValueExact();
~~~

使用前先检查格式、是否允许超过两位小数及是否允许负数，并捕捉非法数字或不能精确转整数的情况。

整数分显示为两位小数：

~~~java
String formattedPrice = java.math.BigDecimal
        .valueOf(priceCents, 2)
        .toPlainString();
~~~

整数量乘法可用：

~~~java
long subtotalCents = Math.multiplyExact(priceCents, (long) quantity);
~~~

这样极大数量溢出时可以被捕捉，而不是悄悄得到错误金额。涉及折扣或税的舍入，使用 BigDecimal 并明确 RoundingMode；不要用把 double 乘 100 再强转 long 的方式随意截断金额。[官方：BigDecimal](https://developer.android.com/reference/java/math/BigDecimal)

## 8. 变式四：记账，一天多笔的完整数据设计

### 8.1 先换主键

增强 BMI 用 `record_date TEXT PRIMARY KEY`，表示一天一条。记账通常要求同一天多笔，因此改为独立 ID：

~~~sql
CREATE TABLE expenses (
    _id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id TEXT NOT NULL,
    record_date TEXT NOT NULL,
    amount_cents INTEGER NOT NULL,
    category TEXT NOT NULL,
    note TEXT NOT NULL DEFAULT ''
);
~~~

本练习用 amount_cents 存金额分，user_id 支持后续用户隔离。若题目只做单用户，可先固定一个明确的用户 ID。

### 8.2 从增强 BMI 迁移的改动表

| 原文件/职责 | 记账时需要改什么 |
|---|---|
| Main | 日期、金额、类别、备注读取和校验 |
| BmiRecord | 改成记录对象，包含 long id、long amountCents、date、category、note、userId |
| BmiHistoryDbHelper | 新表、insert/query/update/delete、迁移 |
| Repository | 对外提供记账操作，不再叫 saveTodayRecord |
| MeasurementViewModel | 管理本次新增/编辑保存与错误状态 |
| HistoryViewModel | 提供筛选后的记录、合计、图表数据 |
| HistoryActivity | 显示金额、类别、备注与编辑/删除入口 |
| ChartView | 显示每日合计，不再把每笔金额当一天的总额 |
| strings | 日期、金额、类别、备注、合计等所有文字 |

旧通用参考：

- [SQLite 讲义](../ULTIMATE/EXAM_REFERENCE/15_SQLite数据库.md)
- [SQL 设计与查询](../ULTIMATE/EXAM_REFERENCE/32_SQL数据库设计与查询速查.md)
- [SimpleDailyRecord.java](../ULTIMATE/EXAM_REFERENCE/templates/04_storage/SimpleDailyRecord.java)
- [SimpleDailyDbHelper.java](../ULTIMATE/EXAM_REFERENCE/templates/04_storage/SimpleDailyDbHelper.java)

注意最后这个旧 Helper 仍是“每天一条”的模板，已有 saveLatestForDate、updateValue、deleteDate。可以参考方法写法，但记账题必须修改主键和保存策略，不能原样沿用同日替换。

### 8.3 新增记录

一次有效提交调用 insert。向 ContentValues 放入每个字段，不手动把用户输入拼成 SQL 字符串：

~~~java
ContentValues values = new ContentValues();
values.put("user_id", userId);
values.put("record_date", selectedDate);
values.put("amount_cents", amountCents);
values.put("category", categoryCode);
values.put("note", note);

long id = db.insert("expenses", null, values);
if (id == -1) {
    throw new IllegalStateException("Insert failed");
}
~~~

该片段位于你的 DbHelper/Repository 数据操作里，db 是已经取得的 SQLiteDatabase。表名和字段必须与新表一致。

### 8.4 必做验收

1. 同一天保存一笔 10 元餐饮。检查点：记录数增加 1。
2. 同一天再保存一笔 20 元交通。检查点：记录数再次增加 1。
3. 查询当天。检查点：两笔都存在。
4. 查询当天合计。检查点：为 30 元。
5. 修改其中一笔。检查点：只改变选中的 ID。
6. 删除另一笔。检查点：不会按日期把当天所有记录删掉。
7. 重开 App。检查点：剩余数据仍存在。

## 9. 多日期：让用户选日期，不在保存时偷偷改回今天

### 9.1 添加日期控件

1. 在 strings 添加日期标签。检查点：默认和中文 key 一致。
2. 在输入布局添加一个日期 TextView 或 Button。检查点：例如 ID 为 dateButton。
3. 在 Activity 创建 `String selectedDate` 成员。检查点：初始值按题目设为今天或未选择。
4. 在 onCreate 中绑定 dateButton。检查点：setContentView 已先执行。
5. 在点击监听中打开 DatePickerDialog。检查点：选择结果会更新 selectedDate 和显示文字。

回调形状参考：

~~~java
Calendar calendar = Calendar.getInstance();

new DatePickerDialog(
        this,
        (view, year, month, dayOfMonth) -> {
            selectedDate = String.format(
                    Locale.US, "%04d-%02d-%02d",
                    year, month + 1, dayOfMonth);
            dateButton.setText(selectedDate);
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
).show();
~~~

需要 `android.app.DatePickerDialog`、`java.util.Calendar`、`java.util.Locale`。month 从 0 开始，格式化显示时加 1。[官方：日期和时间选择器](https://developer.android.com/develop/ui/views/components/pickers)

### 9.2 将日期传到真正保存的位置

| 环节 | 原增强 BMI | 支持选择日期后 |
|---|---|---|
| Main | 没有用户选择日期 | 读取 selectedDate |
| ViewModel | save(age, male, height, weight) | 增加 date 参数 |
| Repository | saveTodayRecord(...) | 新方法 saveRecord(date, ...) |
| DbHelper | 内部 formatDate(new Date()) | 使用传入且验证过的 date |
| 数据对象 | date 来自数据库 | 保持实际选择日期 |
| Report | 可不显示日期 | 若题目要求则传入并显示 |

只在界面显示选中日期，却仍调用写死 today 的数据库方法，会把所有记录保存到今天。

### 9.3 日期统一格式与范围

数据库统一用 `yyyy-MM-dd`，显示可以按语言转换。固定宽度日期字符串适合按字典序比较，但混入 `1/2/2026` 或 `2026-1-2` 后就不能依赖同样排序。

要验证合法日期；若允许手动输入，不能只验证长度和连字符。SimpleDateFormat 可关闭宽松解析，并确认完整文本被解析。

测试至少包含月末、跨年、闰日、日期范围边界。未来日期是否允许按题目决定；当前增强版的“最近 30 日”查询排除今天之后的日期。

### 9.4 日期和时间是两种需求

如果要求一天多次测量，只有 date 不够区分记录。可以使用独立记录 ID，加时间字段，或使用题目要求的时间戳。不能只把字符串格式从日期改成日期时间，却不重新考虑筛选、显示和主键含义。

## 10. 多用户：用户 ID 必须进入所有数据操作

### 10.1 每个用户每天一条 BMI

一行的唯一性改为：

~~~sql
PRIMARY KEY (user_id, record_date)
~~~

示意表结构：

~~~sql
CREATE TABLE bmi_records (
    user_id TEXT NOT NULL,
    record_date TEXT NOT NULL,
    bmi REAL NOT NULL,
    age INTEGER NOT NULL,
    gender TEXT NOT NULL,
    height_cm REAL NOT NULL,
    weight_kg REAL NOT NULL,
    is_demo INTEGER NOT NULL DEFAULT 0,
    PRIMARY KEY (user_id, record_date)
);
~~~

### 10.2 修改顺序

1. 确定稳定 userId，例如 u001、u002。检查点：不是依赖会变化的显示姓名。
2. 在用户选择控件中维护“显示姓名 → userId”的对应。检查点：重复姓名不会自动合并用户。
3. 给记录对象增加 userId。检查点：构造方法和读取代码都更新。
4. 修改建表约束并设计旧数据迁移。检查点：不是只给 UI 加姓名。
5. 给保存方法增加 userId 参数。检查点：每次 ContentValues 写入用户。
6. 给读取方法增加 userId 条件。检查点：历史只显示当前用户。
7. 给更新和删除也增加 userId 条件。检查点：不会影响另一用户的数据。
8. 如个人资料按用户保存，给 preferences 做明确的用户隔离。检查点：切用户时不会自动填入前一个人的年龄。
9. 切换用户时重新加载列表和图表。检查点：旧用户的状态不会残留在界面。
10. 做交叉测试。检查点：u001 与 u002 同一天各有一条独立记录。

查询条件示例：

~~~java
"user_id = ? AND record_date >= ? AND record_date <= ?"
~~~

参数顺序：

~~~java
new String[]{userId, startDate, endDate}
~~~

### 10.3 每个用户每天多条

如果题目改成多次记录，就使用独立 ID，user_id 与 date 是普通字段/索引字段，不再把两者组合设为“一天只能一条”的约束。**用户数和每日记录数是两个独立设计维度。**

## 11. CRUD：新增、读取、修改、删除怎样接到界面

CRUD 是四种操作，不等于在数据库里写出四个方法后界面就自动有四个按钮。

| 操作 | UI 入口 | 数据层操作 | 成功后 |
|---|---|---|---|
| Create 新增 | 新增/保存按钮 | insert | 刷新列表与统计 |
| Read 读取 | 进入历史、筛选按钮 | query | 显示列表/空态 |
| Update 修改 | 点中记录进入编辑 | update by ID | 保持同一 ID，刷新 |
| Delete 删除 | 选中记录的删除按钮/菜单 | delete by ID | 清除该项并刷新 |

### 11.1 列表记录必须带稳定 ID

[旧 SimpleItem](../ULTIMATE/EXAM_REFERENCE/templates/08_widgets/SimpleItem.java) 只有简单展示字段时，要为编辑题增加 `long id` 或直接使用你的业务记录对象。

不能把 Adapter 的第 3 行当成数据库 ID=3。筛选、排序、删除之后，位置会变化。

在点击回调里使用记录对象的 id；如必须使用位置，先检查它不是 `RecyclerView.NO_POSITION`，再从当前列表获取对象。

### 11.2 编辑流程

1. 用户点击一条记录。检查点：拿到该对象的稳定 ID。
2. 将 record_id 传给编辑页，或在当前页保存 editingId。检查点：编辑身份明确。
3. 读取该 ID 的现有记录。检查点：输入框显示旧值。
4. 用户修改并按保存。检查点：重新执行校验。
5. 后台调用 update。检查点：where 条件包含正确 ID，必要时包含 userId。
6. 检查返回的受影响行数。检查点：应修改一条；0 条说明记录不存在或条件不匹配。
7. 刷新历史列表、总计和图表。检查点：不会再额外插入第二条。

更新金额和备注片段：

~~~java
ContentValues changes = new ContentValues();
changes.put("amount_cents", amountCents);
changes.put("note", note);

int changed = db.update(
        "expenses",
        changes,
        "_id = ? AND user_id = ?",
        new String[]{String.valueOf(recordId), userId}
);
~~~

### 11.3 删除流程

1. 用户对目标记录选择删除。检查点：显示当前记录的信息。
2. 若题目要求确认框，显示确认并等待选择。检查点：取消不会执行删除。
3. 用户确认后，后台调用 delete。检查点：只用该 ID 和当前用户。
4. 检查受影响行数。检查点：预期一条或已不存在。
5. 重新查询。检查点：删除项消失。
6. 更新空态、统计和图表。检查点：删完最后一项也不崩溃。

~~~java
int deleted = db.delete(
        "expenses",
        "_id = ? AND user_id = ?",
        new String[]{String.valueOf(recordId), userId}
);
~~~

不要在单条删除中把 whereClause 传 null，也不要仅按 date 删除一天多笔记录。

### 11.4 后台执行与刷新

沿用增强版的模式：Activity 发起操作 → ViewModel/Repository 在后台访问数据库 → 主线程发布结果 → Activity 更新 UI。不要在每次 onDraw 中查数据库，也不要把耗时操作放进列表每一行的绑定方法。

[官方：SQLite API](https://developer.android.com/training/data-storage/sqlite)

## 12. 筛选、排序、统计：先定义查询集合

### 12.1 三种日期范围

| 题目说法 | 应明确的范围 |
|---|---|
| 最近 30 天 | 含今天向前 29 天 |
| 2026 年 11 月 | 2026-11-01（含）到 2026-12-01（不含） |
| 自选起止日期 | 起止是否包含；开始不能晚于结束 |

自然月通常可写：

~~~sql
WHERE record_date >= ? AND record_date < ?
~~~

最近 N 天通常还要限制上界，避免未来记录混入：

~~~sql
WHERE record_date >= ? AND record_date <= ?
~~~

### 12.2 参数化查询

查询本用户、本月、某类别：

~~~java
String selection =
        "user_id = ? AND record_date >= ? "
        + "AND record_date < ? AND category = ?";

String[] args = {
        userId,
        monthStart,
        nextMonthStart,
        categoryCode
};
~~~

再把 selection 和 args 交给 query。不要把姓名、备注、类别直接拼进 SQL 文字。

“全部类别”应改变条件，不是用字符串“全部”去查 category。可根据 UI 选择分成含类别条件和不含类别条件两条明确路径。

### 12.3 排序

允许用户选择最新、最早、金额最高时，内部只选择你预先写好的排序表达式：

~~~java
String orderBy;
if (sortMode == 0) {
    orderBy = "record_date DESC, _id DESC";
} else if (sortMode == 1) {
    orderBy = "record_date ASC, _id ASC";
} else {
    orderBy = "amount_cents DESC, _id DESC";
}
~~~

不能用 selectionArgs 的 `?` 来替代列名和 ASC/DESC。排序表达式应由程序中固定选项选择，值条件才使用参数绑定。

### 12.4 常用统计

下面 SQL 针对本篇 expenses 练习表，不是直接用于未改动的 bmi_records：

本用户本月总额：

~~~sql
SELECT COALESCE(SUM(amount_cents), 0) AS total_cents
FROM expenses
WHERE user_id = ?
  AND record_date >= ?
  AND record_date < ?;
~~~

按类别统计：

~~~sql
SELECT category, SUM(amount_cents) AS total_cents
FROM expenses
WHERE user_id = ?
  AND record_date >= ?
  AND record_date < ?
GROUP BY category
ORDER BY total_cents DESC;
~~~

按日期汇总给折线图：

~~~sql
SELECT record_date, SUM(amount_cents) AS total_cents
FROM expenses
WHERE user_id = ?
  AND record_date >= ?
  AND record_date < ?
GROUP BY record_date
ORDER BY record_date ASC;
~~~

总额没有记录时可以显示 0；平均值没有样本时通常应显示“暂无数据”，不能自动把它当成真实平均 0。根据题目决定缺失值语义。

### 12.5 测试筛选是否真的生效

准备一组能区分条件的数据：

| 用户 | 日期 | 类别 | 金额 |
|---|---|---|---:|
| u001 | 2026-11-01 | food | 10.00 |
| u001 | 2026-11-01 | transport | 20.00 |
| u001 | 2026-11-30 | food | 5.00 |
| u001 | 2026-12-01 | food | 99.00 |
| u002 | 2026-11-01 | food | 88.00 |

查询 u001 的 11 月应得到 35.00；再筛 food 应为 15.00。u002 的 88.00 和 12 月的 99.00 都不应混入。

## 13. 统计图：换了题目就重看数据与坐标

### 13.1 什么图适合什么数据

| 需求 | 更合适的表示 |
|---|---|
| BMI/体重随日期变化 | 日期折线图 |
| 每日消费合计 | 日期折线图或柱状图 |
| 各类别支出比较 | 类别柱状图 |
| 各科分数比较 | 类别柱状图 |
| 类别占总额比例 | 比例图；先处理总额为零 |
| 一天多次测量 | 时间戳轴，或按题目指定聚合 |

### 13.2 把 BMI 图改成体重图

1. 打开记录模型。检查点：已有 weightKg 字段可读取。
2. 打开数据库查询。检查点：weight_kg 确实被返回。
3. 打开 BmiTrendChartView。检查点：找到当前读取 record.bmi 的位置。
4. 将取值和范围计算统一改为 weightKg，或给图表传入通用数值点。检查点：不是只改线上的一个值。
5. 修改标题、Y 轴单位和无数据提示。检查点：不再显示 BMI。
6. 运行两条不同体重数据。检查点：列表和图上一致。

### 13.3 把 BMI 图改成每日消费图

1. 先完成第 12 节按日期 GROUP BY 的查询。检查点：一天只有一个汇总点。
2. 定义图表点，如 date 与 totalCents。检查点：不是把所有明细当作已经汇总。
3. 将整数分按明确比例映射到显示单位。检查点：10.00 元不会画成 1000 元。
4. 按日期升序提供给图表。检查点：线不会来回折返。
5. 定义没有记录的日子是缺失还是 0。检查点：符合题目含义。
6. 修改范围、刻度、标题和列表格式。检查点：文字与数据一致。

### 13.4 必测图表边界

- 空列表：显示无数据。
- 单个点：显示点，不要求凭空出现线段。
- 所有 Y 值相同：给范围留空间，避免除以零。
- 大量日期：不让每个数值标签重叠；精确值可在列表显示。
- 日期有间隔：时间轴按日期间隔，或明确标为类别轴。
- 负值：例如温度或净收支，Y 范围必须能覆盖。
- 筛选后刷新：列表、总计和图都使用同一组条件。
- 演示数据：如纳入图表要明确标记；实际统计是否排除按题目。

旧参考：[Canvas 折线图讲义](../ULTIMATE/EXAM_REFERENCE/18_Canvas折线图.md) · [SimpleLineChartView.java](../ULTIMATE/EXAM_REFERENCE/templates/04_storage/SimpleLineChartView.java)

## 14. 包名与旧模板适配：不要只改第一行

新示例统一 `com.example.myapplication`；ULTIMATE 和原 A5 多数使用 `com.example.bmi`。从旧模板取一个模块时，先看它声明的具体子包。

### 14.1 保留当前 com.example.myapplication 的做法

1. 阅读旧模板第一行 package。检查点：知道原来的完整包，例如 com.example.bmi.history。
2. 在当前工程建立对应子包 history。检查点：真实路径为 `app/src/main/java/com/example/myapplication/history`。
3. 创建正确类名。检查点：文件名与 public class 相同。
4. 放入参考内容。检查点：完整源码已经进入目标文件。
5. 将 package 前缀改为 com.example.myapplication。检查点：保留 .history 等有意义的子包。
6. 修改该文件中的内部 import 前缀。检查点：引用当前工程的类和 R。
7. 检查 XML 中是否有自定义 View 全限定名。检查点：改成当前完整包名。
8. 检查 Manifest 中的 Activity 名。检查点：能解析到当前类。
9. 检查资源和依赖。检查点：不只做到 Java import 不报红。
10. Build。检查点：模块真正编译通过。
11. Run 相应入口。检查点：新功能在实际页面上被调用。

### 14.2 如果整套新工程使用其他包名

可以统一替换 `com.example.myapplication` 为你的 namespace 前缀，但必须覆盖 Java package、内部 import、自定义 View XML、必要的完整 Manifest 类名。applicationId 可独立存在，不必为了包名变化强制相同。

初学练习优先按教程建立正确包结构，再逐文件修改。若使用 **Refactor → Rename**，先看预览范围；不要对资料仓库和 app 的所有文本无差别替换。

### 14.3 旧模板文件名后缀

旧资料中的 `MainActivity_A5.java` 等名称是资料库的区分方式，内部 public class 可能仍叫 MainActivity。放到目标工程时应按 [CODE_INDEX](../ULTIMATE/EXAM_REFERENCE/CODE_INDEX.md) 的目标路径命名。

不能把 MainActivity_A5.java 与 MainActivity.java 一起放入同一个包，然后让它们都声明 public class MainActivity。

## 15. 数据库结构变化：把迁移也算进任务

### 15.1 新增一列的例子

假设当前 bmi_records 没有 note，要升级到版本 2：

1. 在新建数据库的 CREATE TABLE 中加入 note。检查点：全新安装也有这个字段。
2. 将 DATABASE_VERSION 增为 2。检查点：旧数据库有升级触发条件。
3. 在 onUpgrade 中加入从旧版本到新版本的语句。检查点：只对需要升级的版本执行。
4. 修改记录对象。检查点：增加 note 字段与构造参数。
5. 修改写入 ContentValues。检查点：保存 note。
6. 修改 SELECT 列和 Cursor 读取。检查点：能读出 note。
7. 修改界面显示/编辑。检查点：不是只在表里存在。
8. 分别验证全新数据库和旧版本升级。检查点：两条路径都成立。

迁移片段：

~~~java
if (oldVersion < 2) {
    db.execSQL(
            "ALTER TABLE bmi_records "
            + "ADD COLUMN note TEXT NOT NULL DEFAULT ''"
    );
}
~~~

这是“给现有表加 note”的特定示例。若旧表已经有该列，不能再执行同一语句。

### 15.2 更换主键不能靠加一行字段完成

从“日期主键”改成“用户＋日期主键”，或改成“独立自增 ID”，通常需要新表结构、迁移数据和替换旧表。先定义旧记录属于哪个用户以及如何保留，不要直接删表代替迁移。

如果题目是完全新建应用、没有要求保留旧练习数据，可用独立新数据库进行开发；如果题目要求升级并保留数据，必须实现迁移。[官方：SQLiteOpenHelper](https://developer.android.com/reference/android/database/sqlite/SQLiteOpenHelper)

## 16. 题目关键词 → 资料入口

| 关键词 | 优先读的说明 | 可读源码 |
|---|---|---|
| 页面跳转、传值、返回 | [Intent/Bundle](../ULTIMATE/EXAM_REFERENCE/07_Intent_Bundle_页面跳转.md) | [基础 Main](../examples/01-basic/app/src/main/java/com/example/myapplication/MainActivity.java)、[基础 Report](../examples/01-basic/app/src/main/java/com/example/myapplication/ReportActivity.java) |
| 输入检查、提示框 | [校验/Toast/Dialog](../ULTIMATE/EXAM_REFERENCE/09_输入校验_Toast_Dialog.md) | [基础计算器](../examples/01-basic/app/src/main/java/com/example/myapplication/model/BmiCalculator.java) |
| 中英文 | [多语言](../ULTIMATE/EXAM_REFERENCE/10_中英文多语言.md) | [LocaleHelper](../examples/02-enhanced/app/src/main/java/com/example/myapplication/LocaleHelper.java) |
| 右上角菜单、长按 | [菜单](../ULTIMATE/EXAM_REFERENCE/11_OptionsMenu_ContextMenu.md) | [options](../examples/02-enhanced/app/src/main/res/menu/options_menu.xml)、[context](../examples/02-enhanced/app/src/main/res/menu/context_menu.xml) |
| 横屏、旋转、状态 | [横竖屏](../ULTIMATE/EXAM_REFERENCE/12_横竖屏适配.md)、[生命周期](../ULTIMATE/EXAM_REFERENCE/06_Activity生命周期与状态恢复.md) | [增强 Main](../examples/02-enhanced/app/src/main/java/com/example/myapplication/MainActivity.java) |
| MVP/MVVM/MVI | [架构说明](../ULTIMATE/EXAM_REFERENCE/13_MVP_MVVM_MVI架构.md) | [三套模板](../ULTIMATE/EXAM_REFERENCE/templates/02_architecture/) |
| 记住设置 | [SharedPreferences](../ULTIMATE/EXAM_REFERENCE/14_SharedPreferences.md) | [UserPreferencesRepository](../examples/02-enhanced/app/src/main/java/com/example/myapplication/storage/UserPreferencesRepository.java) |
| CRUD、筛选、排序 | [数据库](../ULTIMATE/EXAM_REFERENCE/15_SQLite数据库.md)、[SQL](../ULTIMATE/EXAM_REFERENCE/32_SQL数据库设计与查询速查.md) | [通用每日 Helper](../ULTIMATE/EXAM_REFERENCE/templates/04_storage/SimpleDailyDbHelper.java) |
| 状态观察、后台数据 | [ViewModel/LiveData](../ULTIMATE/EXAM_REFERENCE/16_ViewModel_LiveData_Repository.md) | [HistoryViewModel](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/HistoryViewModel.java) |
| HTTP、JSON、线程 | [网络讲义](../ULTIMATE/EXAM_REFERENCE/17_HTTP_API_JSON_线程.md) | [AiRepository](../examples/02-enhanced/app/src/main/java/com/example/myapplication/ai/AiRepository.java)，仅考前课程阅读 |
| 图表 | [Canvas](../ULTIMATE/EXAM_REFERENCE/18_Canvas折线图.md) | [BmiTrendChartView](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiTrendChartView.java) |
| Fragment/Service/Receiver | [组件讲义](../ULTIMATE/EXAM_REFERENCE/19_Service_BroadcastReceiver_Fragment.md) | [组件模板目录](../ULTIMATE/EXAM_REFERENCE/templates/06_components/) |
| 日期、时间、列表 | [控件扩展](../ULTIMATE/EXAM_REFERENCE/27_常用控件扩展与日期时间选择.md) | [列表模板目录](../ULTIMATE/EXAM_REFERENCE/templates/08_widgets/) |
| 权限、测试 | [权限与调试](../ULTIMATE/EXAM_REFERENCE/28_权限_Manifest_测试与调试.md) | [权限示例](../ULTIMATE/EXAM_REFERENCE/templates/06_components/RuntimePermissionExample.java) |
| 组合题、时间规划 | [拆题](../ULTIMATE/EXAM_REFERENCE/31_考试题目拆解与功能决策树.md)、[组合配方](../ULTIMATE/EXAM_REFERENCE/36_常见功能组合配方.md) | [旧代码索引](../ULTIMATE/EXAM_REFERENCE/CODE_INDEX.md) |

旧资料完整保留用于查阅。旧文中的包名、界面按钮、离线假设与具体模板约束，按本系列和老师最新要求核对，不自动视为当前环境设置。

## 17. 从会改一项，到能做一道组合题

### 第一轮：只改显示

- 改标题、按钮、默认语言。
- 改报告显示精度。
- 验收：指出 strings、布局、Java 哪个需要改。

### 第二轮：加一个字段

- 做本篇姓名练习。
- 再独立加备注。
- 验收：从输入到报告完整显示；能说明是否需要持久化。

### 第三轮：换公式与校验

- 做温度换算。
- 做两门课加权平均。
- 验收：新题允许的 0/负数不被旧 BMI 规则误拦截。

### 第四轮：换保存规则

- 把一天一条改成一天多笔。
- 做新增、编辑、删除。
- 验收：稳定 ID 正确；列表、统计和图表一致刷新。

### 第五轮：组合约束

- 多用户＋多日期＋筛选排序。
- 自然月＋分类统计＋图表。
- 验收：跨用户、跨月边界、空列表、同日多笔均正确。

### 最后一轮：从 New Project 限时完成

只使用许可参考资料。先做题目要求的最小完整流程，再补边界和展示；每增加一个模块就运行一个能区分对错的样例。

把卡点记录成“我忘了修改哪一层”，而不只是“我不熟”。例如：

- 新增字段漏了 Intent 接收。
- 日期选择没有传入保存方法。
- 删除用了列表位置。
- 改表后没有迁移。
- 图表使用全部数据，列表用了筛选数据。

这样的记录能直接指导下一次练习。上面覆盖的是常见模块和迁移方法，实际考试仍需逐条对照题目要求。

## 官方资料

- [Android 资源与限定符](https://developer.android.com/guide/topics/resources/providing-resources)
- [新增 Java 类](https://developer.android.com/studio/write/create-java-class)
- [Intent 与页面数据传递](https://developer.android.com/guide/components/intents-filters)
- [日期与时间选择器](https://developer.android.com/develop/ui/views/components/pickers)
- [RecyclerView](https://developer.android.com/develop/ui/views/layout/recyclerview)
- [SharedPreferences](https://developer.android.com/training/data-storage/shared-preferences)
- [SQLite 的插入、查询、修改与删除](https://developer.android.com/training/data-storage/sqlite)
- [SQLiteDatabase API](https://developer.android.com/reference/android/database/sqlite/SQLiteDatabase)
- [SQLiteOpenHelper 与版本升级](https://developer.android.com/reference/android/database/sqlite/SQLiteOpenHelper)
- [BigDecimal](https://developer.android.com/reference/java/math/BigDecimal)
- [自定义 View 绘图](https://developer.android.com/develop/ui/views/layout/custom-views/custom-drawing)

