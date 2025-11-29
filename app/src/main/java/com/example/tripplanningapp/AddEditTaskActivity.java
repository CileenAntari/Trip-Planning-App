package com.example.tripplanningapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;

import java.util.Calendar;
import java.util.List;

public class AddEditTaskActivity extends AppCompatActivity {

    private EditText etActivityName, etLocation, etDate, etNotes;
    private RadioGroup rgPartOfDay, rgCategory;
    private RadioButton rbMorning, rbAfternoon, rbEvening;
    private RadioButton rbCulture, rbFood, rbShopping, rbNature;
    private CheckBox cbImportant;
    private Switch swCompleted;
    private Button btnCancel, btnSave;

    private TripTask editingTask = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_task);

        etActivityName = findViewById(R.id.etActivityName);
        etLocation     = findViewById(R.id.etLocation);
        etDate         = findViewById(R.id.etDate);
        etNotes        = findViewById(R.id.etNotes);

        rgPartOfDay    = findViewById(R.id.rgPartOfDay);
        rgCategory     = findViewById(R.id.rgCategory);

        rbMorning      = findViewById(R.id.rbMorning);
        rbAfternoon    = findViewById(R.id.rbAfternoon);
        rbEvening      = findViewById(R.id.rbEvening);

        rbCulture      = findViewById(R.id.rbCulture);
        rbFood         = findViewById(R.id.rbFood);
        rbShopping     = findViewById(R.id.rbShopping);
        rbNature       = findViewById(R.id.rbNature);

        cbImportant    = findViewById(R.id.cbImportant);
        swCompleted    = findViewById(R.id.swCompleted);

        btnCancel      = findViewById(R.id.btnCancel);
        btnSave        = findViewById(R.id.btnSave);

        // DatePicker
        etDate.setOnClickListener(v -> showDatePicker());

        editingTask = (TripTask) getIntent()
                .getSerializableExtra(TripDetailActivity.EXTRA_TASK);

        if (editingTask != null) {
            fillFieldsForEdit(editingTask);
        }

        btnCancel.setOnClickListener(v -> finish());
        btnSave.setOnClickListener(this::onSaveClicked);
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year  = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day   = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (DatePicker view, int y, int m, int d) -> {
                    String mm = (m + 1) < 10 ? "0" + (m + 1) : String.valueOf(m + 1);
                    String dd = d < 10 ? "0" + d : String.valueOf(d);
                    etDate.setText(y + "-" + mm + "-" + dd);
                },
                year, month, day
        );
        dialog.show();
    }

    private void fillFieldsForEdit(TripTask task) {
        etActivityName.setText(task.getActivityName());
        etLocation.setText(task.getLocation());
        etDate.setText(task.getDate());
        etNotes.setText(task.getNotes());

        String pod = task.getPartOfDay();
        if ("Morning".equals(pod)) {
            rbMorning.setChecked(true);
        } else if ("Afternoon".equals(pod)) {
            rbAfternoon.setChecked(true);
        } else if ("Evening".equals(pod)) {
            rbEvening.setChecked(true);
        }

        String cat = task.getCategory();
        if ("Culture".equals(cat)) {
            rbCulture.setChecked(true);
        } else if ("Food".equals(cat)) {
            rbFood.setChecked(true);
        } else if ("Shopping".equals(cat)) {
            rbShopping.setChecked(true);
        } else if ("Nature".equals(cat)) {
            rbNature.setChecked(true);
        }

        cbImportant.setChecked(task.isImportant());
        swCompleted.setChecked(task.isCompleted());
    }

    private void onSaveClicked(View v) {
        String name     = etActivityName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String date     = etDate.getText().toString().trim();
        String notes    = etNotes.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter activity name", Toast.LENGTH_SHORT).show();
            return;
        }

        String partOfDay = "";
        int podId = rgPartOfDay.getCheckedRadioButtonId();
        if (podId == R.id.rbMorning)      partOfDay = "Morning";
        else if (podId == R.id.rbAfternoon) partOfDay = "Afternoon";
        else if (podId == R.id.rbEvening)   partOfDay = "Evening";

        String category = "";
        int catId = rgCategory.getCheckedRadioButtonId();
        if (catId == R.id.rbCulture)       category = "Culture";
        else if (catId == R.id.rbFood)     category = "Food";
        else if (catId == R.id.rbShopping) category = "Shopping";
        else if (catId == R.id.rbNature)   category = "Nature";

        boolean important = cbImportant.isChecked();
        boolean completed = swCompleted.isChecked();

        List<TripTask> tasks = TaskStorage.loadTasks(this);

        if (editingTask == null) {
            String newId = String.valueOf(System.currentTimeMillis());
            TripTask newTask = new TripTask(
                    newId,
                    name,
                    location,
                    date,
                    partOfDay,
                    category,
                    important,
                    completed,
                    notes
            );
            tasks.add(newTask);
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getId().equals(editingTask.getId())) {
                    TripTask t = tasks.get(i);
                    t.setActivityName(name);
                    t.setLocation(location);
                    t.setDate(date);
                    t.setPartOfDay(partOfDay);
                    t.setCategory(category);
                    t.setImportant(important);
                    t.setCompleted(completed);
                    t.setNotes(notes);
                    break;
                }
            }
        }

        TaskStorage.saveTasks(this, tasks);
        Toast.makeText(this, "Activity saved", Toast.LENGTH_SHORT).show();
        finish();
    }
}
