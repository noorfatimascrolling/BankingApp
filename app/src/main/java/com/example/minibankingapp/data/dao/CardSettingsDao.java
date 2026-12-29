package com.example.minibankingapp.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.minibankingapp.data.model.CardSettings;

@Dao
public interface CardSettingsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdate(CardSettings settings);

    @Query("SELECT * FROM card_settings WHERE id = 1")
    LiveData<CardSettings> getSettings();
}
