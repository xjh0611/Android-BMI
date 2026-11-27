# 32｜SQLite 数据库设计与 SQL 查询速查

## 1. 先设计表，再写 Java

示例：BMI 一天一条：
```sql
CREATE TABLE bmi_records (
    record_date TEXT PRIMARY KEY,
    bmi REAL NOT NULL,
    age INTEGER NOT NULL,
    gender TEXT NOT NULL,
    height_cm REAL NOT NULL,
    weight_kg REAL NOT NULL
);
```

示例：消费记录一天可多笔：
```sql
CREATE TABLE expenses (
    _id INTEGER PRIMARY KEY AUTOINCREMENT,
    amount REAL NOT NULL,
    category TEXT NOT NULL,
    note TEXT,
    record_date TEXT NOT NULL
);
```

## 2. 常见 SQL

插入：
```sql
INSERT INTO records(date, value) VALUES('2026-11-21', 22.2);
```

查询全部：
```sql
SELECT * FROM records ORDER BY date DESC;
```

条件查询：
```sql
SELECT * FROM records WHERE date >= '2026-11-01';
```

排序：
```sql
SELECT * FROM records ORDER BY value DESC;
```

统计条数：
```sql
SELECT COUNT(*) FROM records;
```

平均值：
```sql
SELECT AVG(value) FROM records;
```

总和：
```sql
SELECT SUM(amount) FROM expenses;
```

按类别分组：
```sql
SELECT category, SUM(amount)
FROM expenses
GROUP BY category;
```

按日期汇总：
```sql
SELECT record_date, SUM(amount)
FROM expenses
GROUP BY record_date
ORDER BY record_date ASC;
```

更新：
```sql
UPDATE records SET value = 23.0 WHERE date = '2026-11-21';
```

删除：
```sql
DELETE FROM records WHERE date = '2026-11-21';
```

## 3. Java query 参数含义

```java
db.query(
    "records",                 // table
    new String[]{"date","value"}, // columns
    "date >= ?",               // selection
    new String[]{startDate},   // selectionArgs
    null,                      // groupBy
    null,                      // having
    "date ASC"                 // orderBy
);
```

参数顺序记忆：
`table, columns, selection, selectionArgs, groupBy, having, orderBy`

使用 `?` 占位符，不要把用户输入直接拼接进 SQL，避免 SQL injection 和引号错误。

## 4. Cursor

```java
try (Cursor cursor = db.query(...)) {
    while (cursor.moveToNext()) {
        int index = cursor.getColumnIndexOrThrow("value");
        double value = cursor.getDouble(index);
    }
}
```

常用方法：
- `moveToFirst()`
- `moveToNext()`
- `getCount()`
- `getString(index)`
- `getInt(index)`
- `getDouble(index)`
- `getColumnIndexOrThrow(name)`

## 5. 唯一键策略

| 需求 | 设计 |
|---|---|
| 每天一条记录 | `date TEXT PRIMARY KEY` |
| 每天每个用户一条 | `PRIMARY KEY(user_id, date)` |
| 每天多条记录 | `_id INTEGER PRIMARY KEY AUTOINCREMENT` |
| 每个学生每门课每次考试一条 | 组合 UNIQUE(student_id, course_id, exam_id) |

冲突策略：
- REPLACE：冲突时替换。
- IGNORE：冲突时忽略新记录。
- ABORT：冲突时终止操作。

## 6. 日期处理

统一 `yyyy-MM-dd`：
```java
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
String today = sdf.format(new Date());
```

固定宽度 ISO 日期可按字符串升序排序。不要混用不同格式。最近 N 天要同时有起始和结束条件，避免未来日期进入结果：
```sql
WHERE record_date >= ? AND record_date <= ?
```

## 7. 数据库升级

`DATABASE_VERSION` 从 1 变 2 时调用 `onUpgrade()`。如果加列：
```sql
ALTER TABLE records ADD COLUMN note TEXT;
```
不要随意 `DROP TABLE`，否则历史数据丢失。
