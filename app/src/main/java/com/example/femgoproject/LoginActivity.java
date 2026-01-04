package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

/**
 * LoginActivity - Handles user sign-in, input validation, and navigation.
 * UPDATED: Added SharedPreferences (AppSession) to save login state.
 */
public class LoginActivity extends AppCompatActivity {

    // UI elements declaration
    EditText inputEmail, inputPassword;
    Button btnLogin;
    TextView textSignup, textForgot;

    // Session manager instance
    AppSession session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Session class ko initialize karein
        session = new AppSession(this);

        // 1. Binding XML elements
        inputEmail = findViewById(R.id.inputEmail);
        inputPassword = findViewById(R.id.inputPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // Binding TextView links
        textSignup = findViewById(R.id.txtSignup);
        textForgot = findViewById(R.id.txtForgot);

        // 2. Setting Event Listeners
        btnLogin.setOnClickListener(v -> {
            performLogin();
        });

        textSignup.setOnClickListener(v -> {
            // Redirect to Signup screen
            startActivity(new Intent(LoginActivity.this, SignupActivity.class));
        });

        textForgot.setOnClickListener(v -> {
            // Redirect to Forgot Password screen
            startActivity(new Intent(LoginActivity.this, ForgotPasswordActivity.class));
        });
    }

    /**
     * Performs input validation and saves login state.
     */
    private void performLogin() {
        String email = inputEmail.getText().toString().trim();
        String password = inputPassword.getText().toString().trim();

        // 1. Input Validation Logic
        if (email.isEmpty()) {
            inputEmail.setError("Email Address daalna zaroori hai.");
            inputEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            inputEmail.setError("Sahi Email format zaroori hai.");
            inputEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            inputPassword.setError("Password zaroori hai.");
            inputPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            inputPassword.setError("Password kam se kam 6 character ka hona chahiye.");
            inputPassword.requestFocus();
            return;
        }

        // --- 2. Saving Login State (SharedPreferences) ---
        // Requirement 2.2: Store authentication flag (isLoggedIn)
        session.setLogin(true);

        Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

        // 3. Navigation to Main Activity
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);

        // Finish current activity
        finish();
    }
}
