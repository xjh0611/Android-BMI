# 08｜XML 布局与常用控件

## 1. XML 基本规则

- 一个 XML 文件只有一个根元素。
- 开始标签必须闭合。
- 属性值加双引号。
- `&`、`<` 等特殊字符要转义。
- resource 文件名只用小写字母、数字、下划线。
- 每个 View ID 唯一。

## 2. 宽高

- `match_parent`：占满父容器可用空间。
- `wrap_content`：按内容大小。
- `0dp + layout_weight`：LinearLayout 中按权重分配。

## 3. 常见布局

| 布局 | 用途 |
|---|---|
| LinearLayout | 水平 / 垂直排列 |
| ScrollView | 竖向滚动，只能有一个直接子 ViewGroup |
| FrameLayout | 子 View 可叠放、Fragment 容器 |
| TableLayout | 表格 |
| RelativeLayout | 相对定位 |
| ConstraintLayout | 约束定位、减少嵌套 |

课程 L03 还介绍 ListView / RecyclerView。简单列表可用 ListView；大量复杂列表才考虑 RecyclerView。

## 4. 常见控件

| XML | Java |
|---|---|
| TextView | TextView |
| EditText | EditText |
| Button | Button |
| ImageView | ImageView |
| Spinner | Spinner |
| CheckBox | CheckBox |
| RadioGroup / RadioButton | RadioGroup / RadioButton |
| Switch | Switch |
| ListView | ListView |

## 5. 输入类型

```xml
android:inputType="number"
android:inputType="numberDecimal"
android:inputType="text"
android:inputType="textPassword"
```

## 6. Spinner

```xml
<Spinner
    android:id="@+id/genderSpinner"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:entries="@array/gender_options" />
```

```java
String gender = genderSpinner.getSelectedItemPosition() == 0
        ? "Male" : "Female";
```

## 7. RadioGroup / CheckBox

```java
int checkedId = radioGroup.getCheckedRadioButtonId();
if (checkedId == -1) return;
RadioButton selected = findViewById(checkedId);
String value = selected.getText().toString();
```

```java
if (checkBox.isChecked()) {
    // checked
}
```

## 8. ListView

```java
String[] names = {"A", "B", "C"};
ArrayAdapter<String> adapter = new ArrayAdapter<>(
        this, android.R.layout.simple_list_item_1, names);
listView.setAdapter(adapter);
```

## 9. dp / sp

- dp：布局尺寸、边距。
- sp：字体大小。
