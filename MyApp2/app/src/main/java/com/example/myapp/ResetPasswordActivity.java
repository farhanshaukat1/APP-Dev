package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ResetPasswordActivity extends AppCompatActivity {

    TextInputLayout tilNew, tilConfirm;
    TextInputEditText etNew, etConfirm;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        email = getIntent().getStringExtra(AppConstants.EXTRA_EMAIL);
        if (email == null) {   // opened without an email, nothing to reset
            finish();
            return;
        }

        tilNew = findViewById(R.id.tilNew);
        tilConfirm = findViewById(R.id.tilConfirm);
        etNew = findViewById(R.id.etNew);
        etConfirm = findViewById(R.id.etConfirm);
        Button btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(v -> {
            String p1 = etNew.getText().toString();
            String p2 = etConfirm.getText().toString();
            boolean valid = true;

            tilNew.setError(null);
            tilConfirm.setError(null);

            if (p1.isEmpty()) {
                tilNew.setError(getString(R.string.err_empty));
                valid = false;
            } else if (p1.length() < AppConstants.MIN_PASSWORD_LENGTH) {
                tilNew.setError(getString(R.string.err_pass_len));
                valid = false;
            }

            if (p2.isEmpty()) {
                tilConfirm.setError(getString(R.string.err_empty));
                valid = false;
            } else if (!p2.equals(p1)) {
                tilConfirm.setError(getString(R.string.err_match));
                valid = false;
            }

            if (!valid) return;

            AuthHelper.resetPassword(this, email, p1);
            Toast.makeText(this, R.string.msg_reset_done, Toast.LENGTH_SHORT).show();

            Intent i = new Intent(this, LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }
}
