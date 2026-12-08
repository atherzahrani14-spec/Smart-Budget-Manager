
package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.app.DatePickerDialog;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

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
            Toast.makeText(
                    ExpenseActivity.this,
                    getString(
                            R.string.expense_saved_summary,
                            amount,
                            category
                    ),
                    Toast.LENGTH_LONG
            ).show();

            // Clear Fields
            etExpenseAmount.setText("");
            etExpenseDate.setText("");
            etExpenseDescription.setText("");
            etExpenseLocation.setText("");
            spExpenseCategory.setSelection(0);

        });
    }
}
