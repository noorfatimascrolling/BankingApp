package com.example.minibankingapp.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "card_settings")
public class CardSettings {
    @PrimaryKey
    private int id = 1; // Single card for simplicity
    
    private boolean isFrozen;
    private boolean internationalPayments;
    private double atmLimit;

    public CardSettings(boolean isFrozen, boolean internationalPayments, double atmLimit) {
        this.isFrozen = isFrozen;
        this.internationalPayments = internationalPayments;
        this.atmLimit = atmLimit;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public boolean isFrozen() { return isFrozen; }
    public void setFrozen(boolean frozen) { isFrozen = frozen; }
    public boolean isInternationalPayments() { return internationalPayments; }
    public void setInternationalPayments(boolean internationalPayments) { this.internationalPayments = internationalPayments; }
    public double getAtmLimit() { return atmLimit; }
    public void setAtmLimit(double atmLimit) { this.atmLimit = atmLimit; }
}
