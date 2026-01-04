package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri; // Call aur Share ke liye zaroori hai
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class EmergencyActivity extends AppCompatActivity {

    private ImageView imgBack;
    private TextView btnCallPolice, btnCallAmbulance, btnShareRideStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency);

        // --- 1. Views ko Find Karna ---
        imgBack = findViewById(R.id.imgBack);
        btnCallPolice = findViewById(R.id.btnCallPolice);
        btnCallAmbulance = findViewById(R.id.btnCallAmbulance);
        btnShareRideStatus = findViewById(R.id.btnShareRideStatus);

        // --- 2. Click Listeners Set Karna ---

        // Back button
        imgBack.setOnClickListener(v -> finish());

        // Police ko call karne ka button
        btnCallPolice.setOnClickListener(v -> {
            // ACTION_DIAL Intent phone ka dialer kholta hai
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:15")); // Police ka number
            startActivity(intent);
        });

        // Ambulance ko call karne ka button
        btnCallAmbulance.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:1122")); // Ambulance ka number
            startActivity(intent);
        });

        // Ride status share karne ka button
        btnShareRideStatus.setOnClickListener(v -> {
            // ACTION_SEND Intent sharing ka option kholta hai
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");

            // Yeh message share hoga. Aap ismein location bhi add kar sakti hain.
            String shareBody = "I am in a FemGo ride and might need help. Please track my status. My current location is [Your Location would be here].";
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);

            // Sharing menu (WhatsApp, SMS, etc.) show karein
            startActivity(Intent.createChooser(shareIntent, "Share Ride Status Via"));
        });
    }
}
