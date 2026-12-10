
package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class SalaryDistributionActivity extends AppCompatActivity {

    EditText etFood, etTransportation, etBills;
    EditText etEducation, etHealth, etEntertainment, etSavings;

    RadioGroup rgMethod;
    Button btnSaveDistribution;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_salary_distribution);
        String monthlyIncome = getSharedPreferences("AppSettings", MODE_PRIVATE)
                .getString("monthlyIncome", "0");

        android.widget.TextView tvMonthlyIncome = findViewById(R.id.tvMonthlyIncome);
        tvMonthlyIncome.setText(monthlyIncome);
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        // Connect XML elements with Java
        etFood = findViewById(R.id.etFood);
        etTransportation = findViewById(R.id.etTransportation);
        etBills = findViewById(R.id.etBills);
        etEducation = findViewById(R.id.etEducation);
        etHealth = findViewById(R.id.etHealth);
        etEntertainment = findViewById(R.id.etEntertainment);
        etSavings = findViewById(R.id.etSavings);

        rgMethod = findViewById(R.id.rgMethod);
        btnSaveDistribution = findViewById(R.id.btnSaveDistribution);

        // Save Distribution Button
        btnSaveDistribution.setOnClickListener(v -> {

            int selectedMethod = rgMethod.getCheckedRadioButtonId();

            if (selectedMethod == -1) {
                Toast.makeText(
                        SalaryDistributionActivity.this,
                        getString(R.string.select_distribution_method_message),
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            EditText[] fields = {
                    etFood,
                    etTransportation,
                    etBills,
                    etEducation,
                    etHealth,
                    etEntertainment,
                    etSavings
            };

            double total = 0;
            boolean hasValue = false;

            for (EditText field : fields) {

                String value = field.getText().toString().trim();

                if (!value.isEmpty()) {

                    hasValue = true;

                    double amount;

                    try {
                        amount = Double.parseDouble(value);

                    } catch (NumberFormatException e) {

                        field.setError(
                                getString(R.string.enter_valid_number));
                        field.requestFocus();
                        return;
                    }

                    if (amount < 0) {

                        field.setError(
                                getString(R.string.enter_positive_value));
                        field.requestFocus();
                        return;
                    }

                    total += amount;
                }
            }

            if (!hasValue) {

                Toast.makeText(
                        SalaryDistributionActivity.this,
                        getString(R.string.enter_at_least_one_value),
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            String totalText = String.format(
                    Locale.getDefault(), "%.2f", total);


            if (selectedMethod == R.id.rbPercentage) {

                if (total > 100) {
                    Toast.makeText(
                            SalaryDistributionActivity.this,
                            getString(R.string.total_percentage_exceeded),
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                Toast.makeText(
                        SalaryDistributionActivity.this,
                        getString(
                                R.string.percentage_distribution_saved,
                                totalText),
                        Toast.LENGTH_LONG
                ).show();

            } else {

                double savedIncome = Double.parseDouble(
                        getSharedPreferences("AppSettings", MODE_PRIVATE)
                                .getString("monthlyIncome", "0")
                );

                if (total > savedIncome) {
                    Toast.makeText(
                            SalaryDistributionActivity.this,
                            "Total amount cannot exceed monthly income",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                Toast.makeText(
                        SalaryDistributionActivity.this,
                        getString(
                                R.string.fixed_distribution_saved,
                                totalText),
                        Toast.LENGTH_LONG
                ).show();
            }
            String[] budgetKeys = {
                    "budget_food",
                    "budget_transportation",
                    "budget_bills",
                    "budget_education",
                    "budget_health",
                    "budget_entertainment",
                    "budget_savings"
            };

            double income = Double.parseDouble(
                    getSharedPreferences("AppSettings", MODE_PRIVATE)
                            .getString("monthlyIncome", "0")
            );

            android.content.SharedPreferences.Editor editor =
                    getSharedPreferences("AppSettings", MODE_PRIVATE).edit();

            for (int i = 0; i < fields.length; i++) {

                String value = fields[i].getText().toString().trim();
                double amount = value.isEmpty() ? 0 : Double.parseDouble(value);

                if (selectedMethod == R.id.rbPercentage) {
                    amount = income * amount / 100;
                }

                editor.putFloat(budgetKeys[i], (float) amount);
            }

            editor.apply();   });
    }
}


