package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

/**
 * SignupActivity - Handles user registration with input validation.
 */
public class SignupActivity extends AppCompatActivity {

    EditText inputName, inputEmail, inputPassword;
    Button btnSignup;
    TextView textLoginLink; // Added for the link to Login screen

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Binding XML elements
        inputName = findViewById(R.id.inputName);
        inputEmail = findViewById(R.id.inputEmail);
        inputPassword = findViewById(R.id.inputPassword);
        btnSignup = findViewById(R.id.btnSignup);
        textLoginLink = findViewById(R.id.textLoginLink); // Bind the new TextView

        // --- Event Listeners ---
        btnSignup.setOnClickListener(v -> {
            performSignup(); // Call the validation and signup logic
        });

        textLoginLink.setOnClickListener(v -> {
            // Navigate back to the Login screen
            finish();
        });
    }

    /**
     * Performs input validation and executes the signup process.
     */
    private void performSignup() {
        String name = inputName.getText().toString().trim();
        String email = inputEmail.getText().toString().trim();
        String password = inputPassword.getText().toString().trim();

        // 1. Name Validation
        if (name.isEmpty()) {
            inputName.setError("Full name is required.");
            inputName.requestFocus();
            return;
        }

        // 2. Email Validation
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            inputEmail.setError("Please enter a valid email address.");
            inputEmail.requestFocus();
            return;
        }

        // 3. Password Validation (e.g., minimum 6 characters)
        if (password.isEmpty() || password.length() < 6) {
            inputPassword.setError("Password must be at least 6 characters long.");
            inputPassword.requestFocus();
            return;
        }

        // 4. Signup Logic (TODO: Integrate Firebase/Backend here)

        Toast.makeText(this, "Account Created Successfully!", Toast.LENGTH_LONG).show();

        // After successful registration, navigate to the main app or finish to return to Login
        startActivity(new Intent(SignupActivity.this, MainActivity.class));
        finish();
    }
}