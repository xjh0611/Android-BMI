# 15｜SQLite：建表、增删改查、唯一日期、事务

## 1. 题目关键词

“Store history / records / multiple entries / query by date / update / delete / latest per day”。

本课程 A5 使用 `SQLiteOpenHelper`，不依赖 Room。

## 2. 四个核心类

- `SQLiteOpenHelper`：管理数据库创建、版本。
- `SQLiteDatabase`：执行 SQL / CRUD。
- `ContentValues`：列名到值的映射。
- `Cursor`：读取 query 结果。

## 3. 建表

```java
@Override
public void onCreate(SQLiteDatabase db) {
    db.execSQL(
        "CREATE TABLE records (" +
        "record_date TEXT PRIMARY KEY, " +
        "value REAL NOT NULL, " +
        "note TEXT)"
    );
}
```

如果每个日期只允许一条记录，日期字段可以 PRIMARY KEY。若题目要求每人每天一条，可使用组合主键 `(user_id, record_date)`。

## 4. 插入 / 同日覆盖

```java
ContentValues values = new ContentValues();
values.put("record_date", date); // yyyy-MM-dd
values.put("value", value);
values.put("note", note);

long rowId = db.insertWithOnConflict(
        "records",
        null,
        values,
        SQLiteDatabase.CONFLICT_REPLACE
);
```

- `CONFLICT_REPLACE`：冲突时替换旧行。
- `CONFLICT_IGNORE`：冲突时忽略新行。
- `CONFLICT_ABORT`：冲突时终止并报错。

如果题目要求“keep latest”，选择 REPLACE；如果题目要求“first record only”，可能用 IGNORE。

## 5. 查询

```java
String[] columns = {"record_date", "value", "note"};
String selection = "record_date >= ? AND record_date <= ?";
String[] args = {startDate, endDate};

try (Cursor cursor = db.query(
        "records",
        columns,
        selection,
        args,
        null,
        null,
        "record_date ASC")) {

    while (cursor.moveToNext()) {
        String date = cursor.getString(
                cursor.getColumnIndexOrThrow("record_date"));
        double value = cursor.getDouble(
                cursor.getColumnIndexOrThrow("value"));
        String note = cursor.getString(
                cursor.getColumnIndexOrThrow("note"));
    }
}
```

Cursor 要关闭。try-with-resources 会自动关闭。

## 6. 更新 / 删除

```java
ContentValues values = new ContentValues();
values.put("value", 88.5);

int affected = db.update(
        "records",
        values,
        "record_date = ?",
        new String[]{date}
);

int deleted = db.delete(
        "records",
        "record_date = ?",
        new String[]{date}
);
```

## 7. 日期格式

统一使用 `yyyy-MM-dd`，例如 `2026-11-21`。固定宽度 ISO 日期格式按字典序排序也等于时间顺序。不要混用 `2026-1-2` 和 `2026-01-02`。

## 8. SQLiteOpenHelper 生命周期

- `onCreate()`：数据库第一次创建。
- `onUpgrade()`：数据库版本增加时调用。
- `getWritableDatabase()`：可读写数据库。
- `getReadableDatabase()`：读取数据库（某些情况下也可能返回可写）。
- `close()`：关闭 helper 管理的连接。

升级时不要随便 DROP TABLE；会丢历史数据。按题目写 `ALTER TABLE` 或迁移。

## 9. 事务

```java
db.beginTransaction();
try {
    // 多条 insert/update
    db.setTransactionSuccessful();
} finally {
    db.endTransaction();
}
```

事务保证一组操作要么整体成功，要么不提交。

## 10. A5 完整代码在哪里

- `templates/04_storage/BmiRecord.java`
- `templates/04_storage/BmiHistoryDbHelper.java`
- `templates/04_storage/BmiHistoryRepository.java`
- `templates/04_storage/HistoryViewModel.java`

目标目录：`app/src/main/java/<package>/history/`。
