package com.example.edulearn;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends BaseActivity {
    private PrefsManager prefs;
    private String languageAtCreate;
    private TextView[] titles, bodies;
    private TextView tvHeader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = new PrefsManager(this);
        languageAtCreate = prefs.getLanguage();

        tvHeader = findViewById(R.id.tvHeader);
        titles = new TextView[]{findViewById(R.id.tvTitle1), findViewById(R.id.tvTitle2), findViewById(R.id.tvTitle3)};
        bodies = new TextView[]{findViewById(R.id.tvBody1), findViewById(R.id.tvBody2), findViewById(R.id.tvBody3)};

        Button btn = findViewById(R.id.btnSettings);
        btn.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));

        applyTextSize();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Language changed in Settings -> rebuild this screen with the new locale.
        if (!languageAtCreate.equals(prefs.getLanguage())) {
            recreate();
            return;
        }
        applyTextSize();
    }

    private void applyTextSize() {
        float body = prefs.getBodySp();
        tvHeader.setTextSize(body + 8);
        for (TextView t : titles) t.setTextSize(body + 4);
        for (TextView t : bodies) t.setTextSize(body);
    }
}
