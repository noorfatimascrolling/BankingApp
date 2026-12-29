package com.example.minibankingapp.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.minibankingapp.data.dao.CardSettingsDao;
import com.example.minibankingapp.data.dao.GoalDao;
import com.example.minibankingapp.data.dao.TransactionDao;
import com.example.minibankingapp.data.database.AppDatabase;
import com.example.minibankingapp.data.model.CardSettings;
import com.example.minibankingapp.data.model.Goal;
import com.example.minibankingapp.data.model.Transaction;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankingRepository {
    private final TransactionDao transactionDao;
    private final GoalDao goalDao;
    private final CardSettingsDao cardSettingsDao;
    
    private final LiveData<List<Transaction>> allTransactions;
    private final ExecutorService executorService;

    public BankingRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        transactionDao = database.transactionDao();
        goalDao = database.goalDao();
        cardSettingsDao = database.cardSettingsDao();
        
        allTransactions = transactionDao.getAllTransactions();
        executorService = Executors.newFixedThreadPool(4);
    }

    // Transactions
    public void insert(Transaction transaction) {
        executorService.execute(() -> transactionDao.insert(transaction));
    }

    public void update(Transaction transaction) {
        executorService.execute(() -> transactionDao.update(transaction));
    }

    public void delete(Transaction transaction) {
        executorService.execute(() -> transactionDao.delete(transaction));
    }

    public LiveData<List<Transaction>> getAllTransactions() {
        return allTransactions;
    }

    public LiveData<Double> getTotalIncome() {
        return transactionDao.getTotalIncome();
    }

    public LiveData<Double> getTotalExpense() {
        return transactionDao.getTotalExpense();
    }

    public LiveData<List<Transaction>> searchTransactions(String query) {
        return transactionDao.searchTransactions("%" + query + "%");
    }

    // Goals
    public void insertGoal(Goal goal) {
        executorService.execute(() -> goalDao.insert(goal));
    }

    public void updateGoal(Goal goal) {
        executorService.execute(() -> goalDao.update(goal));
    }

    public void deleteGoal(Goal goal) {
        executorService.execute(() -> goalDao.delete(goal));
    }

    public LiveData<List<Goal>> getAllGoals() {
        return goalDao.getAllGoals();
    }

    // Card Settings
    public void updateCardSettings(CardSettings settings) {
        executorService.execute(() -> cardSettingsDao.insertOrUpdate(settings));
    }

    public LiveData<CardSettings> getCardSettings() {
        return cardSettingsDao.getSettings();
    }
}
