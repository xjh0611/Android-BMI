# 18｜Canvas 折线图：从数据到屏幕坐标

## 1. 题目关键词

Trend / line chart / history graph / daily values / score changes。

## 2. 核心对象

- `Canvas`：画布。
- `Paint`：颜色、线宽、字体、填充。
- `Path`：连接多个点。
- `onDraw(Canvas)`：自定义 View 绘制入口。
- `invalidate()`：请求重绘。

## 3. 绘制步骤

1. 预留 left/right/top/bottom 边距。
2. 计算数据 min / max。
3. 把值映射到 Y。
4. 把日期映射到 X。
5. 画网格、坐标文字。
6. Path 连接点。
7. 画点和标签。
8. 数据更新后 invalidate。

## 4. Y 坐标映射

Canvas Y 轴向下：
```java
float y = bottom
        - (float) ((value - minValue) / (maxValue - minValue))
        * (bottom - top);
```

## 5. X 坐标两种方式

等距（按记录索引）：
```java
float x = left + (right - left) * index / (count - 1f);
```

真实日期间隔：
```java
float x = left + (right - left)
        * (dateMillis - minTime) / (float) (maxTime - minTime);
```

如果题目要求准确时间间隔，用真实日期映射。若只表示记录顺序，可等距。

## 6. 边界条件

- 数据为空：显示 Empty State。
- 只有一个点：放在图表中间。
- max == min：人为扩大 Y 范围，防止除以 0。
- 数据未按日期排序：先排序。
- 文字越界：调整边距或减少标签。
- 图表数据应该来自 Repository / SQLite，不要在 Canvas 里硬编码业务数据。

完整 A5 文件：`templates/04_storage/BmiTrendChartView.java`。
