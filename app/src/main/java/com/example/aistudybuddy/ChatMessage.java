package com.example.aistudybuddy;

/**
 * ChatMessage
 * Simple data model representing a single chat message.
 * Each message has:
 *  - text: the message content
 *  - isUser: true if sent by user, false if sent by AI
 */
public class ChatMessage {

    private String text;
    private boolean isUser; // true = user message, false = AI message

    // Constructor
    public ChatMessage(String text, boolean isUser) {
        this.text   = text;
        this.isUser = isUser;
    }

    // Getter for message text
    public String getText() {
        return text;
    }

    // Getter: is this a user message?
    public boolean isUser() {
        return isUser;
    }
}
