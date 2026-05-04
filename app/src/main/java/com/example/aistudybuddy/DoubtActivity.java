package com.example.aistudybuddy;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * DoubtActivity
 * Users can type their doubts/questions.
 * Clicking "Ask" shows a placeholder response.
 */
public class DoubtActivity extends AppCompatActivity {

    // UI Components
    private EditText editTextDoubt;
    private Button buttonAsk;
    private TextView textViewAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doubt);

        // Link views
        editTextDoubt  = findViewById(R.id.editTextDoubt);
        buttonAsk      = findViewById(R.id.buttonAsk);
        textViewAnswer = findViewById(R.id.textViewAnswer);

        // ASK button click listener
        buttonAsk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String doubt = editTextDoubt.getText().toString().trim();

                if (TextUtils.isEmpty(doubt)) {
                    editTextDoubt.setError("Please type your doubt");
                    editTextDoubt.requestFocus();
                    return;
                }

                // Show the placeholder answer
                textViewAnswer.setText(
                        "✅ Your doubt has been received!\n\n" +
                                "❓ Doubt: " + doubt + "\n\n" +
                                "💡 Answer: The answer to your question will be available soon. " +
                                "Our AI is processing your request. " +
                                "Please check back later or ask your teacher for help!"
                );
                textViewAnswer.setVisibility(View.VISIBLE);
            }
        });
    }
}
