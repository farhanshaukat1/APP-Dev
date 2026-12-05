package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {

    TextInputLayout tilName, tilEmail, tilPassword, tilConfirm;
    TextInputEditText etName, etEmail, etPassword, etConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        tilName = findViewById(R.id.tilName);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirm = findViewById(R.id.tilConfirm);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirm = findViewById(R.id.etConfirm);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvBack = findViewById(R.id.tvBackToLogin);

        btnRegister.setOnClickListener(v -> validateAndRegister());
        tvBack.setOnClickListener(v -> finish());
    }

    private void validateAndRegister() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString();
        String confirm = etConfirm.getText().toString();
        boolean valid = true;

        tilName.setError(null);
        tilEmail.setError(null);
        tilPassword.setError(null);
        tilConfirm.setError(null);

        if (name.isEmpty()) {
            tilName.setError(getString(R.string.err_empty));
            valid = false;
        } else if (name.length() < 2) {
            tilName.setError(getString(R.string.err_name_len));
            valid = false;
        }

        if (email.isEmpty()) {
            tilEmail.setError(getString(R.string.err_empty));
            valid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError(getString(R.string.err_email));
            valid = false;
        } else if (email.equalsIgnoreCase(AppConstants.DEMO_EMAIL)) {
            tilEmail.setError(getString(R.string.err_email_taken));
            valid = false;
        }

        if (pass.isEmpty()) {
            tilPassword.setError(getString(R.string.err_empty));
            valid = false;
        } else if (pass.length() < AppConstants.MIN_PASSWORD_LENGTH) {
            tilPassword.setError(getString(R.string.err_pass_len));
            valid = false;
        }

        if (confirm.isEmpty()) {
            tilConfirm.setError(getString(R.string.err_empty));
            valid = false;
        } else if (!confirm.equals(pass)) {
            tilConfirm.setError(getString(R.string.err_match));
            valid = false;
        }

        if (!valid) return;

        AuthHelper.register(this, name, email, pass);
        Toast.makeText(this, R.string.msg_registered, Toast.LENGTH_SHORT).show();

        Intent i = new Intent(this, LoginActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(i);
        finish();
    }
}
