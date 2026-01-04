package com.example.femgoproject;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.EditText;import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChatActivity extends AppCompatActivity {

    private ImageView imgBack;
    private TextView tvChatTitle;
    private EditText etMessage;
    private ImageView btnSendMessage;

    // *** NAYI CHEEZEIN YAHAN ADD KI GAYI HAIN ***
    private RecyclerView chatRecyclerView;
    private ChatAdapter chatAdapter;
    private List<ChatMessage> messageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Views ko find karna
        imgBack = findViewById(R.id.imgBack);
        tvChatTitle = findViewById(R.id.tvChatTitle);
        etMessage = findViewById(R.id.etMessage);
        btnSendMessage = findViewById(R.id.btnSendMessage);

        // *** RECYCLERVIEW KO FIND KARNA ***
        chatRecyclerView = findViewById(R.id.chatRecyclerView);

        // Driver ka naam get karna
        String driverName = getIntent().getStringExtra("DRIVER_NAME");
        if (driverName != null && !driverName.isEmpty()) {
            tvChatTitle.setText("Chat with " + driverName);
        }

        // --- PROFESSIONAL CHAT SETUP ---
        setupChat();

        // --- LISTENERS ---
        imgBack.setOnClickListener(v -> finish());
        btnSendMessage.setOnClickListener(v -> sendMessage());
    }

    private void setupChat() {
        // 1. Message ki list initialize karna
        messageList = new ArrayList<>();

        // 2. Naya ChatAdapter banana
        chatAdapter = new ChatAdapter(messageList);

        // 3. RecyclerView ka LayoutManager set karna
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        chatRecyclerView.setLayoutManager(layoutManager);

        // 4. RecyclerView ko Adapter ke sath jorna
        chatRecyclerView.setAdapter(chatAdapter);

        // 5. Test karne ke liye kuch dummy messages add karna
        loadDummyMessages();
    }

    private void sendMessage() {
        String messageText = etMessage.getText().toString().trim();
        if (!messageText.isEmpty()) {
            // Naya message add karna
            String currentTime = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
            ChatMessage newMessage = new ChatMessage(messageText, currentTime, true); // true matlab user ne bheja
            messageList.add(newMessage);

            // Adapter ko batana ke data change hua hai
            chatAdapter.notifyItemInserted(messageList.size() - 1);

            // Screen ko aakhri message tak scroll karna
            chatRecyclerView.scrollToPosition(messageList.size() - 1);

            // Message box khali karna
            etMessage.setText("");
        } else {
            Toast.makeText(this, "Please type a message", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadDummyMessages() {
        // Yeh farzi messages hain taake screen khali na lage
        messageList.add(new ChatMessage("Hi, I am on my way.", "10:00 AM", false)); // Driver ka message
        messageList.add(new ChatMessage("Okay, how long will it take?", "10:01 AM", true)); // User ka message
        messageList.add(new ChatMessage("Around 5 minutes.", "10:01 AM", false)); // Driver ka message
        messageList.add(new ChatMessage("Great, see you soon.", "10:02 AM", true)); // User ka message

        // Adapter ko batana ke data add ho gaya hai
        chatAdapter.notifyDataSetChanged();
    }
}
