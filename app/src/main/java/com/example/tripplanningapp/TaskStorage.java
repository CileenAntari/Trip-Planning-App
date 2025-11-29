package com.example.tripplanningapp;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class TaskStorage {

    private static final String PREFS_NAME = "trip_tasks_prefs";
    private static final String KEY_TASKS = "tasks_json";

    public static List<TripTask> loadTasks(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_TASKS, null);

        if (json == null || json.isEmpty()) {
            return new ArrayList<>();
        }

        Gson gson = new Gson();
        Type listType = new TypeToken<ArrayList<TripTask>>(){}.getType();
        List<TripTask> list = gson.fromJson(json, listType);
        if (list == null) {
            list = new ArrayList<>();
        }
        return list;
    }

    public static void saveTasks(Context context, List<TripTask> tasks) {
        Gson gson = new Gson();
        String json = gson.toJson(tasks);

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_TASKS, json).apply();
    }
}
