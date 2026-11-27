package com.example.myapplication;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import java.util.Locale;

public final class LocaleHelper {
    private static final String PREFS = "bmi_settings";
    private static final String KEY_LANGUAGE = "language";

    private LocaleHelper() {}

    public static String getLanguage(Context context) {
        String fallback = Locale.getDefault().getLanguage().equals("zh") ? "zh" : "en";
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .getString(KEY_LANGUAGE, fallback);
    }

    public static void setLanguage(Context context, String language) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putString(KEY_LANGUAGE, language).apply();
    }

    public static Context wrap(Context base) {
        String language = getLanguage(base);
        Locale locale = language.equals("zh") ? Locale.SIMPLIFIED_CHINESE : Locale.ENGLISH;
        Configuration config = new Configuration(base.getResources().getConfiguration());
        config.setLocale(locale);
        return base.createConfigurationContext(config);
    }
}
