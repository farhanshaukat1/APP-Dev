package com.example.myapp;

import android.content.Context;
import android.content.SharedPreferences;

// Simulated authentication (no backend): demo account + one registered account
public class AuthHelper {

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(AppConstants.PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static boolean isLoggedIn(Context c) {
        return prefs(c).getBoolean(AppConstants.KEY_LOGGED_IN, false);
    }

    public static String getName(Context c) {
        return prefs(c).getString(AppConstants.KEY_NAME, "");
    }

    public static String getEmail(Context c) {
        return prefs(c).getString(AppConstants.KEY_EMAIL, "");
    }

    public static String getRole(Context c) {
        return prefs(c).getString(AppConstants.KEY_ROLE, "");
    }

    private static void startSession(SharedPreferences p, String name, String email, String role) {
        p.edit()
                .putBoolean(AppConstants.KEY_LOGGED_IN, true)
                .putString(AppConstants.KEY_NAME, name)
                .putString(AppConstants.KEY_EMAIL, email)
                .putString(AppConstants.KEY_ROLE, role)
                .apply();
    }

    // Returns true and starts a session if the credentials are correct
    public static boolean login(Context c, String email, String password) {
        SharedPreferences p = prefs(c);

        String demoPass = p.getString(AppConstants.KEY_DEMO_PASSWORD, AppConstants.DEMO_PASSWORD);
        if (email.equalsIgnoreCase(AppConstants.DEMO_EMAIL) && password.equals(demoPass)) {
            startSession(p, AppConstants.DEMO_NAME, AppConstants.DEMO_EMAIL, AppConstants.DEMO_ROLE);
            return true;
        }

        String regEmail = p.getString(AppConstants.KEY_REG_EMAIL, null);
        String regPass = p.getString(AppConstants.KEY_REG_PASSWORD, null);
        if (regEmail != null && email.equalsIgnoreCase(regEmail) && password.equals(regPass)) {
            startSession(p, p.getString(AppConstants.KEY_REG_NAME, ""), regEmail,
                    AppConstants.REGISTERED_ROLE);
            return true;
        }
        return false;
    }

    public static boolean isEmailRegistered(Context c, String email) {
        if (email.equalsIgnoreCase(AppConstants.DEMO_EMAIL)) return true;
        String regEmail = prefs(c).getString(AppConstants.KEY_REG_EMAIL, null);
        return regEmail != null && email.equalsIgnoreCase(regEmail);
    }

    public static void register(Context c, String name, String email, String password) {
        prefs(c).edit()
                .putString(AppConstants.KEY_REG_NAME, name)
                .putString(AppConstants.KEY_REG_EMAIL, email)
                .putString(AppConstants.KEY_REG_PASSWORD, password)
                .apply();
    }

    public static void resetPassword(Context c, String email, String newPassword) {
        SharedPreferences.Editor e = prefs(c).edit();
        if (email.equalsIgnoreCase(AppConstants.DEMO_EMAIL)) {
            e.putString(AppConstants.KEY_DEMO_PASSWORD, newPassword);
        } else {
            e.putString(AppConstants.KEY_REG_PASSWORD, newPassword);
        }
        e.apply();
    }

    public static void logout(Context c) {
        prefs(c).edit()
                .putBoolean(AppConstants.KEY_LOGGED_IN, false)
                .remove(AppConstants.KEY_NAME)
                .remove(AppConstants.KEY_EMAIL)
                .remove(AppConstants.KEY_ROLE)
                .apply();
    }
}
