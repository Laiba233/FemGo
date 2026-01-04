package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

/**
 * ForgotPasswordActivity - Handles sending a password reset link to the user's email.
 */
public class ForgotPasswordActivity extends AppCompatActivity {

    EditText inputResetEmail;
    Button btnSendLink;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Bindings to XML elements
        inputResetEmail = findViewById(R.id.inputResetEmail);
        btnSendLink = findViewById(R.id.btnSendLink);
        imgBack = findViewById(R.id.imgBack);

        btnSendLink.setOnClickListener(v -> {
            performReset();
        });

        // Handle the back button click to navigate back
        if (imgBack != null) {
            imgBack.setOnClickListener(v -> {
                finish();
            });
        }
    }

    /**
     * Performs email validation before attempting to send the reset link.
     */
    private void performReset() {
        String email = inputResetEmail.getText().toString().trim();

        // 1. Validation Check
        if (email.isEmpty()) {
            inputResetEmail.setError("Email address is required.");
            inputResetEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            inputResetEmail.setError("Please enter a valid email format.");
            inputResetEmail.requestFocus();
            return;
        }

        // 2. Reset Logic (TODO: Integrate Firebase/Backend here)
        Toast.makeText(this, "Password reset link has been sent to your email!", Toast.LENGTH_LONG).show();

        // Optionally navigate back to login after showing the success message
        // finish();
    }
}