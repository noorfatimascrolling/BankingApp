package com.example.minibankingapp.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.minibankingapp.data.model.CardSettings;
import com.example.minibankingapp.data.model.Goal;
import com.example.minibankingapp.data.model.Transaction;
import com.example.minibankingapp.repository.BankingRepository;
import java.util.List;

public class BankingViewModel extends AndroidViewModel {
    private final BankingRepository repository;
    private final LiveData<List<Transaction>> allTransactions;

    public BankingViewModel(@NonNull Application application) {
        super(application);
        repository = new BankingRepository(application);
        allTransactions = repository.getAllTransactions();
    }

    public void insert(Transaction transaction) {
        repository.insert(transaction);
    }

    public void update(Transaction transaction) {
        repository.update(transaction);
    }

    public void delete(Transaction transaction) {
        repository.delete(transaction);
    }

    public LiveData<List<Transaction>> getAllTransactions() {
        return allTransactions;
    }

    public LiveData<Double> getTotalIncome() {
        return repository.getTotalIncome();
    }

    public LiveData<Double> getTotalExpense() {
        return repository.getTotalExpense();
    }

    public LiveData<List<Transaction>> searchTransactions(String query) {
        return repository.searchTransactions(query);
    }

    // Goals
    public void insertGoal(Goal goal) {
        repository.insertGoal(goal);
    }

    public void updateGoal(Goal goal) {
        repository.updateGoal(goal);
    }

    public void deleteGoal(Goal goal) {
        repository.deleteGoal(goal);
    }

    public LiveData<List<Goal>> getAllGoals() {
        return repository.getAllGoals();
    }

    // Card Settings
    public void updateCardSettings(CardSettings settings) {
        repository.updateCardSettings(settings);
    }

    public LiveData<CardSettings> getCardSettings() {
        return repository.getCardSettings();
    }
}
