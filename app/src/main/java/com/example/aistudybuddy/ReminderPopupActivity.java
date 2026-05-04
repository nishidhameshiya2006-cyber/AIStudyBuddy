package com.example.aistudybuddy;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * ReminderPopupActivity
 * A dialog-style popup that reminds the user to study.
 * Uses a Dialog theme (set in AndroidManifest.xml).
 * Close button dismisses the popup.
 */
public class ReminderPopupActivity extends AppCompatActivity {

    // UI Components
    private TextView textViewReminderMessage;
    private Button buttonClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder_popup);

        // Link views
        textViewReminderMessage = findViewById(R.id.textViewReminderMessage);
        buttonClose             = findViewById(R.id.buttonClose);

        // Set reminder message
        textViewReminderMessage.setText(
                "⏰ Study Reminder!\n\n" +
                        "Don't forget to complete today's study goals.\n\n" +
                        "📚 Review your notes\n" +
                        "✅ Complete pending tasks\n" +
                        "🎯 Practice past questions\n\n" +
                        "You're doing great — keep it up!"
        );

        // CLOSE button dismisses this popup
        buttonClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Close the popup / dialog
            }
        });
    }
}
