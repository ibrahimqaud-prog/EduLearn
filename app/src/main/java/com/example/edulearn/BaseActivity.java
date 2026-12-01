package com.example.edulearn;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/** Every screen extends this so the saved language is applied automatically on launch. */
public abstract class BaseActivity extends AppCompatActivity {
    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.wrap(newBase));
    }
}
