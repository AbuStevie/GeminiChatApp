package ofir.vander.geminichatapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText input;
    Button sendBtn;
    RecyclerView recycler;

    ArrayList<ChatMessage> messages;
    ChatAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input = findViewById(R.id.inputText);
        sendBtn = findViewById(R.id.sendBtn);
        recycler = findViewById(R.id.recycler);

        messages = new ArrayList<>();
        adapter = new ChatAdapter(messages);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        sendBtn.setOnClickListener(v -> {
            String prompt = input.getText().toString();

            messages.add(new ChatMessage(prompt, true));
            adapter.notifyItemInserted(messages.size() - 1);
            recycler.scrollToPosition(messages.size() - 1);

            input.setText("");

            GeminiManager.ask(prompt, new GeminiCallback() {
                @Override
                public void onResponse(String text) {
                    messages.add(new ChatMessage(text, false));
                    adapter.notifyItemInserted(messages.size() - 1);
                    recycler.scrollToPosition(messages.size() - 1);
                }

                @Override
                public void onError(String error) {
                    messages.add(new ChatMessage("שגיאה: " + error, false));
                    adapter.notifyItemInserted(messages.size() - 1);
                }
            });
        });
    }
}
