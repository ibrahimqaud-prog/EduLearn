package com.example.edulearn;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

public class SettingsActivity extends BaseActivity {
    // Language codes, in the same order as the spinner entries
    private static final String[] CODES = {"en", "ar", "fr"};
    private static final String[] NAMES = {"English", "العربية", "Français"};

    private PrefsManager prefs;
    private Spinner spLanguage;
    private RadioGroup rgSize;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        setTitle(R.string.settings);

        prefs = new PrefsManager(this);
        spLanguage = findViewById(R.id.spLanguage);
        rgSize = findViewById(R.id.rgSize);
        Button btnSave = findViewById(R.id.btnSave);

        spLanguage.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, NAMES));

        // Show the currently saved values
        String lang = prefs.getLanguage();
        for (int i = 0; i < CODES.length; i++) if (CODES[i].equals(lang)) spLanguage.setSelection(i);

        switch (prefs.getTextSize()) {
            case PrefsManager.SIZE_SMALL: rgSize.check(R.id.rbSmall); break;
            case PrefsManager.SIZE_LARGE: rgSize.check(R.id.rbLarge); break;
            default:                      rgSize.check(R.id.rbMedium);
        }

        btnSave.setOnClickListener(v -> {
            String size = PrefsManager.SIZE_MEDIUM;
            int id = rgSize.getCheckedRadioButtonId();
            if (id == R.id.rbSmall) size = PrefsManager.SIZE_SMALL;
            else if (id == R.id.rbLarge) size = PrefsManager.SIZE_LARGE;

            prefs.save(CODES[spLanguage.getSelectedItemPosition()], size);
            Toast.makeText(this, R.string.saved, Toast.LENGTH_SHORT).show();
            finish(); // MainActivity.onResume picks up the new settings
        });
    }
}
