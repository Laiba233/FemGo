package com.example.femgoproject;

import android.content.Context;
import android.content.SharedPreferences;

public class AppSession {
    private static final String PREF_NAME = "FemGoPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_THEME = "selectedTheme"; // 0 for Light, 1 for Dark

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    public AppSession(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    // --- Login State Management ---
    public void setLogin(boolean isLoggedIn) {
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    // --- Theme Management ---
    public void setTheme(int themeId) {
        editor.putInt(KEY_THEME, themeId);
        editor.apply();
    }

    public int getTheme() {
        return prefs.getInt(KEY_THEME, 0); // Default 0 (Light)
    }

    // --- Logout / Clear Session ---
    public void logout() {
        editor.clear();
        editor.apply();
    }
}
