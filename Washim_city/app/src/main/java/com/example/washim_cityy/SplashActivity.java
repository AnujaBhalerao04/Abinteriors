package com.example.washim_cityy;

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

public class SplashActivity extends AppCompatActivity {
    ImageView ivLoginLogo;
    TextView tvSplashAppName,tvSplashSlogan;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_activity);

        ivLoginLogo = findViewById(R.id.ivLoginLogo);
        tvSplashAppName = findViewById(R.id.tvSplashAppName);
        tvSplashSlogan = findViewById(R.id.tvSplashSlogan);

            Handler h = new Handler();
            h.postDelayed(new Runnable() {
                @Override
                public void run()
                {
                    Intent i = new Intent(SplashActivity.this,LoginActivity.class);
                    startActivity(i);
                    finish();
                }
            }, 3000);
        }
    }