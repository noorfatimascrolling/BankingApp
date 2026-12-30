package com.example.minibankingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class SignupActivity extends AppCompatActivity {
    private TextInputEditText etName, etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email_signup);
        etPassword = findViewById(R.id.et_password_signup);
        MaterialButton btnSignup = findViewById(R.id.btn_signup);
        TextView tvLoginLink = findViewById(R.id.tv_login_link);

        btnSignup.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() || password.length() < 6) {
                Toast.makeText(this, "Use a valid email and 6+ character password", Toast.LENGTH_SHORT).show();
                return;
            }
            android.content.SharedPreferences old = getSharedPreferences("user", MODE_PRIVATE);
            if (!email.equals(old.getString("email", ""))) {
                // A different person is signing up, so remove the previous user's records
                new Thread(() -> com.example.minibankingapp.data.database.AppDatabase.getInstance(this).clearAllTables()).start();
            }
            old.edit().putString("name", name).putString("email", email).putString("password", password).apply();
            Toast.makeText(SignupActivity.this, "Account Created (Demo)", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(SignupActivity.this, MainActivity.class));
            finish();
        });

        tvLoginLink.setOnClickListener(v -> {
            finish();
        });
    }
}
