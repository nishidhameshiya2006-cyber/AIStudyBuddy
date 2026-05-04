package com.example.aistudybuddy;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * StudyPlanActivity
 * A simple daily planner.
 * User can write their study plan and save it.
 * The saved plan is displayed below the input.
 */
public class StudyPlanActivity extends AppCompatActivity {

    // UI Components
    private EditText editTextPlan;
    private Button buttonSavePlan;
    private TextView textViewSavedPlan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study_plan);

        // Link views
        editTextPlan     = findViewById(R.id.editTextPlan);
        buttonSavePlan   = findViewById(R.id.buttonSavePlan);
        textViewSavedPlan = findViewById(R.id.textViewSavedPlan);

        // SAVE PLAN button click listener
        buttonSavePlan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String plan = editTextPlan.getText().toString().trim();

                if (TextUtils.isEmpty(plan)) {
                    editTextPlan.setError("Please write your study plan");
                    editTextPlan.requestFocus();
                    return;
                }

                // Display the saved plan below the input
                textViewSavedPlan.setText("📋 Today's Plan:\n\n" + plan);
                textViewSavedPlan.setVisibility(View.VISIBLE);

                Toast.makeText(StudyPlanActivity.this,
                        "Study plan saved!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
