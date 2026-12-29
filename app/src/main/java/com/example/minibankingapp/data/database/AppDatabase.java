package com.example.minibankingapp.data.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.minibankingapp.data.dao.CardSettingsDao;
import com.example.minibankingapp.data.dao.GoalDao;
import com.example.minibankingapp.data.dao.TransactionDao;
import com.example.minibankingapp.data.model.CardSettings;
import com.example.minibankingapp.data.model.Goal;
import com.example.minibankingapp.data.model.Transaction;

@Database(entities = {Transaction.class, Goal.class, CardSettings.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;

    public abstract TransactionDao transactionDao();
    public abstract GoalDao goalDao();
    public abstract CardSettingsDao cardSettingsDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    AppDatabase.class, "banking_db")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
