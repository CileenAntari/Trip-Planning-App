package com.example.tripplanningapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class TripDetailActivity extends AppCompatActivity {

    public static final String EXTRA_TASK = "extra_task";

    private TripTask task;
    private String taskId;

    private ImageView imgCategory;
    private TextView tvActivity, tvLocation, tvDate,
            tvPartOfDay, tvCategory, tvImportant,
            tvCompleted, tvNotes;
    private MaterialButton btnEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_detail);

        imgCategory  = findViewById(R.id.imgDetailCategory);
        tvActivity   = findViewById(R.id.tvDetailActivityName);
        tvLocation   = findViewById(R.id.tvDetailLocation);
        tvDate       = findViewById(R.id.tvDetailDate);
        tvPartOfDay  = findViewById(R.id.tvDetailPartOfDay);
        tvCategory   = findViewById(R.id.tvDetailCategory);
        tvImportant  = findViewById(R.id.tvDetailImportant);
        tvCompleted  = findViewById(R.id.tvDetailCompleted);
        tvNotes      = findViewById(R.id.tvDetailNotes);
        btnEdit      = findViewById(R.id.btnEditTrip);

        task = (TripTask) getIntent().getSerializableExtra(EXTRA_TASK);
        if (task == null) {
            finish();
            return;
        }
        taskId = task.getId();
        updateUI(task);

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(TripDetailActivity.this, AddEditTaskActivity.class);
            intent.putExtra(EXTRA_TASK, task);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<TripTask> tasks = TaskStorage.loadTasks(this);
        for (TripTask t : tasks) {
            if (t.getId().equals(taskId)) {
                task = t;
                updateUI(task);
                break;
            }
        }
    }

    private void updateUI(TripTask t) {
        tvActivity.setText(t.getActivityName());
        tvLocation.setText(t.getLocation());
        tvDate.setText(t.getDate());
        tvPartOfDay.setText(t.getPartOfDay());
        tvCategory.setText(t.getCategory());
        tvImportant.setText(t.isImportant() ? "Yes" : "No");
        tvCompleted.setText(t.isCompleted() ? "Yes" : "No");
        tvNotes.setText(t.getNotes());

        String cat = t.getCategory();
        int resId;
        if ("Food".equals(cat)) {
            resId = R.drawable.food;
        } else if ("Shopping".equals(cat)) {
            resId = R.drawable.shopping;
        } else if ("Nature".equals(cat)) {
            resId = R.drawable.nature;
        } else {
            resId = R.drawable.culture;
        }
        imgCategory.setImageResource(resId);
    }
}
