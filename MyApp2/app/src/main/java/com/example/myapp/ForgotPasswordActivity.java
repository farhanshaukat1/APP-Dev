package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ForgotPasswordActivity extends AppCompatActivity {

    TextInputLayout tilEmail;
    TextInputEditText etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        tilEmail = findViewById(R.id.tilEmail);
        etEmail = findViewById(R.id.etEmail);
        Button btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            tilEmail.setError(null);

            if (email.isEmpty()) {
                tilEmail.setError(getString(R.string.err_empty));
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tilEmail.setError(getString(R.string.err_email));
                return;
            }
            if (!AuthHelper.isEmailRegistered(this, email)) {
                tilEmail.setError(getString(R.string.err_not_found));
                return;
            }

            Toast.makeText(this, R.string.msg_recovery, Toast.LENGTH_SHORT).show();
            Intent i = new Intent(this, ResetPasswordActivity.class);
            i.putExtra(AppConstants.EXTRA_EMAIL, email);
            startActivity(i);
            finish();
        });
    }
}
