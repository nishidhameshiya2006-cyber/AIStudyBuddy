package com.example.aistudybuddy;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

/**
 * SplashActivity
 * This is the first screen shown when the app launches.
 * It displays the app name/logo for 2 seconds, then opens LoginActivity.
 */
public class SplashActivity extends AppCompatActivity {

    // Delay in milliseconds before navigating to LoginActivity
    private static final int SPLASH_DELAY = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // After SPLASH_DELAY milliseconds, open LoginActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Navigate to LoginActivity
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);

                // Close SplashActivity so user cannot go back to it
                finish();
            }
        }, SPLASH_DELAY);
    }
}
