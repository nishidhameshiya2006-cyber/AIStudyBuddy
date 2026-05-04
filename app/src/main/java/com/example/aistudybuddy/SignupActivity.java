package com.example.aistudybuddy;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * SignupActivity
 * Handles new user registration.
 * - Signup button returns to LoginActivity
 * - Already have account text → back to LoginActivity
 */
public class SignupActivity extends AppCompatActivity {

    // UI Components
    private EditText editTextName;
    private EditText editTextEmail;
    private EditText editTextPassword;
    private Button buttonSignup;
    private TextView textViewLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Link Java variables to XML views
        editTextName     = findViewById(R.id.editTextName);
        editTextEmail    = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonSignup     = findViewById(R.id.buttonSignup);
        textViewLogin    = findViewById(R.id.textViewLogin);

        // SIGNUP button click listener
        buttonSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name     = editTextName.getText().toString().trim();
                String email    = editTextEmail.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                // Validate all fields
                if (TextUtils.isEmpty(name)) {
                    editTextName.setError("Please enter your name");
                    editTextName.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(email)) {
                    editTextEmail.setError("Please enter your email");
                    editTextEmail.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    editTextPassword.setError("Please enter a password");
                    editTextPassword.requestFocus();
                    return;
                }
                if (password.length() < 6) {
                    editTextPassword.setError("Password must be at least 6 characters");
                    editTextPassword.requestFocus();
                    return;
                }

                // Account "created" — show confirmation and go back to Login
                Toast.makeText(SignupActivity.this,
                        "Account created! Please login.", Toast.LENGTH_SHORT).show();

                // Navigate back to LoginActivity
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // Clear backstack
                startActivity(intent);
                finish();
            }
        });

        // "Already have account?" text → go back to Login
        textViewLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Just close SignupActivity to reveal LoginActivity
            }
        });
    }
}
