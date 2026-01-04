package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class FindingDriverActivity extends AppCompatActivity {

    private TextView btnCancelRide;
    private TextView searchStatusText;
    private ImageView customLoader;
    private ImageView imgBack;

    private Handler handler;
    private Runnable searchTimeoutRunnable;
    // Driver na milne par time limit (15 seconds)
    private static final int SEARCH_TIMEOUT_MS = 15000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Yeh activity_finding_driver.xml ko istemal kar raha hai
        setContentView(R.layout.activity_finding_driver);

        // 1. Binding Views
        btnCancelRide = findViewById(R.id.btnCancelRide);
        searchStatusText = findViewById(R.id.search_status_text);
        customLoader = findViewById(R.id.custom_loader);
        imgBack = findViewById(R.id.imgBack);

        // 2. Set Listeners
        imgBack.setOnClickListener(v -> cancelSearch());
        btnCancelRide.setOnClickListener(v -> cancelSearch());

        // 3. Driver Search Start karna
        startDriverSearch();

        // 4. Testing Code: Driver milne ko simulate karna (5 seconds baad)
        new Handler().postDelayed(this::foundDriver, 5000);
    }

    private void startDriverSearch() {
        searchStatusText.setText(getString(R.string.searching_nearby_drivers));
        customLoader.setVisibility(ImageView.VISIBLE);

        RotateAnimation rotate = new RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        rotate.setDuration(1000);
        rotate.setRepeatCount(Animation.INFINITE);
        customLoader.startAnimation(rotate);

        handler = new Handler();
        searchTimeoutRunnable = () -> {
            handleSearchTimeout();
        };

        handler.postDelayed(searchTimeoutRunnable, SEARCH_TIMEOUT_MS);
    }

    private void handleSearchTimeout() {
        if(customLoader != null) {
            customLoader.clearAnimation();
            customLoader.setVisibility(ImageView.INVISIBLE);
        }
        searchStatusText.setText(getString(R.string.search_failed));
        Toast.makeText(this, "Search timed out. Please try again.", Toast.LENGTH_LONG).show();
        new Handler().postDelayed(this::finish, 5000);
    }

    // *************************************************************
    // **** UPDATED: DRIVER FOUND! WITH FARE PASSING LOGIC ****
    // *************************************************************
    public void foundDriver() {
        // 1. Timer aur Animation Rokna
        if (handler != null && searchTimeoutRunnable != null) {
            handler.removeCallbacks(searchTimeoutRunnable);
        }
        if(customLoader != null) {
            customLoader.clearAnimation();
            customLoader.setVisibility(ImageView.INVISIBLE);
        }

        // 2. Status Update
        searchStatusText.setText(getString(R.string.driver_found));
        Toast.makeText(this, "Driver found! Redirecting to details...", Toast.LENGTH_SHORT).show();

        // --- YAHAN NAYA LOGIC ADD KIYA GAYA HAI ---
        // Pichli screen (RideBooking) se Fare receive karna
        int fare = getIntent().getIntExtra("EXTRA_FARE", 450);

        // 3. Agli Activity par Jana (DriverDetailsActivity)
        Intent intent = new Intent(FindingDriverActivity.this, DriverDetailsActivity.class);

        // Fare ko agli screen ko pass karna
        intent.putExtra("EXTRA_FARE", fare);

        startActivity(intent);

        // 4. Current Activity ko band karna
        finish();
    }

    private void cancelSearch() {
        if (handler != null && searchTimeoutRunnable != null) {
            handler.removeCallbacks(searchTimeoutRunnable);
        }
        if(customLoader != null) {
            customLoader.clearAnimation();
        }
        Toast.makeText(this, "Ride search cancelled.", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    protected void onDestroy() {
        if (handler != null && searchTimeoutRunnable != null) {
            handler.removeCallbacks(searchTimeoutRunnable);
        }
        super.onDestroy();
    }
}
