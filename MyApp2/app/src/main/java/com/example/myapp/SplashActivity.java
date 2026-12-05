package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (isFinishing()) return;
            // Already logged in? Go straight to the Dashboard
            Class<?> next = AuthHelper.isLoggedIn(this)
                    ? DashboardActivity.class : LoginActivity.class;
            startActivity(new Intent(this, next));
            finish();
        }, 2000);
    }
}
