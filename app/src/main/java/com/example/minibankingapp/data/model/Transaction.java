package com.example.minibankingapp.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "transactions")
public class Transaction {
    @PrimaryKey(autoGenerate = true)
    private int id;
    
    private String title;
    private double amount;
    private String category;
    private long date;
    private String type; // "INCOME" or "EXPENSE"

    public Transaction(String title, double amount, String category, long date, String type) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.type = type;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public long getDate() { return date; }
    public String getType() { return type; }
}
