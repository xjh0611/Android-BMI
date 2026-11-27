package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecyclerDemoActivity extends AppCompatActivity {
    private final List<SimpleItem> items = new ArrayList<>();
    private SimpleItemAdapter adapter;
    private TextView status;
    private int nextNumber = 1;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_example);
        setTitle(R.string.component_recycler_title);
        status = findViewById(R.id.componentsListStatus);
        RecyclerView recycler = findViewById(R.id.componentsRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SimpleItemAdapter(new SimpleItemAdapter.Listener() {
            @Override public void onClick(SimpleItem item, int position) {
                Toast.makeText(RecyclerDemoActivity.this,
                        getString(R.string.component_item_clicked, position + 1, item.title),
                        Toast.LENGTH_SHORT).show();
            }
            @Override public void onLongClick(SimpleItem item, int position) {
                if (position >= 0 && position < items.size()) {
                    items.remove(position);
                    render();
                }
            }
        });
        recycler.setAdapter(adapter);
        if (savedInstanceState == null) {
            for (int i = 0; i < 4; i++) addItem();
        } else {
            ArrayList<String> titles = savedInstanceState.getStringArrayList("titles");
            ArrayList<String> subtitles = savedInstanceState.getStringArrayList("subtitles");
            if (titles != null && subtitles != null) {
                for (int i = 0; i < Math.min(titles.size(), subtitles.size()); i++) {
                    items.add(new SimpleItem(titles.get(i), subtitles.get(i)));
                }
            }
            nextNumber = savedInstanceState.getInt("next_number", items.size() + 1);
        }
        findViewById(R.id.componentsAddItem).setOnClickListener(v -> { addItem(); render(); });
        render();
    }
    private void addItem() {
        items.add(new SimpleItem(getString(R.string.component_item_title, nextNumber++),
                getString(R.string.component_item_subtitle)));
    }
    private void render() {
        adapter.submitItems(items);
        status.setText(getString(R.string.component_item_count, items.size()));
    }
    @Override protected void onSaveInstanceState(@NonNull Bundle outState) {
        ArrayList<String> titles = new ArrayList<>(), subtitles = new ArrayList<>();
        for (SimpleItem item : items) { titles.add(item.title); subtitles.add(item.subtitle); }
        outState.putStringArrayList("titles", titles);
        outState.putStringArrayList("subtitles", subtitles);
        outState.putInt("next_number", nextNumber);
        super.onSaveInstanceState(outState);
    }
}
