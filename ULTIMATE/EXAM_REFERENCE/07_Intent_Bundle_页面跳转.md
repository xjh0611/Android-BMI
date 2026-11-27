# 07｜Intent、Bundle 与页面跳转

## 1. 显式 Intent

```java
Intent intent = new Intent(MainActivity.this, ReportActivity.class);
intent.putExtra("age", age);
intent.putExtra("gender", gender);
intent.putExtra("height", height);
intent.putExtra("weight", weight);
startActivity(intent);
```

## 2. 接收数据

```java
Bundle data = getIntent().getExtras();
if (data == null) {
    finish();
    return;
}
String ageText = data.getString("age", "");
String gender = data.getString("gender", "Male");
```

## 3. 常见类型

| 写入 | 读取 |
|---|---|
| putString | getString |
| putInt | getInt |
| putDouble | getDouble |
| putBoolean | getBoolean |
| putFloat | getFloat |

写入和读取类型必须一致，key 名必须一致。

## 4. 隐式 Intent：分享

```java
Intent share = new Intent(Intent.ACTION_SEND);
share.setType("text/plain");
share.putExtra(Intent.EXTRA_TEXT, "BMI = 22.20");
startActivity(Intent.createChooser(share, null));
```

## 5. Manifest 注册

```xml
<activity android:name=".ReportActivity" android:exported="false" />
```

Launcher Activity：
```xml
<activity android:name=".MainActivity" android:exported="true">
    <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent-filter>
</activity>
```

## 6. 常见错误

- ActivityNotFoundException：目标 Activity 未注册 / 类名错误。
- 收到 null：Bundle 为空、key 不一致、putExtra 漏写。
- NumberFormatException：空字符串或非数字，parse 前先验证。
