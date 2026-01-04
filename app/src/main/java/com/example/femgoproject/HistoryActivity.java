package com.example.femgoproject;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageView; // Zaroori import
import android.widget.ListView;
import android.widget.Toast;import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listView;
    private ArrayList<String> rideHistoryList;
    private ArrayAdapter<String> adapter;
    private ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // 1. Views Binding (Ab errors nahi aayenge)
        listView = findViewById(R.id.historyListView);
        imgBack = findViewById(R.id.imgBack);

        dbHelper = new DatabaseHelper(this);
        rideHistoryList = new ArrayList<>();

        // Back button click listener
        if (imgBack != null) {
            imgBack.setOnClickListener(v -> finish());
        }

        // 2. Data Load Karna
        loadHistoryFromSQLite();
    }

    private void loadHistoryFromSQLite() {
        // SQLite se data retrieve karna (Requirement 4.3)
        Cursor cursor = dbHelper.getAllRides();

        if (cursor != null && cursor.getCount() == 0) {
            Toast.makeText(this, "No ride history available.", Toast.LENGTH_SHORT).show();
        } else if (cursor != null) {
            while (cursor.moveToNext()) {
                // Column Index: 1=Fare, 2=Distance, 3=Date (Check DatabaseHelper for indexes)
                String fare = cursor.getString(1);
                String dist = cursor.getString(2);
                String date = cursor.getString(3);

                String record = "Date: " + date + "\n" + fare + " | " + dist;
                rideHistoryList.add(record);
            }

            // Section 5.1: Bind data using ArrayAdapter
            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rideHistoryList);
            listView.setAdapter(adapter);

            cursor.close();
        }
    }
}
