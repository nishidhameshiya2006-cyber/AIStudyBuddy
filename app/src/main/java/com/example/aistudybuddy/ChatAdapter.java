package com.example.aistudybuddy;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/**
 * ChatAdapter
 * RecyclerView Adapter for the chat screen.
 * Displays user messages (right-aligned) and AI messages (left-aligned).
 */
public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {

    private Context context;
    private ArrayList<ChatMessage> messageList;

    // Constructor
    public ChatAdapter(Context context, ArrayList<ChatMessage> messageList) {
        this.context     = context;
        this.messageList = messageList;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the chat item layout
        View view = LayoutInflater.from(context).inflate(R.layout.item_chat_message, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        ChatMessage message = messageList.get(position);

        // Set message text
        holder.textViewMessage.setText(message.getText());

        if (message.isUser()) {
            // USER message: align right, blue background
            holder.textViewMessage.setBackgroundResource(R.drawable.bg_user_message);
            holder.textViewMessage.setGravity(Gravity.END);
            // Align the card to the right
            ViewGroup.MarginLayoutParams params =
                    (ViewGroup.MarginLayoutParams) holder.textViewMessage.getLayoutParams();
            params.leftMargin  = 80;
            params.rightMargin = 8;
            holder.textViewMessage.setLayoutParams(params);
        } else {
            // AI message: align left, gray background
            holder.textViewMessage.setBackgroundResource(R.drawable.bg_ai_message);
            holder.textViewMessage.setGravity(Gravity.START);
            ViewGroup.MarginLayoutParams params =
                    (ViewGroup.MarginLayoutParams) holder.textViewMessage.getLayoutParams();
            params.leftMargin  = 8;
            params.rightMargin = 80;
            holder.textViewMessage.setLayoutParams(params);
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    /**
     * ViewHolder holds references to the views in each list item.
     */
    static class ChatViewHolder extends RecyclerView.ViewHolder {
        TextView textViewMessage;

        ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewMessage = itemView.findViewById(R.id.textViewMessage);
        }
    }
}
