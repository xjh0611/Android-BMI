# 09｜输入校验、Toast、AlertDialog

## 1. 标准输入校验顺序

读取 → trim → 空值检查 → parse → 范围检查 → 计算 / 保存 / 跳转。

```java
String ageText = ageET.getText().toString().trim();
String heightText = heightET.getText().toString().trim();
String weightText = weightET.getText().toString().trim();

if (ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty()) {
    Toast.makeText(this, R.string.bmi_warning, Toast.LENGTH_LONG).show();
    return;
}

int age;
double height;
double weight;
try {
    age = Integer.parseInt(ageText);
    height = Double.parseDouble(heightText);
    weight = Double.parseDouble(weightText);
} catch (NumberFormatException e) {
    Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_LONG).show();
    return;
}

if (age < 1 || age > 120 || !Double.isFinite(height)
        || !Double.isFinite(weight) || height <= 0 || weight <= 0) {
    Toast.makeText(this, "Input out of range.", Toast.LENGTH_LONG).show();
    return;
}
```

## 2. Toast

```java
Toast.makeText(this, "Saved successfully", Toast.LENGTH_SHORT).show();
```

## 3. AlertDialog

```java
new AlertDialog.Builder(this)
        .setTitle("Confirm")
        .setMessage("Delete this record?")
        .setNegativeButton("Cancel", null)
        .setPositiveButton("Delete", (dialog, which) -> {
            // delete
        })
        .show();
```

## 4. EditText 错误提示

```java
ageET.setError("Age is required");
ageET.requestFocus();
```

## 5. 不要只检查空字符串

`Double.parseDouble("NaN")` 得到 NaN，不一定抛异常，因此还要检查 `Double.isFinite(value)`。
