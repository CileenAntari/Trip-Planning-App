package com.example.tripplanningapp;

import java.io.Serializable;

public class TripTask implements Serializable {

    private String id;
    private String activityName;
    private String location;
    private String date;
    private String partOfDay;    // Morning / Afternoon / Evening
    private String category;     // Culture / Food / Shopping / Nature
    private boolean important;
    private boolean completed;
    private String notes;

    public TripTask(String id, String activityName, String location,
                    String date, String partOfDay, String category,
                    boolean important, boolean completed, String notes) {
        this.id = id;
        this.activityName = activityName;
        this.location = location;
        this.date = date;
        this.partOfDay = partOfDay;
        this.category = category;
        this.important = important;
        this.completed = completed;
        this.notes = notes;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getActivityName() { return activityName; }
    public void setActivityName(String activityName) { this.activityName = activityName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getPartOfDay() { return partOfDay; }
    public void setPartOfDay(String partOfDay) { this.partOfDay = partOfDay; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isImportant() { return important; }
    public void setImportant(boolean important) { this.important = important; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
