package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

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
        startActivity(intent);
    }
}
