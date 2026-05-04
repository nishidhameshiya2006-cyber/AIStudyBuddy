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
 * TaskActivity
 * Allows users to add tasks and view them in a list.
 * - Uses ArrayList to store tasks
 * - ListView updates instantly after adding
 */
public class TaskActivity extends AppCompatActivity {

    // UI Components
    private EditText editTextTask;
    private Button buttonAddTask;
    private ListView listViewTasks;

    // Data
    private ArrayList<String> taskList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);

        // Link views to XML IDs
        editTextTask   = findViewById(R.id.editTextTask);
        buttonAddTask  = findViewById(R.id.buttonAddTask);
        listViewTasks  = findViewById(R.id.listViewTasks);

        // Initialize the task list (ArrayList)
        taskList = new ArrayList<>();

        // Create adapter to connect ArrayList → ListView
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1, // Built-in Android list item layout
                taskList
        );

        // Set the adapter on the ListView
        listViewTasks.setAdapter(adapter);

        // ADD TASK button click listener
        buttonAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String task = editTextTask.getText().toString().trim();

                // Validate: don't add empty tasks
                if (TextUtils.isEmpty(task)) {
                    editTextTask.setError("Please enter a task");
                    editTextTask.requestFocus();
                    return;
                }

                // Add task to the list
                taskList.add(task);

                // Notify adapter that data has changed → ListView refreshes instantly
                adapter.notifyDataSetChanged();

                // Clear the input field for next entry
                editTextTask.setText("");

                Toast.makeText(TaskActivity.this, "Task added!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
