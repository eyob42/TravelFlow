package com.mad.travelapp;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME      = "TravelAppSession";
    private static final String KEY_USER_ID    = "userId";
    private static final String KEY_USER_NAME  = "userName";
    private static final String KEY_LOGGED_IN  = "isLoggedIn";
    private static final String KEY_DARK_MODE  = "darkMode";
    private static final String KEY_AVATAR     = "avatarPath";

    private final SharedPreferences prefs;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs  = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void saveSession(int userId, String userName) {
        editor.putInt(KEY_USER_ID, userId);
        editor.putString(KEY_USER_NAME, userName);
        editor.putBoolean(KEY_LOGGED_IN, true);
        editor.apply();
    }

    public void clearSession()   { editor.clear(); editor.apply(); }

    public boolean isLoggedIn()  { return prefs.getBoolean(KEY_LOGGED_IN, false); }
    public int     getUserId()   { return prefs.getInt(KEY_USER_ID, -1); }
    public String  getUserName() { return prefs.getString(KEY_USER_NAME, ""); }

    public boolean isDarkMode()           { return prefs.getBoolean(KEY_DARK_MODE, false); }
    public void    setDarkMode(boolean v) { editor.putBoolean(KEY_DARK_MODE, v); editor.apply(); }

    // Avatar persisted as file-system path string
    public String  getAvatarPath()        { return prefs.getString(KEY_AVATAR, ""); }
    public void    saveAvatarPath(String path) {
        editor.putString(KEY_AVATAR, path); editor.apply();
    }
}
