package com.example.minibankingapp.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "goals")
public class Goal {
    @PrimaryKey(autoGenerate = true)
    private int id;
    
    private String title;
    private double targetAmount;
    private double savedAmount;
    private String icon; // Icon name or resource string

    public Goal(String title, double targetAmount, double savedAmount, String icon) {
        this.title = title;
        this.targetAmount = targetAmount;
        this.savedAmount = savedAmount;
        this.icon = icon;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public double getTargetAmount() { return targetAmount; }
    public double getSavedAmount() { return savedAmount; }
    public String getIcon() { return icon; }
    
    public int getProgress() {
        if (targetAmount == 0) return 0;
        return (int) ((savedAmount / targetAmount) * 100);
    }
}
