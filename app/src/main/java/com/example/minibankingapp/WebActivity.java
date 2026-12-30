package com.example.minibankingapp;
import android.content.*;
import android.os.Bundle;
import android.webkit.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class WebActivity extends AppCompatActivity {
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setFitsSystemWindows(true);
        EditText url = new EditText(this); url.setSingleLine(); url.setText("https://www.wikipedia.org");
        Button go = new Button(this); go.setText("Go");
        WebView web = new WebView(this); web.setWebViewClient(new WebViewClient()); web.getSettings().setJavaScriptEnabled(true);
        go.setOnClickListener(v -> { String u = url.getText().toString().trim(); web.loadUrl(u.startsWith("http") ? u : "https://" + u); });
        box.addView(url); box.addView(go); box.addView(web, new LinearLayout.LayoutParams(-1, -1)); setContentView(box);
        go.performClick();
    }
}
