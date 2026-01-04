package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class DriverDetailsActivity extends AppCompatActivity {

    private ImageView imgBack;
    private TextView btnCall, btnChat, btnEmergency, btnCancelRide;
    private TextView tvDriverName, tvCarDetails;
    private TextView btnProceedToRide;

    // Driver ka phone number
    private String driverPhoneNumber = "+923001234567";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_details);

        // --- 1. Views ko Find Karna ---
        imgBack = findViewById(R.id.imgBack);
        btnCall = findViewById(R.id.btnCall);
        btnChat = findViewById(R.id.btnChat);
        btnEmergency = findViewById(R.id.btnEmergency);
        btnCancelRide = findViewById(R.id.btnCancelRide);
        tvDriverName = findViewById(R.id.tvDriverName);
        tvCarDetails = findViewById(R.id.tvCarDetails);
        btnProceedToRide = findViewById(R.id.btnStartRide);

        // Dummy Data Set karna
        tvDriverName.setText("Sana Malik");
        tvCarDetails.setText("Honda City - ABC-123");

        // --- 2. Click Listeners Set Karna ---

        imgBack.setOnClickListener(v -> finish());

        // Call button dialer kholey ga
        btnCall.setOnClickListener(v -> callDriver());

        // Chat button ChatActivity kholey ga
        btnChat.setOnClickListener(v -> openChat());

        // Emergency button EmergencyActivity kholey ga
        btnEmergency.setOnClickListener(v -> openEmergencyOptions());

        // Ride cancel karna
        btnCancelRide.setOnClickListener(v -> cancelRide());

        // Ride shuru karna (Is mein Fare forward ho raha hai)
        btnProceedToRide.setOnClickListener(v -> navigateToRideInProgress());
    }

    // --- FUNCTIONALITY METHODS ---

    private void callDriver() {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + driverPhoneNumber));
        startActivity(intent);
    }

    private void openChat() {
        Intent intent = new Intent(DriverDetailsActivity.this, ChatActivity.class);
        intent.putExtra("DRIVER_NAME", tvDriverName.getText().toString());
        startActivity(intent);
    }

    private void openEmergencyOptions() {
        Intent intent = new Intent(DriverDetailsActivity.this, EmergencyActivity.class);
        startActivity(intent);
    }

    private void cancelRide() {
        Toast.makeText(this, "Ride Cancelled. Returning to Home screen.", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(DriverDetailsActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    // *************************************************************
    // **** UPDATED: NAVIGATION WITH FARE PASSING LOGIC ****
    // *************************************************************
    private void navigateToRideInProgress() {
        // 1. Pichli screen (FindingDriver) se Fare receive karna
        // Agar data nahi milta toh default 450 rakhega
        int fare = getIntent().getIntExtra("EXTRA_FARE", 450);

        Toast.makeText(this, "Driver has arrived. Starting ride...", Toast.LENGTH_SHORT).show();

        // 2. Agli screen (RideInProgressActivity) par Jana
        Intent intent = new Intent(DriverDetailsActivity.this, RideInProgressActivity.class);

        // 3. Fare ko aage pass karna
        intent.putExtra("EXTRA_FARE", fare);

        startActivity(intent);
        finish();
    }
}
