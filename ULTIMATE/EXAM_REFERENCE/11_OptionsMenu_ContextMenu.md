# 11｜Options Menu 与 Context Menu

## 1. Options Menu：右上角三个点

XML：`res/menu/options_menu.xml`。

```java
@Override
public boolean onCreateOptionsMenu(Menu menu) {
    getMenuInflater().inflate(R.menu.options_menu, menu);
    return true;
}

@Override
public boolean onOptionsItemSelected(@NonNull MenuItem item) {
    int id = item.getItemId();
    if (id == R.id.menu_english) {
        changeLanguage("en");
        return true;
    }
    if (id == R.id.menu_chinese) {
        changeLanguage("zh");
        return true;
    }
    if (id == R.id.menu_about) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.menu_about)
                .setMessage(R.string.about_message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
        return true;
    }
    return super.onOptionsItemSelected(item);
}
```

## 2. Context Menu：长按某个 View

注册：
```java
registerForContextMenu(bmiResultView);
bmiResultView.setLongClickable(true);
```

创建：
```java
@Override
public void onCreateContextMenu(ContextMenu menu, View v,
                                ContextMenu.ContextMenuInfo info) {
    super.onCreateContextMenu(menu, v, info);
    if (v.getId() == R.id.report_result) {
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }
}
```

处理：
```java
@Override
public boolean onContextItemSelected(@NonNull MenuItem item) {
    if (item.getItemId() == R.id.context_copy) {
        copyText();
        return true;
    }
    if (item.getItemId() == R.id.context_share) {
        shareText();
        return true;
    }
    return super.onContextItemSelected(item);
}
```

## 3. 复制

```java
ClipboardManager clipboard =
        (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
ClipData clip = ClipData.newPlainText("BMI", bmiResultView.getText());
clipboard.setPrimaryClip(clip);
Toast.makeText(this, R.string.copy_success, Toast.LENGTH_SHORT).show();
```

## 4. 分享

```java
Intent share = new Intent(Intent.ACTION_SEND);
share.setType("text/plain");
share.putExtra(Intent.EXTRA_TEXT, bmiResultView.getText().toString());
startActivity(Intent.createChooser(share, null));
```

## 5. 文件路径

- `res/menu/options_menu.xml`
- `res/menu/context_menu.xml`
- 事件处理写在对应 Activity。
