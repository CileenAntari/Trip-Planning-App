package com.example.tripplanningapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.app.AlertDialog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etSearch;
    private RecyclerView recyclerView;
    private FloatingActionButton fabAdd;
    private TextView tvEmpty;
    private TripTaskAdapter adapter;
    private List<TripTask> allTasks = new ArrayList<>();
    private List<TripTask> filteredTasks = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etSearch = findViewById(R.id.etSearch);
        recyclerView = findViewById(R.id.recyclerViewTasks);
        fabAdd = findViewById(R.id.fabAddTask);
        tvEmpty = findViewById(R.id.tvEmpty);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        allTasks = TaskStorage.loadTasks(this);
        filteredTasks.clear();
        filteredTasks.addAll(allTasks);

        if (allTasks.isEmpty()) {
            allTasks.add(new TripTask("1", "Visit Museum", "Ramallah",
                    "2025-01-01", "Morning", "Culture",
                    true, false, "Buy tickets online"));

            allTasks.add(new TripTask("2", "Lunch", "Birzeit",
                    "2025-01-01", "Afternoon", "Food",
                    false, false, ""));

            allTasks.add(new TripTask("3", "Shopping", "Ramallah",
                    "2025-01-02", "Evening", "Shopping",
                    false, true, "Old town"));

            filteredTasks.clear();
            filteredTasks.addAll(allTasks);

            TaskStorage.saveTasks(this, allTasks);
        }

        adapter = new TripTaskAdapter(filteredTasks, new TripTaskAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(TripTask task) {
                Intent intent = new Intent(MainActivity.this, TripDetailActivity.class);
                intent.putExtra(TripDetailActivity.EXTRA_TASK, task);
                startActivity(intent);
            }

            @Override
            public void onItemLongClick(TripTask task, int position) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Delete activity")
                        .setMessage("Are you sure you want to delete this activity?")
                        .setPositiveButton("Delete", (dialog, which) -> {

                            for (int i = 0; i < allTasks.size(); i++) {
                                if (allTasks.get(i).getId().equals(task.getId())) {
                                    allTasks.remove(i);
                                    break;
                                }
                            }

                            if (position >= 0 && position < filteredTasks.size()) {
                                filteredTasks.remove(position);
                            }

                            TaskStorage.saveTasks(MainActivity.this, allTasks);

                            adapter.notifyItemRemoved(position);
                            updateEmptyView();

                            Toast.makeText(MainActivity.this,
                                    "Activity deleted", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });

        recyclerView.setAdapter(adapter);
        updateEmptyView();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditTaskActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        allTasks = TaskStorage.loadTasks(this);

        String q = etSearch.getText().toString();
        filteredTasks.clear();
        if (q == null || q.trim().isEmpty()) {
            filteredTasks.addAll(allTasks);
        } else {
            String lower = q.toLowerCase();
            for (TripTask t : allTasks) {
                if (t.getActivityName().toLowerCase().contains(lower)
                        || t.getLocation().toLowerCase().contains(lower)) {
                    filteredTasks.add(t);
                }
            }
        }

        adapter.updateList(filteredTasks);
        updateEmptyView();
    }

    private void filterList(String query) {
        filteredTasks.clear();
        if (query == null || query.trim().isEmpty()) {
            filteredTasks.addAll(allTasks);
        } else {
            String lower = query.toLowerCase();
            for (TripTask t : allTasks) {
                if (t.getActivityName().toLowerCase().contains(lower)
                        || t.getLocation().toLowerCase().contains(lower)) {
                    filteredTasks.add(t);
                }
            }
        }
        adapter.notifyDataSetChanged();
        updateEmptyView();
    }

    private void updateEmptyView() {
        if (filteredTasks.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }
}
