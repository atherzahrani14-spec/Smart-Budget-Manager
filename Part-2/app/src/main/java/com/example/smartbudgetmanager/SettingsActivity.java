
package com.example.smartbudgetmanager;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends AppCompatActivity {

    private Spinner spLanguage, spCurrency;
    private Switch swNotifications, swDarkMode;
    private Button btnAbout, btnSaveSettings;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("AppSettings", MODE_PRIVATE);

        // Load saved Dark Mode
        boolean darkMode = preferences.getBoolean("darkMode", false);

        AppCompatDelegate.setDefaultNightMode(
                darkMode
                        ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO
        );

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);

        // Handle screen insets and preserve screen spacing
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (view, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    float density = getResources()
                            .getDisplayMetrics().density;

                    view.setPadding(
                            systemBars.left + (int) (20 * density),
                            systemBars.top + (int) (12 * density),
                            systemBars.right + (int) (20 * density),
                            systemBars.bottom + (int) (20 * density)
                    );

                    return insets;
                }
        );

        // Connect XML components
        spLanguage = findViewById(R.id.spLanguage);
        spCurrency = findViewById(R.id.spCurrency);

        swNotifications = findViewById(R.id.swNotifications);
        swDarkMode = findViewById(R.id.swDarkMode);

        btnAbout = findViewById(R.id.btnAbout);
        btnSaveSettings = findViewById(R.id.btnSaveSettings);

        // Load saved settings
        int savedLanguage = preferences.getInt("language", 0);
        int savedCurrency = preferences.getInt("currency", 0);

        if (savedLanguage >= 0 &&
                savedLanguage < spLanguage.getCount()) {
            spLanguage.setSelection(savedLanguage);
        }

        if (savedCurrency >= 0 &&
                savedCurrency < spCurrency.getCount()) {
            spCurrency.setSelection(savedCurrency);
        }

        swNotifications.setChecked(
                preferences.getBoolean("notifications", true)
        );

        swDarkMode.setChecked(darkMode);

        // Save Settings Button
        btnSaveSettings.setOnClickListener(view -> {

            int language = spLanguage.getSelectedItemPosition();
            int currency = spCurrency.getSelectedItemPosition();

            boolean notifications = swNotifications.isChecked();
            boolean dark = swDarkMode.isChecked();

            // Save all settings
            preferences.edit()
                    .putInt("language", language)
                    .putInt("currency", currency)
                    .putBoolean("notifications", notifications)
                    .putBoolean("darkMode", dark)
                    .apply();

            // Apply Dark Mode
            AppCompatDelegate.setDefaultNightMode(
                    dark
                            ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO
            );

            // Apply Application Language
            String languageTag = (language == 1) ? "ar" : "en";

            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(languageTag)
            );

            // Show confirmation
            Toast.makeText(
                    this,
                    R.string.settings_saved,
                    Toast.LENGTH_SHORT
            ).show();
        });

        // About App Button
        btnAbout.setOnClickListener(view -> {

            new AlertDialog.Builder(this)
                    .setTitle(R.string.about)
                    .setMessage(R.string.about_message)
                    .setPositiveButton(R.string.ok, null)
                    .show();
        });
    }
}
