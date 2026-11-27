# 14｜SharedPreferences：保存少量用户偏好

## 1. 题目关键词

“Remember last input / auto-fill / remember username / save settings / keep language”。

SharedPreferences 适合保存简单 key-value，不适合大量记录。

## 2. API 速查

```java
SharedPreferences prefs =
        getSharedPreferences("user_profile", MODE_PRIVATE);

// 保存
prefs.edit()
        .putInt("age", 21)
        .putString("gender", "Male")
        .putFloat("height", 175f)
        .apply();

// 读取
int age = prefs.getInt("age", 0);
String gender = prefs.getString("gender", "Male");
float height = prefs.getFloat("height", 0f);

// 删除一个 key
prefs.edit().remove("age").apply();

// 清空整个文件
prefs.edit().clear().apply();
```

`apply()`：立即更新内存，异步写磁盘，常用。  
`commit()`：同步写磁盘并返回 boolean，可能阻塞主线程。

## 3. 完整 Repository 模板

模板文件：
`templates/04_storage/UserPreferencesRepository.java`

目标路径：
`app/src/main/java/<package>/storage/UserPreferencesRepository.java`

这个类定义 `UserProfile`，并提供：
- `saveProfile(age, gender, heightCm)`
- `loadProfile()`

## 4. Activity 如何使用

在 `onCreate()`，先 `findViewById`，再读取：
```java
UserPreferencesRepository repo =
        new UserPreferencesRepository(this);

UserPreferencesRepository.UserProfile profile = repo.loadProfile();

if (profile != null) {
    ageET.setText(String.valueOf(profile.age));
    heightET.setText(String.valueOf(profile.heightCm));

    int position = "Female".equals(profile.gender) ? 1 : 0;
    genderSpinner.setSelection(position);
}
```

用户输入校验成功后保存：
```java
repo.saveProfile(age, gender, (float) heightCm);
```

## 5. 考试必须考虑的细节

- 先验证数据，再保存；不要把空输入覆盖掉已有有效值。
- Spinner 保存稳定内部值（Male / Female），不要保存翻译后的“男 / 女”。
- `putFloat()` 对应 `getFloat()`；`putInt()` 对应 `getInt()`。
- 不要把 BMI 历史记录放进 SharedPreferences；历史数据用 SQLite。
- 如果题目要求“用户注销后清除数据”，再调用 remove / clear。
