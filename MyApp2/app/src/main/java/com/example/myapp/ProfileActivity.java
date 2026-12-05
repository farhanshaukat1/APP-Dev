package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        String name = AuthHelper.getName(this);

        TextView tvAvatar = findViewById(R.id.tvAvatar);
        TextView tvHeaderName = findViewById(R.id.tvHeaderName);
        TextView tvName = findViewById(R.id.tvName);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvRole = findViewById(R.id.tvRole);
        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnLogout = findViewById(R.id.btnLogout);

        // Avatar shows the first initial of the name
        tvAvatar.setText(name.isEmpty() ? "?" : name.substring(0, 1).toUpperCase());
        tvHeaderName.setText(name);
        tvName.setText(name);
        tvEmail.setText(AuthHelper.getEmail(this));
        tvRole.setText(AuthHelper.getRole(this));

        btnEdit.setOnClickListener(v ->
                Toast.makeText(this, R.string.msg_edit_simulated, Toast.LENGTH_SHORT).show());

        btnLogout.setOnClickListener(v ->
                new MaterialAlertDialogBuilder(this)
                        .setTitle(R.string.logout_title)
                        .setMessage(R.string.logout_message)
                        .setPositiveButton(R.string.yes, (d, w) -> {
                            AuthHelper.logout(this);
                            Intent i = new Intent(this, LoginActivity.class);
                            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(i);
                        })
                        .setNegativeButton(R.string.cancel, null)
                        .show());
    }
}
