
package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvCurrentBalance;
    private TextView tvTotalIncome;
    private TextView tvTotalExpenses;
    private TextView tvRemainingBudget;

    private TextView tvRecentExpenses;
    private TextView tvSavingsGoals;
    private TextView tvAlerts;

    private TextView tvBudgetPercentage;

    private TextView tvFoodValue;
    private TextView tvTransportValue;
    private TextView tvBillsValue;
    private TextView tvEducationValue;
    private TextView tvHealthValue;
    private TextView tvEntertainmentValue;
    private TextView tvSavingsValue;

    private ProgressBar progressBudget;

    private DonutChartView budgetDonut;
    private DonutChartView categoryDonut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        connectViews();
        displayDashboard();
    }

    private void connectViews() {

        tvCurrentBalance = findViewById(R.id.tvCurrentBalance);
        tvTotalIncome = findViewById(R.id.tvTotalIncome);
        tvTotalExpenses = findViewById(R.id.tvTotalExpenses);
        tvRemainingBudget = findViewById(R.id.tvRemainingBudget);

        tvRecentExpenses = findViewById(R.id.tvRecentExpenses);
        tvSavingsGoals = findViewById(R.id.tvSavingsGoals);
        tvAlerts = findViewById(R.id.tvAlerts);

        tvBudgetPercentage = findViewById(R.id.tvBudgetPercentage);

        tvFoodValue = findViewById(R.id.tvFoodValue);
        tvTransportValue = findViewById(R.id.tvTransportValue);
        tvBillsValue = findViewById(R.id.tvBillsValue);
        tvEducationValue = findViewById(R.id.tvEducationValue);
        tvHealthValue = findViewById(R.id.tvHealthValue);
        tvEntertainmentValue = findViewById(R.id.tvEntertainmentValue);
        tvSavingsValue = findViewById(R.id.tvSavingsValue);

        progressBudget = findViewById(R.id.progressBudget);

        budgetDonut = findViewById(R.id.budgetDonut);
        categoryDonut = findViewById(R.id.categoryDonut);
    }

    private void displayDashboard() {

        // Temporary sample data
        double income = 10000.0;
        double expenses = 0.0;

        double remaining = income - expenses;

        // Category sample data
        float food = 0f;
        float transportation = 0f;
        float bills = 0f;
        float education = 0f;
        float health = 0f;
        float entertainment = 0f;
        float savings = 0f;

        // Format financial values
        String incomeText = formatMoney(income);
        String expensesText = formatMoney(expenses);
        String remainingText = formatMoney(remaining);

        // Financial summary
        tvCurrentBalance.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        remainingText
                )
        );

        tvTotalIncome.setText(
                getString(
                        R.string.dashboard_total_income_value,
                        incomeText
                )
        );

        tvTotalExpenses.setText(
                getString(
                        R.string.dashboard_total_expenses_value,
                        expensesText
                )
        );

        tvRemainingBudget.setText(
                getString(
                        R.string.dashboard_remaining_budget_value,
                        remainingText
                )
        );

        // Calculate spending percentage
        int percentage = 0;

        if (income > 0) {
            percentage = (int) ((expenses / income) * 100);
        }

        percentage = Math.max(0, Math.min(100, percentage));

        tvBudgetPercentage.setText(
                getString(
                        R.string.dashboard_spent_percentage,
                        percentage
                )
        );

        progressBudget.setMax(100);
        progressBudget.setProgress(percentage);

        // Donut chart colors
        int purple = ContextCompat.getColor(this, R.color.colorPrimary);
        int blue = ContextCompat.getColor(this, R.color.chartBlue);
        int orange = ContextCompat.getColor(this, R.color.chartOrange);
        int green = ContextCompat.getColor(this, R.color.chartGreen);
        int pink = ContextCompat.getColor(this, R.color.chartPink);
        int teal = ContextCompat.getColor(this, R.color.chartTeal);
        int gray = ContextCompat.getColor(this, R.color.colorSurfaceVariant);

        int textColor = ContextCompat.getColor(this, R.color.colorOnSurface);

        // Budget spending donut
        budgetDonut.setChartData(
                new float[]{
                        (float) Math.max(0, expenses),
                        (float) Math.max(0, remaining)
                },
                new int[]{
                        orange,
                        purple
                },
                getString(R.string.dashboard_spent),
                percentage + "%",
                gray,
                textColor
        );

        // Category distribution donut
        categoryDonut.setChartData(
                new float[]{
                        food,
                        transportation,
                        bills,
                        education,
                        health,
                        entertainment,
                        savings
                },
                new int[]{
                        purple,
                        blue,
                        orange,
                        green,
                        pink,
                        teal,
                        gray
                },
                getString(R.string.dashboard_categories),
                formatMoney(expenses),
                gray,
                textColor
        );

        // Category values
        tvFoodValue.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        formatMoney(food)
                )
        );

        tvTransportValue.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        formatMoney(transportation)
                )
        );

        tvBillsValue.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        formatMoney(bills)
                )
        );

        tvEducationValue.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        formatMoney(education)
                )
        );

        tvHealthValue.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        formatMoney(health)
                )
        );

        tvEntertainmentValue.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        formatMoney(entertainment)
                )
        );

        tvSavingsValue.setText(
                getString(
                        R.string.dashboard_current_balance_value,
                        formatMoney(savings)
                )
        );

        // Empty sections
        tvRecentExpenses.setText(R.string.dashboard_no_expenses);

        tvSavingsGoals.setText(R.string.dashboard_no_savings_goals);

        tvAlerts.setText(R.string.dashboard_no_alerts);
    }

    private String formatMoney(double amount) {

        return String.format(
                Locale.US,
                "%,.2f",
                amount
        );
    }
}
