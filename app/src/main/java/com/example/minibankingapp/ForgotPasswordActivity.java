package com.example.minibankingapp;
import android.content.*;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class ForgotPasswordActivity extends AppCompatActivity {
    private boolean verified;
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(48, 96, 48, 48);
        EditText first = new EditText(this), second = new EditText(this);
        Button go = new Button(this);
        first.setHint("Registered email"); first.setInputType(33);
        second.setHint("Confirm new password"); second.setInputType(129); second.setVisibility(8);
        go.setText("Recover password");
        box.addView(first); box.addView(second); box.addView(go); setContentView(box);
        SharedPreferences p = getSharedPreferences("user", MODE_PRIVATE);
        go.setOnClickListener(v -> {
            String a = first.getText().toString().trim();
            if (!verified) {
                if (!Patterns.EMAIL_ADDRESS.matcher(a).matches() || !a.equals(p.getString("email", ""))) { first.setError("Email not found"); return; }
                verified = true; first.setText(""); first.setHint("New password"); first.setInputType(129);
                second.setVisibility(0); go.setText("Reset password");
            } else if (a.length() < 6 || !a.equals(second.getText().toString().trim())) {
                second.setError("Passwords must match, 6+ characters");
            } else {
                p.edit().putString("password", a).apply();
                Toast.makeText(this, "Password changed", Toast.LENGTH_SHORT).show(); finish();
            }
        });
    }
}
