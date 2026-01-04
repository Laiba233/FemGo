package com.example.femgoproject;import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.OnBackPressedCallback;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class RideInProgressActivity extends AppCompatActivity {

    private ImageView imgBack;
    private TextView btnEmergencyTop, btnCall, btnChat, btnCancelRide;
    private TextView tvDriverName, tvCarDetails, tvArrivalTime, tvDriverRating;

    private String driverPhoneNumber = "+923001234567";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_in_progress);

        // --- 1. Views ko Find Karna ---
        imgBack = findViewById(R.id.imgBack);
        btnEmergencyTop = findViewById(R.id.btnEmergencyTop);
        btnCall = findViewById(R.id.btnCall);
        btnChat = findViewById(R.id.btnChat);
        btnCancelRide = findViewById(R.id.btnCancelRide);
        tvDriverName = findViewById(R.id.tvDriverName);
        tvCarDetails = findViewById(R.id.tvCarDetails);
        tvArrivalTime = findViewById(R.id.tvArrivalTime);
        tvDriverRating = findViewById(R.id.tvDriverRating);

        // --- 2. Dummy Data Set Karna ---
        tvDriverName.setText("Sana Malik");
        tvCarDetails.setText("Honda City - ABC-123");
        tvArrivalTime.setText("4 mins");
        tvDriverRating.setText("4.8");

        // --- 3. Click Listeners Set Karna ---
        imgBack.setOnClickListener(v -> handleBackButton());
        btnCall.setOnClickListener(v -> callDriver());
        btnChat.setOnClickListener(v -> openChat());
        btnEmergencyTop.setOnClickListener(v -> openEmergencyOptions());
        btnCancelRide.setOnClickListener(v -> endRide()); // Yahan Fare logic add hai

        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                handleBackButton();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    private void handleBackButton() {
        Toast.makeText(this, "You cannot go back during an ongoing ride.", Toast.LENGTH_SHORT).show();
    }

    private void callDriver() {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + driverPhoneNumber));
        startActivity(intent);
    }

    private void openChat() {
        Intent intent = new Intent(this, ChatActivity.class);
        intent.putExtra("DRIVER_NAME", tvDriverName.getText().toString());
        startActivity(intent);
    }

    private void openEmergencyOptions() {
        Intent intent = new Intent(this, EmergencyActivity.class);
        startActivity(intent);
    }

    // *************************************************************
    // **** UPDATED: RIDE END LOGIC WITH FARE PASSING ****
    // *************************************************************
    private void endRide() {
        // 1. Pichli screen se Fare receive karna (Default 450)
        int fare = getIntent().getIntExtra("EXTRA_FARE", 450);

        Toast.makeText(this, "Ride has ended.", Toast.LENGTH_LONG).show();

        // 2. Final screen par Jana
        Intent intent = new Intent(RideInProgressActivity.this, RideCompletedActivity.class);

        // 3. Fare ko aage pass karna
        intent.putExtra("EXTRA_FARE", fare);

        startActivity(intent);
        finish();
    }
}
