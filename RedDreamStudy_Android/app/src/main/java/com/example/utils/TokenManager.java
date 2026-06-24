package com.example.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class TokenManager {
    private static final String PREF_NAME = "red_prefs";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_USERID = "user_id";
    private static final String KEY_IDENTITY = "identity_type";
    private static final String KEY_LAST_LNG = "last_lng";
    private static final String KEY_LAST_LAT = "last_lat";
    private final SharedPreferences prefs;

    private static TokenManager instance;

    private TokenManager(Context ctx) {
        prefs = ctx.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized void init(Context ctx) {
        if (instance == null) instance = new TokenManager(ctx);
    }

    public static TokenManager get() { return instance; }

    public void saveToken(String token) { prefs.edit().putString(KEY_TOKEN, token).apply(); }
    public String getToken() { return prefs.getString(KEY_TOKEN, null); }
    public void saveUserId(Long id) { prefs.edit().putLong(KEY_USERID, id).apply(); }
    public Long getUserId() { return prefs.getLong(KEY_USERID, 0L); }
    public void saveIdentity(String identity) { prefs.edit().putString(KEY_IDENTITY, identity).apply(); }
    public String getIdentity() { return prefs.getString(KEY_IDENTITY, "PERSONAL"); }
    public boolean isLoggedIn() { return getToken() != null; }
    public void logout() { prefs.edit().clear().apply(); }
    public void saveLastLocation(double lng, double lat) {
        prefs.edit().putFloat(KEY_LAST_LNG, (float) lng).putFloat(KEY_LAST_LAT, (float) lat).apply();
    }
    public double getLastLongitude() {
        return (double) prefs.getFloat(KEY_LAST_LNG, 0f);
    }
    public double getLastLatitude() {
        return (double) prefs.getFloat(KEY_LAST_LAT, 0f);
    }
}
