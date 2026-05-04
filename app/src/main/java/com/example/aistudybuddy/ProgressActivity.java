package com.example.aistudybuddy;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * ProgressActivity
 * Displays dummy study progress using ProgressBars and TextViews.
 * In a real app, this data would come from a database.
 */
public class ProgressActivity extends AppCompatActivity {

    // UI Components
    private ProgressBar progressBarTasks;
    private ProgressBar progressBarExams;
    private ProgressBar progressBarStudy;
    private TextView textViewTasksPercent;
    private TextView textViewExamsPercent;
    private TextView textViewStudyPercent;
    private TextView textViewOverall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        // Link views
        progressBarTasks      = findViewById(R.id.progressBarTasks);
        progressBarExams      = findViewById(R.id.progressBarExams);
        progressBarStudy      = findViewById(R.id.progressBarStudy);
        textViewTasksPercent  = findViewById(R.id.textViewTasksPercent);
        textViewExamsPercent  = findViewById(R.id.textViewExamsPercent);
        textViewStudyPercent  = findViewById(R.id.textViewStudyPercent);
        textViewOverall       = findViewById(R.id.textViewOverall);

        // Set dummy progress values
        int tasksProgress = 75;
        int examsProgress = 50;
        int studyProgress = 60;

        progressBarTasks.setProgress(tasksProgress);
        progressBarExams.setProgress(examsProgress);
        progressBarStudy.setProgress(studyProgress);

        textViewTasksPercent.setText(tasksProgress + "%");
        textViewExamsPercent.setText(examsProgress + "%");
        textViewStudyPercent.setText(studyProgress + "%");

        // Calculate overall average
        int overall = (tasksProgress + examsProgress + studyProgress) / 3;
        textViewOverall.setText("Overall Progress: " + overall + "%  🎯");
    }
}
