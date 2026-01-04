package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log; // Sahi wali Log library
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import java.text.DateFormat;
import java.util.Date;

public class RideCompletedActivity extends AppCompatActivity {

    private TextView tvTotalAmount, tvDistance, tvTime;
    private RatingBar ratingBarDriver;
    private TextView btnSubmitRating;
    private ImageView imgBack;

    // Database Helper instance
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_completed);

        // 1. Binding Views
        imgBack = findViewById(R.id.imgBack);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        tvDistance = findViewById(R.id.tvDistance);
        tvTime = findViewById(R.id.tvTime);
        ratingBarDriver = findViewById(R.id.ratingBarDriver);
        btnSubmitRating = findViewById(R.id.btnSubmitRating);

        // Database ko initialize karein
        dbHelper = new DatabaseHelper(this);

        // 2. DYNAMIC FARE LOGIC: Pichli screen se kiraya receive karna
        int finalFareValue = getIntent().getIntExtra("EXTRA_FARE", 450);

        // UI par kiraya set karna
        tvTotalAmount.setText("PKR " + finalFareValue);

        // Dummy distance aur time
        tvDistance.setText("23.5 km");
        tvTime.setText("30 min");

        // 3. Click Listeners
        imgBack.setOnClickListener(v -> finish());

        // Submission Button Click Handler
        btnSubmitRating.setOnClickListener(v -> submitRatingAndGoHome());
    }

    private void submitRatingAndGoHome() {
        float rating = ratingBarDriver.getRating();

        if (rating == 0.0f) {
            Toast.makeText(this, "Please give a star rating before submitting.", Toast.LENGTH_SHORT).show();
            return;
        }

        // ************************************************************
        // **** SECTION 4: SQLITE STORAGE LOGIC (Offline Access) ****
        // ************************************************************

        // Data tayyar karna
        String fareToSave = tvTotalAmount.getText().toString();
        String distanceToSave = tvDistance.getText().toString();
        String currentDate = DateFormat.getDateTimeInstance().format(new Date());

        // SQLite mein save karna
        if (dbHelper != null) {
            boolean isSaved = dbHelper.addRideRecord(fareToSave, distanceToSave, currentDate);
            if (isSaved) {
                Log.d("Database", "Ride saved successfully in SQLite");
            } else {
                Log.e("Database", "Failed to save ride");
            }
        }
        // ************************************************************

        Toast.makeText(this,
                String.format("Rating (%.1f stars) submitted. Ride saved to history.", rating),
                Toast.LENGTH_LONG).show();

        // Home screen par wapas jana
        Intent intent = new Intent(RideCompletedActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
