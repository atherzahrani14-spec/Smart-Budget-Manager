
package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.app.DatePickerDialog;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import java.util.Locale;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;
import java.util.Calendar;

public class ExpenseActivity extends AppCompatActivity {

    EditText etExpenseAmount, etExpenseDate;
    EditText etExpenseDescription, etExpenseLocation;

    Spinner spExpenseCategory;
    Button btnSaveExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense);

        // Connect XML elements with Java
        etExpenseAmount = findViewById(R.id.etExpenseAmount);
        etExpenseDate = findViewById(R.id.etExpenseDate);
        etExpenseDescription = findViewById(R.id.etExpenseDescription);
        etExpenseLocation = findViewById(R.id.etExpenseLocation);

        spExpenseCategory = findViewById(R.id.spExpenseCategory);
        btnSaveExpense = findViewById(R.id.btnSaveExpense);

        // Load Expense Categories
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.expense_categories,
                        android.R.layout.simple_spinner_item
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spExpenseCategory.setAdapter(adapter);

        // Select Expense Date
        etExpenseDate.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(
                    ExpenseActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {

                        String date = selectedDay + "/" +
                                (selectedMonth + 1) + "/" +
                                selectedYear;

                        etExpenseDate.setText(date);
                    },
                    year, month, day
            );

            datePicker.show();
        });

        // Save Expense
        btnSaveExpense.setOnClickListener(v -> {

            String amount = etExpenseAmount.getText().toString().trim();
            String date = etExpenseDate.getText().toString().trim();

            String description =
                    etExpenseDescription.getText().toString().trim();

            String category =
                    spExpenseCategory.getSelectedItem().toString();

            // Check Expense Amount
            if (amount.isEmpty()) {

                etExpenseAmount.setError(
                        getString(R.string.enter_expense_amount)
                );

                etExpenseAmount.requestFocus();
                return;
            }

            double expenseAmount;

            try {
                expenseAmount = Double.parseDouble(amount);

            } catch (NumberFormatException e) {

                etExpenseAmount.setError(
                        getString(R.string.enter_valid_number)
                );

                etExpenseAmount.requestFocus();
                return;
            }

            if (expenseAmount <= 0) {

                etExpenseAmount.setError(
                        getString(R.string.amount_must_be_positive)
                );

                etExpenseAmount.requestFocus();
                return;
            }

            // Check Expense Date
            if (date.isEmpty()) {

                Toast.makeText(
                        this,
                        getString(R.string.select_expense_date),
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Check Description
            if (description.isEmpty()) {

                etExpenseDescription.setError(
                        getString(R.string.enter_expense_description)
                );

                etExpenseDescription.requestFocus();
                return;
            }

            // Show Success Message
            // Calculate category remaining budget
            // Save expense details
            try {
                android.content.SharedPreferences prefs =
                        getSharedPreferences("AppSettings", MODE_PRIVATE);

                String expensesJson = prefs.getString("expense_records", "[]");

                JSONArray expensesArray = new JSONArray(expensesJson);

                JSONObject expenseObject = new JSONObject();

                expenseObject.put("amount", expenseAmount);
                expenseObject.put("date", date);
                expenseObject.put("category", category);
                expenseObject.put("description", description);
                expenseObject.put("location",
                        etExpenseLocation.getText().toString().trim());

                expensesArray.put(expenseObject);

                prefs.edit()
                        .putString("expense_records", expensesArray.toString())
                        .apply();

            } catch (JSONException e) {
                Toast.makeText(this,
                        "Could not save expense details",
                        Toast.LENGTH_SHORT).show();
            }
            int categoryPosition = spExpenseCategory.getSelectedItemPosition();

            String[] budgetKeys = {
                    "budget_food",
                    "budget_transportation",
                    "budget_bills",
                    "budget_education",
                    "budget_health",
                    "budget_entertainment",
                    "budget_savings"
            };

            String[] spentKeys = {
                    "spent_food",
                    "spent_transportation",
                    "spent_bills",
                    "spent_education",
                    "spent_health",
                    "spent_entertainment",
                    "spent_savings"
            };

            android.content.SharedPreferences prefs =
                    getSharedPreferences("AppSettings", MODE_PRIVATE);

            float categoryBudget = prefs.getFloat(
                    budgetKeys[categoryPosition], 0f);

            float previousExpenses = prefs.getFloat(
                    spentKeys[categoryPosition], 0f);

            float newTotal = previousExpenses + (float) expenseAmount;

            prefs.edit()
                    .putFloat(spentKeys[categoryPosition], newTotal)
                    .apply();

            float remaining = categoryBudget - newTotal;

            if (categoryBudget == 0) {
                Toast.makeText(this,
                        "No budget set for this category",
                        Toast.LENGTH_LONG).show();

            } else if (remaining < 0) {
                Toast.makeText(this,
                        "Warning! You exceeded your category budget by "
                                + String.format(Locale.getDefault(), "%.2f", -remaining),
                        Toast.LENGTH_LONG).show();

            } else {
                Toast.makeText(this,
                        "Expense saved! Remaining budget: "
                                + String.format(Locale.getDefault(), "%.2f", remaining),
                        Toast.LENGTH_LONG).show();
            }

            // Clear Fields
            etExpenseAmount.setText("");
            etExpenseDate.setText("");
            etExpenseDescription.setText("");
            etExpenseLocation.setText("");
            spExpenseCategory.setSelection(0);

        });
    }
}
