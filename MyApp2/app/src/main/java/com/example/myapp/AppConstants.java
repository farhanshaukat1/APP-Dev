package com.example.myapp;

// App-wide constants and SharedPreferences keys
public class AppConstants {
    public static final String PREFS_NAME = "myapp_prefs";

    // Session keys
    public static final String KEY_LOGGED_IN = "logged_in";
    public static final String KEY_NAME = "session_name";
    public static final String KEY_EMAIL = "session_email";
    public static final String KEY_ROLE = "session_role";

    // Registered account keys
    public static final String KEY_REG_NAME = "reg_name";
    public static final String KEY_REG_EMAIL = "reg_email";
    public static final String KEY_REG_PASSWORD = "reg_password";

    // Demo account (hardcoded). The password can be changed by Reset Password.
    public static final String KEY_DEMO_PASSWORD = "demo_password";
    public static final String DEMO_EMAIL = "user@example.com";
    public static final String DEMO_PASSWORD = "password123";
    public static final String DEMO_NAME = "Demo User";
    public static final String DEMO_ROLE = "Administrator";
    public static final String REGISTERED_ROLE = "Student";

    public static final String EXTRA_EMAIL = "extra_email";
    public static final int MIN_PASSWORD_LENGTH = 6;
}
