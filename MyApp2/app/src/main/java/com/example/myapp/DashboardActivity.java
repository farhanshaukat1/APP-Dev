package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!AuthHelper.isLoggedIn(this)) {   // not logged in, go to Login
            Intent i = new Intent(this, LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            finish();
            return;
        }

        setContentView(R.layout.activity_dashboard);

        TextView tvHello = findViewById(R.id.tvHello);
        tvHello.setText(getString(R.string.hello_user, AuthHelper.getName(this)));

        // Profile and Messages are real screens
        findViewById(R.id.cardProfile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.cardMessages).setOnClickListener(v ->
                startActivity(new Intent(this, MessagesActivity.class)));

        // Other modules are placeholders
        soon(R.id.cardSettings, R.string.module_settings);
        soon(R.id.cardNotifications, R.string.module_notifications);
        soon(R.id.cardAnalytics, R.string.module_analytics);
        soon(R.id.cardCalendar, R.string.module_calendar);
        soon(R.id.cardFiles, R.string.module_files);
        soon(R.id.cardHelp, R.string.module_help);
    }

    private void soon(int cardId, int nameRes) {
        findViewById(cardId).setOnClickListener(v ->
                Toast.makeText(this,
                        getString(R.string.coming_soon, getString(nameRes)),
                        Toast.LENGTH_SHORT).show());
    }
}
