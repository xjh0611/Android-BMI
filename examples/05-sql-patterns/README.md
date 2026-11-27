# 05 SQL模式：每个用户每天保留最后一个值

此目录是一个可独立复制的完整数据库帮助类，不是单独Android应用。

打开 [UserDailyDb.java](UserDailyDb.java)，复制到当前项目：

app/src/main/java/com/example/myapplication/storage/UserDailyDb.java

包名不同则同步修改第一行package。该类不依赖其他本包模型；Point定义在类内。它适用于本包minSdk24配置。

## 接口

- new UserDailyDb(applicationContext)：创建帮助对象。
- saveLatest(userId, yyyyMMdd, value)：同一个用户+同一天更新，其他组合插入。
- queryMonth(userId, yyyyMM)：查询单一用户的自然月，按日期升序。
- deleteDay(userId, yyyyMMdd)：只删除指定用户指定日期。
- close()：在所有已接受任务完成后关闭。

数据库读写从Executor或ViewModel的后台队列调用，回到主线程后更新界面。它和增强BMI原有的BmiHistoryDbHelper不是同名同接口替换品；要接入现有BMI，按[SQL与状态配方](../../guides/13-sql-and-state-recipes.md)修改Repository和记录模型的映射。

数值允许有限负数，便于温度示例；如果做BMI或体重，应在模型层另加>0校验。用户名是本地分组，不是认证。日期采用固定格式的本地日历日；跨时区需求应另行定义日期归属。
