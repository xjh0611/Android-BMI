package com.example.myapplication.storage;

import android.content.Context;
import android.content.SharedPreferences;

public class UserPreferencesRepository {

    private static final String PREFS_NAME = "bmi_user_profile";
    private static final String KEY_AGE = "age";
    private static final String KEY_GENDER = "gender";
    private static final String KEY_HEIGHT = "height_cm";

    private final SharedPreferences preferences;

    public static class UserProfile {
        public final int age;
        public final String gender;
        public final float heightCm;

        public UserProfile(int age, String gender, float heightCm) {
            this.age = age;
            this.gender = gender;
            this.heightCm = heightCm;
        }
    }

    public UserPreferencesRepository(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void saveProfile(int age, String gender, float heightCm) {
        preferences.edit()
                .putInt(KEY_AGE, age)
                .putString(KEY_GENDER, gender)
                .putFloat(KEY_HEIGHT, heightCm)
                .apply();
    }

    public UserProfile loadProfile() {
        if (!preferences.contains(KEY_AGE)
                || !preferences.contains(KEY_GENDER)
                || !preferences.contains(KEY_HEIGHT)) {
            return null;
        }

        return new UserProfile(
                preferences.getInt(KEY_AGE, 0),
                preferences.getString(KEY_GENDER, "Male"),
                preferences.getFloat(KEY_HEIGHT, 0f)
        );
    }
}
