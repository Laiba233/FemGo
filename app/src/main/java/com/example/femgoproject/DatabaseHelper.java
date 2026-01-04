package com.example.femgoproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "FemGo.db";
    private static final int DATABASE_VERSION = 1;

    // Table Name
    public static final String TABLE_HISTORY = "ride_history";

    // Column Names
    public static final String COL_ID = "id";
    public static final String COL_FARE = "fare";
    public static final String COL_DISTANCE = "distance";
    public static final String COL_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // SQL query to create table
        String createTable = "CREATE TABLE " + TABLE_HISTORY + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FARE + " TEXT, " +
                COL_DISTANCE + " TEXT, " +
                COL_DATE + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HISTORY);
        onCreate(db);
    }

    // Method to insert data (CRUD: Create)
    public boolean addRideRecord(String fare, String distance, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_FARE, fare);
        contentValues.put(COL_DISTANCE, distance);
        contentValues.put(COL_DATE, date);

        long result = db.insert(TABLE_HISTORY, null, contentValues);
        return result != -1; // If -1, then failed
    }

    // Method to read data (CRUD: Read)
    public Cursor getAllRides() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_HISTORY + " ORDER BY id DESC", null);
    }
}
