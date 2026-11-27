# 13｜SQLite、统计与状态：题目变复杂时的具体修改路线

## 1. 在建表之前，先回答三个问题

1. 一条记录有哪些字段？
2. 哪几个字段相同，就表示“同一条记录”？
3. 查询要按什么范围、顺序和分组显示？

明确这些后再选择主键。主键决定同一天再次保存到底是更新还是新增。

## 2. 三种常用数据规则的完整代码

| 规则 | 完整代码 | 本例行为 |
|---|---|---|
| 单用户每天最新BMI | [BmiHistoryDbHelper](../examples/02-enhanced/app/src/main/java/com/example/myapplication/history/BmiHistoryDbHelper.java) | 日期PRIMARY KEY，第二次替换同日数据 |
| 同一天允许多条记录 | [RecordsDb](../examples/03-records-lab/app/src/main/java/com/example/myapplication/records/RecordsDb.java) | 自增_id，每次新增独立行；修改用原ID |
| 多用户每天最新值 | [UserDailyDb](../examples/05-sql-patterns/UserDailyDb.java) | 联合主键(user_id,record_date) |

第三套是完整数据库类，不是整个App。复制到storage包后，需要调用它的saveLatest/queryMonth并把返回Point映射到自己的UI。

## 3. 从“单用户每天一条”改成“每人每天一条”

具体操作：

1. 在Main布局增加用户名/用户选择控件。
2. 给记录模型增加userId。
3. 数据库唯一键从record_date改成(user_id,record_date)。
4. save方法接收userId，ContentValues包含该列。
5. 查询增加user_id = ?。
6. 编辑、删除也必须带userId，不能只按日期操作。
7. History页面通过Intent或当前profile知道正在查看哪个用户。
8. 图表只拿当前用户查询结果；切换用户时清掉上一个用户的显示。
9. 数据库已有数据时做迁移；不能只改CREATE TABLE。
10. 测试同一日期user1、user2各存一条，再更新user1，应仍有两条且user2不变。

新帮助类使用事务内update再insert，避免依赖较新SQLite才有的某些UPSERT写法。旧BMI的CONFLICT_REPLACE对简单无关联表可用；如果增加外键，需理解REPLACE可能有删除再插入的副作用，不要机械套用。

## 4. 自然月查询为什么用半开区间

假设要查2026-11：

    record_date >= '2026-11-01' AND record_date < '2026-12-01'

Java用占位符：

    String where = "record_date >= ? AND record_date < ?";
    String[] args = {"2026-11-01", "2026-12-01"};

好处是自动排除下月1日，且不必手算28/29/30/31天。本记录工具的RecordsDb.nextMonth负责跨年，例如2026-12变2027-01。

前提：数据库存的是统一补零的yyyy-MM-dd。若混入2026-2-3，字符串排序就不再等同于日期排序。

最近30天则应计算今天往前29天到今天的包含端点区间；要清楚是否把今天计入。增强BMI按自己的getDateDaysAgo和查询端点使用，不要只改标题就假装变成自然月查询。

## 5. 增加category字段：不能只改CREATE TABLE

假设原records库版本1，想加category：

1. 打开RecordsDb.java。
2. 将构造super的版本从1改2。
3. 修改onCreate，新安装的表包含category TEXT NOT NULL DEFAULT 'Other'。
4. 修改onUpgrade，在oldVersion < 2时执行：

    db.execSQL("ALTER TABLE records ADD COLUMN category TEXT NOT NULL DEFAULT 'Other'");

5. Record.java增加字段和构造参数。
6. save的ContentValues加入category。
7. query投影增加category，Cursor读取位置与构造器一致。
8. XML加Spinner；strings中加类别数组。
9. Main读选中值，调用ViewModel，再传给数据库。
10. 列表、筛选、合计如果需要分类，同步更新。
11. 保持应用安装，升级运行，确认旧记录仍在且category为Other。
12. 再在新安装的环境检查onCreate路径。

这是修改配方，不能把第4步一行粘贴到任意位置就完成整套变更。不要把清空数据作为“升级成功”的证据。

SQLite帮助类的onCreate只在创建新库时运行。应用已经有旧库，修改CREATE TABLE不会自动重建它。

## 6. 多用户日表的迁移思路

从原单用户日表迁移到联合主键，通常需要：

1. 在事务中创建daily_values_new，使用新联合主键。
2. INSERT INTO新表 SELECT一个默认user_id、旧日期和旧value。
3. 验证转换规则能容纳全部旧数据。
4. 删除旧表并把新表重命名。
5. 重新创建需要的索引。
6. 提交事务。

不能用ALTER TABLE简单“修改主键”。如果实际题目是全新的空项目，可以直接从正确的建表结构开始；如果要求保留旧数据，再实现迁移。两种情形不要混淆。

## 7. 常用统计SQL，按字段改

以下是查询配方，完整数据库执行与Cursor关闭参考RecordsDb。

| 需求 | SQL核心 |
|---|---|
| 条数 | SELECT COUNT(*) FROM records WHERE owner = ? |
| 合计分 | SELECT COALESCE(SUM(amount_cents),0) FROM records WHERE owner = ? |
| 平均 | SELECT AVG(amount_cents) FROM records WHERE owner = ? |
| 最大值 | SELECT MAX(amount_cents) FROM records WHERE owner = ? |
| 按天合计 | SELECT day,SUM(amount_cents) FROM records WHERE owner = ? GROUP BY day ORDER BY day ASC |
| 按类别合计 | SELECT category,SUM(amount_cents) FROM records WHERE owner = ? GROUP BY category |
| 最大的5条 | SELECT * FROM records WHERE owner = ? ORDER BY amount_cents DESC LIMIT 5 |
| 最新一条 | SELECT * FROM records WHERE owner = ? ORDER BY day DESC,_id DESC LIMIT 1 |

SUM在极端整数总量下可能溢出。当前记录工具在界面摘要用BigDecimal累加已查记录；题目实际数据量/金额范围明确时，选合适的数值类型。

AVG空集合可能返回NULL；没有记录要显示“暂无记录”，不能随便宣称平均值为0。金额以分存储时，最终显示要除100并格式化，不能把1000分显示成1000元。

## 8. 关键词查询与排序

值使用?占位符，不要把用户输入直接拼入SQL：

    title LIKE ?

args传入%keyword%。如果用户希望搜索真正的%或_字符，还需对LIKE通配符转义；RecordsDb.literalLike展示了完整做法。

列名和ASC/DESC不作为普通值绑定。根据下拉选项从固定白名单选ORDER BY，例如金额降序或日期降序，不接受任意用户SQL文本。

## 9. 编辑为什么必须保存原ID

新增：editingId = -1，执行insert。

编辑：点击某一行，把它的id保留在editingId，输入框回填；保存执行update WHERE _id=? AND owner=?。

如果只把文字放回输入框而没有保存id，点击保存会新增一条重复记录。删除也应该用稳定id，不能用列表位置当数据库id。

列表position只是当前排序里的位置。筛选和排序一变，position就会变。

## 10. 后台线程、UI与生命周期

本示例遵循：

1. 主线程读输入并做快速校验。
2. ViewModel接受已校验的数据。
3. Executor执行数据库任务。
4. 任务结果放入State。
5. Handler回主线程，确认它仍属于当前请求。
6. LiveData通知Activity渲染。

查询用户A后很快切用户B，如果A的慢结果后到，不能盖掉B。记录工具用requestId防过期结果；检查发生在主线程实际投递时，不只是后台结束前。

关闭数据库也排进同一执行器，等已接受的任务结束再close。不能Activity一旋转就关掉仍被ViewModel使用的数据库。

## 11. 消息、导航和数据状态分开考虑

BMI结果可以重复渲染。弹Toast、清空输入、跳转报告这类动作通常只应针对某次成功发生一次。

增强BMI在成功状态被处理后标记已消费；记录工具记录noticeId，避免旋转重复处理旧成功通知。输入草稿在Bundle恢复，并避免系统恢复把已经清空的旧草稿重新塞回来。

不要为了不重复保存，在Manifest写configChanges来绕过全部重建逻辑；先把保存放在真正的用户提交动作里。

## 12. 检验你的数据库规则

| 动作 | 每日最新BMI应怎样 | 多条记录工具应怎样 |
|---|---|---|
| 同一天新增两次 | 一行，最后值 | 两行 |
| 旋转报告页面 | 行数和数据不变 | 行数和数据不变 |
| 修改旧记录 | 依题目定义更新对应日期 | 原id更新，条数不变 |
| 切换用户 | 使用用户条件后互不覆盖 | 互相看不到对方行 |
| 月底/下月1日 | 查询端点正确 | 下月1日不混进本月 |
| 数据库操作失败 | 提示失败，不假装成功 | 保留输入、清除旧查询显示、可重试 |
| 取消删除 | 数据不变 | 数据不变 |

相关完整测试路线：[09](09-test-and-submit.md)、[12](12-records-lab-step-by-step.md)。

官方参考：[Android SQLite](https://developer.android.com/training/data-storage/sqlite)、[SQLite事务](https://www.sqlite.org/lang_transaction.html)、[SQLite冲突策略](https://www.sqlite.org/lang_conflict.html)、[SQLite ALTER TABLE](https://www.sqlite.org/lang_altertable.html)。
