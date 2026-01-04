package com.example.femgoproject;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SafeZoneActivity extends AppCompatActivity {

    private ImageView imgBack;

    // Aapke diye gaye fields (Ride Planning ke liye)
    private EditText editPickupLocation;
    private EditText editDropLocation;
    private TextView btnUseNearestSafeZone; // Yaani: Confirm Safe Ride

    // ERROR FIX: In variables ko yahan se hata diya gaya hai.
    // private TextView btnSOSCall;
    // private TextView btnShareRide;
    // private TextView btnSaveContacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_safe_zone);

        // Binding Views
        imgBack = findViewById(R.id.imgBack);

        // Ride Planning fields (Naye additions)
        editPickupLocation = findViewById(R.id.editPickupLocation);
        editDropLocation = findViewById(R.id.editDropLocation);
        btnUseNearestSafeZone = findViewById(R.id.btnUseNearestSafeZone);

        // ERROR FIX: In lines ko comment ya delete kar diya gaya hai kyunki yeh IDs XML mein nahi hain.
        // btnSOSCall = findViewById(R.id.btnSOSCall);
        // btnShareRide = findViewById(R.id.btnShareRide);
        // btnSaveContacts = findViewById(R.id.btnSaveContacts);


        // Back Button functionality
        imgBack.setOnClickListener(v -> finish());

        // ******************************************************
        // 1. RIDE PLANNING LOGIC (Main functionality)
        // ******************************************************
        btnUseNearestSafeZone.setOnClickListener(v -> confirmSafeRide());

        // ******************************************************
        // 2. EMERGENCY ACTION LOGIC (ERROR FIX: Listeners removed)
        // ******************************************************
        // ERROR FIX: In listeners ko comment ya delete kar diya gaya hai.
        // btnSOSCall.setOnClickListener(v -> triggerSOSCall());
        // btnShareRide.setOnClickListener(v -> shareRideStatus());
        // btnSaveContacts.setOnClickListener(v -> saveContactsAndReturn());
    }

    /**
     * Handles the logic for confirming Safe Ride details and proceeding to find a driver.
     */
    private void confirmSafeRide() {
        String pickup = editPickupLocation.getText().toString().trim();
        String drop = editDropLocation.getText().toString().trim();

        if (pickup.isEmpty() || drop.isEmpty()) {
            Toast.makeText(this, "Please enter both Pickup and Drop locations.", Toast.LENGTH_LONG).show();
            return;
        }

        // Logic to finalize the Safe Zone details and proceed
        Toast.makeText(this, "Safe Ride Confirmed from: " + pickup + ". Proceeding to find a driver...", Toast.LENGTH_LONG).show();


        // Next Step: Finding Driver Activity par jane ke liye Intent
        Intent intent = new Intent(SafeZoneActivity.this, FindingDriverActivity.class);
        // intent.putExtra("PICKUP_LOC", pickup);
        // intent.putExtra("DROP_LOC", drop);
        startActivity(intent);
        finish();
    }

    // ******************************************************
    // **** EMERGENCY ACTION METHODS (Removed from flow) ****
    // ******************************************************

    /* * In methods ko hata diya gaya hai kyunki yeh Safe Ride Planning
     * flow ka hissa nahi hain aur inke buttons XML mein maujood nahi hain.
     * Agar aap inko dobara use karna chahti hain, toh inke liye alag
     * activity ya XML mein buttons add karne honge.
     */
    // private void triggerSOSCall() { /* ... */ }
    // private void void shareRideStatus() { /* ... */ }
    // private void saveContactsAndReturn() { /* ... */ }
}