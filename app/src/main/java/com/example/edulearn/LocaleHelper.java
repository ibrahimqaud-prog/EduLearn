package com.example.edulearn;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

public class LocaleHelper {
    /** Returns a context whose resources use the saved language (also flips RTL for Arabic). */
    public static Context wrap(Context base) {
        String lang = new PrefsManager(base).getLanguage();
        Locale locale = new Locale(lang);
        Locale.setDefault(locale);
        Configuration config = new Configuration(base.getResources().getConfiguration());
        config.setLocale(locale);
        config.setLayoutDirection(locale);
        return base.createConfigurationContext(config);
    }
}
