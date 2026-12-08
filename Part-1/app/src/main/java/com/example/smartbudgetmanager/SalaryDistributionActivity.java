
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

                Toast.makeText(
                        SalaryDistributionActivity.this,
                        getString(
                                R.string.fixed_distribution_saved,
                                totalText),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}
