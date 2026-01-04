package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.util.Log;

public class RideBookingActivity extends AppCompatActivity {

    private static final String TAG = "RideBookingActivity";

    private EditText editCurrentLocation;
    private EditText editDestination;
    private TextView btnConfirmRide;
    private ImageView imgBack;

    private LinearLayout miniLayout, goLayout, premiumLayout;
    private TextView txtEstimatedFare;
    private int selectedVehicleId;

    private static final int FARE_MINI = 450;
    private static final int FARE_GO = 650;
    private static final int FARE_PREMIUM = 900;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_ride);
        Log.d(TAG, "RideBookingActivity started (No Bottom Bar)");

        // --- 1. Views Ko Find Karna ---
        editCurrentLocation = findViewById(R.id.editCurrentLocation);
        editDestination = findViewById(R.id.editDestination);
        txtEstimatedFare = findViewById(R.id.txtEstimatedFare);
        btnConfirmRide = findViewById(R.id.btnConfirmRide);
        imgBack = findViewById(R.id.imgBack);

        miniLayout = findViewById(R.id.mini_vehicle_layout);
        goLayout = findViewById(R.id.go_vehicle_layout);
        premiumLayout = findViewById(R.id.premium_vehicle_layout);

        // --- 2. Listeners Set Karna ---
        if (imgBack != null) {
            imgBack.setOnClickListener(v -> finish());
        }
        if (btnConfirmRide != null) {
            btnConfirmRide.setOnClickListener(v -> confirmRide());
        }

        if (miniLayout != null) {
            miniLayout.setOnClickListener(v -> updateVehicleSelection(R.id.mini_vehicle_layout));
        }
        if (goLayout != null) {
            goLayout.setOnClickListener(v -> updateVehicleSelection(R.id.go_vehicle_layout));
        }
        if (premiumLayout != null) {
            premiumLayout.setOnClickListener(v -> updateVehicleSelection(R.id.premium_vehicle_layout));
        }

        // --- 3. Default State Set Karna ---
        if (miniLayout != null) {
            updateVehicleSelection(R.id.mini_vehicle_layout);
        } else {
            Log.e(TAG, "FATAL: Vehicle layouts are NULL. Check XML IDs.");
        }
    }

    private void updateVehicleSelection(int selectedId) {
        selectedVehicleId = selectedId;

        // Sab vehicles ko unselected state mein reset karein
        setVehicleStyle(miniLayout, false);
        setVehicleStyle(goLayout, false);
        setVehicleStyle(premiumLayout, false);

        // Selected vehicle par style apply karein
        View selectedLayout = findViewById(selectedId);
        if (selectedLayout != null) {
            setVehicleStyle((LinearLayout) selectedLayout, true);
        }

        // Fare update karein
        int fare = getFare(selectedId);
        if (txtEstimatedFare != null) {
            txtEstimatedFare.setText("RS. " + fare);
        }
    }

    private void setVehicleStyle(LinearLayout layout, boolean isSelected) {
        if (layout == null) return;

        ImageView icon = (ImageView) layout.getChildAt(0);
        TextView text = (TextView) layout.getChildAt(1);

        if (isSelected) {
            // Selected Style
            layout.setBackgroundResource(R.drawable.rounded_pink_bg);
            icon.setColorFilter(ContextCompat.getColor(this, R.color.white));
            text.setTextColor(ContextCompat.getColor(this, R.color.white));
        } else {
            // Unselected Style
            layout.setBackgroundResource(R.drawable.rounded_input);
            icon.setColorFilter(ContextCompat.getColor(this, R.color.femgo_pink));
            text.setTextColor(ContextCompat.getColor(this, R.color.femgo_brown));
        }
    }

    private String getVehicleName(int id) {
        if (id == R.id.mini_vehicle_layout) return "Mini";
        if (id == R.id.go_vehicle_layout) return "Go";
        if (id == R.id.premium_vehicle_layout) return "Premium";
        return "";
    }

    private int getFare(int id) {
        if (id == R.id.mini_vehicle_layout) return FARE_MINI;
        if (id == R.id.go_vehicle_layout) return FARE_GO;
        if (id == R.id.premium_vehicle_layout) return FARE_PREMIUM;
        return 0;
    }

    private void confirmRide() {
        if (editCurrentLocation == null || editDestination == null) return;

        String currentLocation = editCurrentLocation.getText().toString().trim();
        String destination = editDestination.getText().toString().trim();

        if (currentLocation.isEmpty() || destination.isEmpty()) {
            Toast.makeText(this, "Please select both pick-up and destination locations.", Toast.LENGTH_LONG).show();
            return;
        }

        // Selected vehicle ka kiraya nikalna
        int fare = getFare(selectedVehicleId);

        Intent intent = new Intent(RideBookingActivity.this, FindingDriverActivity.class);
        // *** YAHAN SE FARE BHEJA JA RAHA HAI ***
        intent.putExtra("EXTRA_FARE", fare);
        startActivity(intent);
    }

}
