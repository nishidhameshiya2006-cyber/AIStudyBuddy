package com.example.aistudybuddy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity — The Dashboard
 * Central hub of the app. All features are accessible from here.
 * Each button navigates to its corresponding Activity.
 */
public class MainActivity extends AppCompatActivity {

    // Dashboard Buttons
    private Button buttonTasks;
    private Button buttonExams;
    private Button buttonStudyPlan;
    private Button buttonChat;
    private Button buttonProgress;
    private Button buttonDoubts;
    private Button buttonReminder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link all buttons to their XML IDs
        buttonTasks     = findViewById(R.id.buttonTasks);
        buttonExams     = findViewById(R.id.buttonExams);
        buttonStudyPlan = findViewById(R.id.buttonStudyPlan);
        buttonChat      = findViewById(R.id.buttonChat);
        buttonProgress  = findViewById(R.id.buttonProgress);
        buttonDoubts    = findViewById(R.id.buttonDoubts);
        buttonReminder  = findViewById(R.id.buttonReminder);

        // TASKS button
        buttonTasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, TaskActivity.class));
            }
        });

        // EXAMS button
        buttonExams.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ExamActivity.class));
            }
        });

        // STUDY PLAN button
        buttonStudyPlan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, StudyPlanActivity.class));
            }
        });

        // CHAT button
        buttonChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ChatActivity.class));
            }
        });

        // PROGRESS button
        buttonProgress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ProgressActivity.class));
            }
        });

        // DOUBTS button
        buttonDoubts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, DoubtActivity.class));
            }
        });

        // REMINDER POPUP button
        buttonReminder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ReminderPopupActivity.class));
            }
        });
    }
}
