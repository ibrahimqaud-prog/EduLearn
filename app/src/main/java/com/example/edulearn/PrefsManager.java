package com.example.edulearn;

import android.content.Context;
import android.content.SharedPreferences;

/** Single place that reads/writes the user's saved settings using SharedPreferences. */
public class PrefsManager {
    private static final String FILE = "user_prefs";
    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_TEXT_SIZE = "text_size";

    public static final String SIZE_SMALL = "small";
    public static final String SIZE_MEDIUM = "medium";
    public static final String SIZE_LARGE = "large";

    private final SharedPreferences prefs;

    public PrefsManager(Context context) {
        prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public void save(String language, String textSize) {
        prefs.edit()
                .putString(KEY_LANGUAGE, language)
                .putString(KEY_TEXT_SIZE, textSize)
                .apply();
    }

    public String getLanguage() {
        return prefs.getString(KEY_LANGUAGE, "en");          // default: English
    }

    public String getTextSize() {
        return prefs.getString(KEY_TEXT_SIZE, SIZE_MEDIUM);  // default: Medium
    }

    /** Body text size in sp for the saved choice. */
    public float getBodySp() {
        switch (getTextSize()) {
            case SIZE_SMALL: return 14f;
            case SIZE_LARGE: return 24f;
            default:         return 18f;
        }
    }
}
