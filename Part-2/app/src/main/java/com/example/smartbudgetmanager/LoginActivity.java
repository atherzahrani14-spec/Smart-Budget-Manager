package com.example.smartbudgetmanager;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private EditText etEmail, etPassword;
    private Button btnLogin, btnRegister;
    private Button btnLogout;
    @Override
    protected void onCreate(Bundle savedInstanceState)
   {
        super.onCreate(savedInstanceState);
       setContentView(R.layout.activity_login);

       mAuth = FirebaseAuth.getInstance();

       etEmail = findViewById(R.id.etEmail);
       etPassword = findViewById(R.id.etPassword);
       btnLogin = findViewById(R.id.btnLogin);
       btnRegister = findViewById(R.id.btnRegister);
       btnLogin.setOnClickListener(v -> loginUser());

       btnRegister.setOnClickListener(v -> registerUser());
       btnLogout = findViewById(R.id.btnLogout);

       btnLogout.setOnClickListener(v -> logoutUser());
   }

    private void loginUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {

                        String userEmail = mAuth.getCurrentUser().getEmail();

                        Toast.makeText(this,
                                "Welcome! " + userEmail,
                                Toast.LENGTH_LONG).show();

                    } else {
                        Toast.makeText(this,
                                "Login failed: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void registerUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 6) {
            Toast.makeText(this, "Password must be at least 6 characters",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Account created successfully!",
                                Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this,
                                "Registration failed: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
    private void logoutUser() {
        mAuth.signOut();

        Toast.makeText(this,
                "Logged out successfully",
                Toast.LENGTH_SHORT).show();
    }
}