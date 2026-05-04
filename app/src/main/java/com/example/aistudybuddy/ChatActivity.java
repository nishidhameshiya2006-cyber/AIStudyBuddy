package com.example.aistudybuddy;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/**
 * ChatActivity
 * Simulates an AI chat interface.
 * - User types a message and taps Send
 * - A dummy AI reply is shown below each user message
 * - Uses RecyclerView for smooth scrollable chat
 */
public class ChatActivity extends AppCompatActivity {

    // UI Components
    private RecyclerView recyclerViewChat;
    private EditText editTextChatInput;
    private Button buttonSend;

    // Data
    private ArrayList<ChatMessage> messageList;
    private ChatAdapter chatAdapter;

    // Dummy AI responses (cycles through these)
    private final String[] aiReplies = {
            "Great question! Let me think about that... 🤔",
            "That's an interesting topic! Keep studying and you'll master it! 📚",
            "I recommend reviewing your notes on this subject. 📝",
            "Focus on the key concepts and practice regularly! 💪",
            "You're doing great! Break it into smaller parts. 🌟",
            "Try using flashcards for memorization. 🃏",
            "Good luck with your studies! You've got this! 🎯"
    };

    private int replyIndex = 0; // Tracks which reply to show next

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Link views
        recyclerViewChat  = findViewById(R.id.recyclerViewChat);
        editTextChatInput = findViewById(R.id.editTextChatInput);
        buttonSend        = findViewById(R.id.buttonSend);

        // Initialize message list
        messageList = new ArrayList<>();

        // Set up RecyclerView with LinearLayoutManager (vertical list)
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true); // New messages appear at the bottom
        recyclerViewChat.setLayoutManager(layoutManager);

        // Create and attach adapter
        chatAdapter = new ChatAdapter(this, messageList);
        recyclerViewChat.setAdapter(chatAdapter);

        // Add a welcome message from AI when chat opens
        addMessage("Hello! I'm your AI Study Buddy. Ask me anything! 😊", false);

        // SEND button click listener
        buttonSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userInput = editTextChatInput.getText().toString().trim();

                if (TextUtils.isEmpty(userInput)) {
                    return; // Don't send empty messages
                }

                // Add user message to chat
                addMessage(userInput, true);

                // Clear input field
                editTextChatInput.setText("");

                // Add dummy AI reply
                String aiReply = aiReplies[replyIndex % aiReplies.length];
                replyIndex++;
                addMessage(aiReply, false);
            }
        });
    }

    /**
     * Adds a message to the chat list and scrolls to it.
     * @param text    The message text
     * @param isUser  true = user message, false = AI message
     */
    private void addMessage(String text, boolean isUser) {
        messageList.add(new ChatMessage(text, isUser));
        chatAdapter.notifyItemInserted(messageList.size() - 1);
        // Scroll to the newest message
        recyclerViewChat.scrollToPosition(messageList.size() - 1);
    }
}
