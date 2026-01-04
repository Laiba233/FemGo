package com.example.femgoproject;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;

public class SafetyTipsActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> tipsList = new ArrayList<>();

    // Retrofit Interface
    interface ApiService {
        @GET("posts")
        Call<List<Post>> getPosts();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history); // Hum History wala layout hi reuse kar sakte hain

        listView = findViewById(R.id.historyListView);
        fetchDataFromAPI();
    }

    private void fetchDataFromAPI() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        apiService.getPosts().enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    for (Post post : response.body()) {
                        tipsList.add("💡 Tip: " + post.getTitle());
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(SafetyTipsActivity.this,
                            android.R.layout.simple_list_item_1, tipsList);
                    listView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                Toast.makeText(SafetyTipsActivity.this, "Network Failure! No internet.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
