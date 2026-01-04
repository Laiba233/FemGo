package com.example.femgoproject;

public class ChatMessage {
    private String message;
    private String timestamp;
    private boolean isSentByUser; // True agar user ne bheja, False agar driver ne bheja    // Constructor
    public ChatMessage(String message, String timestamp, boolean isSentByUser) {
        this.message = message;
        this.timestamp = timestamp;
        this.isSentByUser = isSentByUser;
    }

    // Getters
    public String getMessage() {
        return message;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public boolean isSentByUser() {
        return isSentByUser;
    }
}
