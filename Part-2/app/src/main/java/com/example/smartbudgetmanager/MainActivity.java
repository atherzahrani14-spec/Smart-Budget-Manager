package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.appbar.MaterialToolbar;
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Handle screen insets
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        // Create Budget
        findViewById(R.id.btnCreateBudget).setOnClickListener(v -> {
            openScreen(BudgetCreationActivity.class);
        });

        // Salary Distribution
        findViewById(R.id.btnSalary).setOnClickListener(v -> {
            openScreen(SalaryDistributionActivity.class);
        });

        // Add Expense
        findViewById(R.id.btnExpense).setOnClickListener(v -> {
            openScreen(ExpenseActivity.class);
        });

        // Dashboard
        findViewById(R.id.btnDashboard).setOnClickListener(v -> {
            openScreen(DashboardActivity.class);
        });

        // Settings
        findViewById(R.id.btnSettings).setOnClickListener(v -> {
            openScreen(SettingsActivity.class);
        });
    }

    // Open another activity
    private void openScreen(Class<?> activityClass) {

        Intent intent = new Intent(MainActivity.this, activityClass);
        startActivity(intent);}
        @Override
        public boolean onCreateOptionsMenu(Menu menu) {
            getMenuInflater().inflate(R.menu.main_menu, menu);
            return true;
        }

        @Override
        public boolean onOptionsItemSelected(MenuItem item) {

            int id = item.getItemId();

            if (id == R.id.menu_settings) {
                openScreen(SettingsActivity.class);
                return true;

            } else if (id == R.id.menu_about) {
                Toast.makeText(this, "About Smart Budget", Toast.LENGTH_SHORT).show();
                return true;

            } else if (id == R.id.menu_reports) {
                Toast.makeText(this, "Reports", Toast.LENGTH_SHORT).show();
                return true;

            } else if (id == R.id.menu_notifications) {
                Toast.makeText(this, "Notifications", Toast.LENGTH_SHORT).show();
                return true;

            } else if (id == R.id.menu_login) {
                openScreen(LoginActivity.class);
                return true;

            } else if (id == R.id.menu_dark_mode) {
                boolean isNight =
                        (getResources().getConfiguration().uiMode
                                & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                                == android.content.res.Configuration.UI_MODE_NIGHT_YES;

                AppCompatDelegate.setDefaultNightMode(
                        isNight
                                ? AppCompatDelegate.MODE_NIGHT_NO
                                : AppCompatDelegate.MODE_NIGHT_YES
                );
                return true;
            }

            return super.onOptionsItemSelected(item);
        }  }


