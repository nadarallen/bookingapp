package com.example.bookingapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    private static final String PREFS = "auth_prefs";
    private static final String KEY_USER = "user";
    private static final String KEY_PASS = "pass";

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        EditText etNewUser = findViewById(R.id.etNewUsername);
        EditText etNewPass = findViewById(R.id.etNewPassword);
        EditText etConfirm  = findViewById(R.id.etConfirmPassword);
        Button btnRegister  = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String u = etNewUser.getText().toString().trim();
            String p = etNewPass.getText().toString().trim();
            String c = etConfirm.getText().toString().trim();

            if (TextUtils.isEmpty(u) || TextUtils.isEmpty(p) || TextUtils.isEmpty(c)) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!p.equals(c)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save locally (demo only)
            SharedPreferences sp = getSharedPreferences(PREFS, MODE_PRIVATE);
            sp.edit()
                    .putString(KEY_USER, u)
                    .putString(KEY_PASS, p)
                    .apply();

            Toast.makeText(this, "Registered! You can log in now.", Toast.LENGTH_SHORT).show();
            finish(); // go back to login screen
        });
    }
}
