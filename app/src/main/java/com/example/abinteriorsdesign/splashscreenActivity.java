package com.example.abinteriorsdesign;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class splashscreenActivity extends AppCompatActivity {

    ImageView ivSplashAppLogo;
    TextView tvSplashAppName, tvSplashAppCaption;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splashscreen);

        ivSplashAppLogo = findViewById(R.id.ivSplashAppLogo);
        tvSplashAppName = findViewById(R.id.tvSplashAppName);
        tvSplashAppCaption = findViewById(R.id.tvSplashAppCaption);

        Handler h = new Handler();
        h.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i = new Intent(splashscreenActivity.this, OnboardingActivity.class);
                startActivity(i);
                finish();
            }
        }, 3000);
    }
}