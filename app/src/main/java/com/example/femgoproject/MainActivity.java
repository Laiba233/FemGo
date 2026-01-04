package com.example.femgoproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private TextView inputSearch;
    private TextView btnRideNow;
    private TextView btnSafetyTips; // Naya button API ke liye
    private TextView btnHistory;    // Naya button SQLite ke liye

    // Session manager
    private AppSession session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Theme Apply karna (Section 1.3 Persistence)
        session = new AppSession(this);
        if (session.getTheme() == 1) {
            setTheme(androidx.appcompat.R.style.Theme_AppCompat_DayNight); // Dark
        } else {
            setTheme(androidx.appcompat.R.style.Theme_AppCompat_Light);    // Light
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 1. Views Binding ---
        inputSearch = findViewById(R.id.inputSearch);
        btnRideNow = findViewById(R.id.btnRideNow);
        btnSafetyTips = findViewById(R.id.btnSafetyTips); // Make sure this ID exists in XML
        btnHistory = findViewById(R.id.btnHistory);       // Make sure this ID exists in XML

        // --- 2. Ride Booking Navigation ---
        View.OnClickListener bookingClickListener = v -> {
            startActivity(new Intent(MainActivity.this, RideBookingActivity.class));
        };
        inputSearch.setOnClickListener(bookingClickListener);
        btnRideNow.setOnClickListener(bookingClickListener);

        // --- 3. History Navigation (SQLite - Section 4) ---
        if (btnHistory != null) {
            btnHistory.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, HistoryActivity.class));
            });
        }

        // --- 4. Safety Tips Navigation (API - Section 3) ---
        if (btnSafetyTips != null) {
            btnSafetyTips.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, SafetyTipsActivity.class));
            });
        }
    }

    // --- 5. Options Menu (Section 6 & 7) ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Menu inflate karna (res/menu/options_menu.xml)
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_light_theme) {
            session.setTheme(0);
            recreate(); // Activity restart to apply theme
            return true;
        }
        else if (id == R.id.menu_dark_theme) {
            session.setTheme(1);
            recreate();
            return true;
        }
        else if (id == R.id.menu_history) {
            startActivity(new Intent(this, HistoryActivity.class));
            return true;
        }
        else if (id == R.id.menu_help) { // WebView - Section 7
            startActivity(new Intent(this, WebActivity.class));
            return true;
        }
        else if (id == R.id.menu_logout) { // Logout - Section 2.3
            session.logout();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
