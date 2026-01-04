package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/**
 * SplashActivity - Checks user session using SharedPreferences
 * and navigates either to MainActivity (if logged in) or LoginActivity.
 */
public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2500; // 2.5 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the layout for the splash screen
        setContentView(R.layout.activity_splash);

        // Navigate after delay
        new Handler(Looper.getMainLooper()).postDelayed(this::checkUserSessionAndNavigate, SPLASH_DELAY);
    }

    private void checkUserSessionAndNavigate() {
        // 1. AppSession class ko initialize karein
        AppSession session = new AppSession(this);

        Intent intent;

        // 2. Section 2.3 Requirement: Check the authentication flag (isLoggedIn)
        if (session.isLoggedIn()) {
            // Agar user pehle se logged in hai (isLoggedIn == true)
            intent = new Intent(SplashActivity.this, MainActivity.class);
        } else {
            // Agar user logged in nahi hai
            intent = new Intent(SplashActivity.this, LoginActivity.class);
        }

        // 3. Activity Redirect
        startActivity(intent);

        // finish() zaroori hai taake back button dabane par splash dobara na dikhe
        finish();
    }
}
