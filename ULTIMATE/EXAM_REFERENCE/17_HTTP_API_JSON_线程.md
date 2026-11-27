# 17｜HTTP API、JSON、网络线程：A4 + 离线考试

## 1. 先判断是否真的允许联网

如果考试明确纯离线：
- 不要依赖真实 API。
- 可实现 `Repository` 接口和 `MockRepository`，用本地数据模拟响应。
- 保留 Loading / Success / Error UI 状态。
- 不要声称请求了真实服务器。

## 2. INTERNET 权限

放在 `AndroidManifest.xml` 的 `<manifest>` 内、`<application>` 外：

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

INTERNET 是普通权限，不需要运行时弹窗申请。

## 3. HTTP 请求流程

1. ViewModel 收到点击。
2. State 改为 Loading。
3. Repository 在 ExecutorService 后台线程发 HTTPS 请求。
4. 设置 connect/read timeout。
5. 写 JSON 请求体。
6. 读取 HTTP status code。
7. 2xx 读取 inputStream；错误状态读取 errorStream。
8. 解析 JSONObject / JSONArray。
9. 回到主线程更新 LiveData。
10. Activity 根据状态更新 UI。

## 4. JSON 构造

```java
JSONObject body = new JSONObject();
body.put("name", "Junya");
body.put("age", 21);

JSONArray items = new JSONArray();
items.put(new JSONObject().put("id", 1).put("value", 22.2));
body.put("items", items);
```

## 5. JSON 解析

```java
JSONObject root = new JSONObject(responseText);
String status = root.getString("status");
JSONArray data = root.getJSONArray("data");
JSONObject first = data.getJSONObject(0);
double value = first.getDouble("value");
```

## 6. HTTP 状态码

| 状态 | 典型含义 |
|---|---|
| 200 | 成功 |
| 400 | 参数 / JSON 错误 |
| 401 | Key 无效或缺失 |
| 403 | 权限、地域或模型授权 |
| 404 | URL / endpoint 错误 |
| 429 | 额度 / 速率限制 |
| 500 | 服务端错误 |

## 7. 网络请求不能放主线程

否则可能出现 `NetworkOnMainThreadException` 或卡住 UI。使用 ExecutorService / Thread。

## 8. API Key 安全

不要把真实 API Key 写入 Java、strings.xml、BuildConfig 或 APK。客户端 APK 可反编译。正式应用用后端代理保管密钥。考试纯离线时使用 Mock。

## 9. A4 代码模板

- `templates/05_ai/AiRepository.java`
- `templates/05_ai/BmiViewModel_A4_A5.java`

注意这些是课程 A4/A5 代码参考；考试若离线，使用 Mock Repository，而不是实际请求外网。
