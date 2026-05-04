package com.example.aistudybuddy;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/**
 * ExamActivity
 * Users can add upcoming exams with a name and date.
 * Exams are displayed in a ListView instantly after adding.
 */
public class ExamActivity extends AppCompatActivity {

    // UI Components
    private EditText editTextExamName;
    private EditText editTextExamDate;
    private Button buttonAddExam;
    private ListView listViewExams;

    // Data
    private ArrayList<String> examList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam);

        // Link views to XML IDs
        editTextExamName = findViewById(R.id.editTextExamName);
        editTextExamDate = findViewById(R.id.editTextExamDate);
        buttonAddExam    = findViewById(R.id.buttonAddExam);
        listViewExams    = findViewById(R.id.listViewExams);

        // Initialize exam list
        examList = new ArrayList<>();

        // Create adapter
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                examList
        );

        listViewExams.setAdapter(adapter);

        // ADD EXAM button click listener
        buttonAddExam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String examName = editTextExamName.getText().toString().trim();
                String examDate = editTextExamDate.getText().toString().trim();

                // Validate fields
                if (TextUtils.isEmpty(examName)) {
                    editTextExamName.setError("Please enter exam name");
                    editTextExamName.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(examDate)) {
                    editTextExamDate.setError("Please enter exam date");
                    editTextExamDate.requestFocus();
                    return;
                }

                // Format: "Math Exam — 25 Dec 2025"
                String examEntry = examName + " — " + examDate;
                examList.add(examEntry);

                // Refresh ListView
                adapter.notifyDataSetChanged();

                // Clear inputs
                editTextExamName.setText("");
                editTextExamDate.setText("");

                Toast.makeText(ExamActivity.this, "Exam added!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
