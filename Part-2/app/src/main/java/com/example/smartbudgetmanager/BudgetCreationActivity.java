package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.widget.EditText;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
public class BudgetCreationActivity extends AppCompatActivity {

    private EditText etMonthlyIncome, etMonth;

    private CheckBox cbFood, cbTransportation, cbBills;
    private CheckBox cbEducation, cbHealth;
    private CheckBox cbEntertainment, cbSavings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_budget_creation);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        etMonthlyIncome = findViewById(R.id.etMonthlyIncome);
        etMonth = findViewById(R.id.etMonth);

        cbFood = findViewById(R.id.cbFood);
        cbTransportation = findViewById(R.id.cbTransportation);
        cbBills = findViewById(R.id.cbBills);
        cbEducation = findViewById(R.id.cbEducation);
        cbHealth = findViewById(R.id.cbHealth);
        cbEntertainment = findViewById(R.id.cbEntertainment);
        cbSavings = findViewById(R.id.cbSavings);
    }

    public void ButtonPressed(View view) {

        String income = etMonthlyIncome.getText().toString();
        String month = etMonth.getText().toString();

        if (income.isEmpty() || month.isEmpty()) {
            Toast.makeText(this,
                    "Please enter income and month",
                    Toast.LENGTH_LONG).show();
            return;
        }

        String categories = "";

        if (cbFood.isChecked()) {
            categories += cbFood.getText().toString() + ", ";
        }

        if (cbTransportation.isChecked()) {
            categories += cbTransportation.getText().toString() + ", ";
        }

        if (cbBills.isChecked()) {
            categories += cbBills.getText().toString() + ", ";
        }

        if (cbEducation.isChecked()) {
            categories += cbEducation.getText().toString() + ", ";
        }

        if (cbHealth.isChecked()) {
            categories += cbHealth.getText().toString() + ", ";
        }

        if (cbEntertainment.isChecked()) {
            categories += cbEntertainment.getText().toString() + ", ";
        }

        if (cbSavings.isChecked()) {
            categories += cbSavings.getText().toString() + ", ";
        }

        if (categories.isEmpty()) {
            Toast.makeText(this,
                    "Please select at least one category",
                    Toast.LENGTH_LONG).show();
            return;
        }
        getSharedPreferences("AppSettings", MODE_PRIVATE)
                .edit()
                .putString("monthlyIncome", income)
                .apply();

        Toast.makeText(this,
                "Selected: " + categories,
                Toast.LENGTH_LONG).show();
        Intent intent = new Intent(
                BudgetCreationActivity.this,
                SalaryDistributionActivity.class
        );
        startActivity(intent);
    }
}
