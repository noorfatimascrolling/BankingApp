package com.example.minibankingapp.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.minibankingapp.R;
import com.example.minibankingapp.adapter.TransactionAdapter;
import com.example.minibankingapp.ui.bottomsheet.AddTransactionBottomSheet;
import com.example.minibankingapp.viewmodel.BankingViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Locale;

public class HomeFragment extends Fragment {
    private BankingViewModel viewModel;
    private TransactionAdapter adapter;
    private TextView tvBalance;
    private double currentIncome = 0;
    private double currentExpense = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tvBalance = view.findViewById(R.id.tv_balance);
        RecyclerView rvTransactions = view.findViewById(R.id.rv_transactions);
        FloatingActionButton fabAdd = view.findViewById(R.id.fab_add_transaction);

        rvTransactions.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TransactionAdapter();
        rvTransactions.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(BankingViewModel.class);

        adapter.setOnTransactionLongClickListener(transaction -> {
            new androidx.appcompat.app.AlertDialog.Builder(getContext())
                    .setTitle("Delete Transaction")
                    .setMessage("Are you sure you want to delete this transaction?")
                    .setPositiveButton("Delete", (dialog, which) -> viewModel.delete(transaction))
                    .setNegativeButton("Cancel", null)
                    .show();
        });
        
        viewModel.getAllTransactions().observe(getViewLifecycleOwner(), transactions -> {
            if (transactions == null || transactions.isEmpty()) {
                // Add some default transactions for demo
                viewModel.insert(new com.example.minibankingapp.data.model.Transaction("Grocery Store", 85.50, "Food", System.currentTimeMillis() - 86400000, "EXPENSE"));
                viewModel.insert(new com.example.minibankingapp.data.model.Transaction("Salary", 3500.00, "Income", System.currentTimeMillis() - 172800000, "INCOME"));
                viewModel.insert(new com.example.minibankingapp.data.model.Transaction("Netflix", 15.99, "Entertainment", System.currentTimeMillis() - 259200000, "EXPENSE"));
                viewModel.insert(new com.example.minibankingapp.data.model.Transaction("Starbucks", 5.75, "Food", System.currentTimeMillis() - 345600000, "EXPENSE"));
                viewModel.insert(new com.example.minibankingapp.data.model.Transaction("Gym Membership", 50.00, "Health", System.currentTimeMillis() - 432000000, "EXPENSE"));
            } else {
                adapter.setTransactions(transactions);
            }
        });

        viewModel.getTotalIncome().observe(getViewLifecycleOwner(), income -> {
            currentIncome = income != null ? income : 0;
            updateBalance();
        });

        viewModel.getTotalExpense().observe(getViewLifecycleOwner(), expense -> {
            currentExpense = expense != null ? expense : 0;
            updateBalance();
        });

        // Entrance animations
        view.findViewById(R.id.card_container).setAlpha(0f);
        view.findViewById(R.id.card_container).setTranslationY(100f);
        view.findViewById(R.id.action_bar).setAlpha(0f);
        view.findViewById(R.id.action_bar).setTranslationY(50f);
        
        view.findViewById(R.id.card_container).animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(800)
                .setStartDelay(200)
                .setInterpolator(new android.view.animation.DecelerateInterpolator())
                .start();
                
        view.findViewById(R.id.action_bar).animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(800)
                .setStartDelay(400)
                .setInterpolator(new android.view.animation.DecelerateInterpolator())
                .start();

        fabAdd.setOnClickListener(v -> {
            AddTransactionBottomSheet bottomSheet = new AddTransactionBottomSheet();
            bottomSheet.show(getParentFragmentManager(), "AddTransaction");
        });

        view.findViewById(R.id.tv_view_all).setOnClickListener(v -> {
            androidx.navigation.Navigation.findNavController(view).navigate(R.id.navigation_transactions);
        });

        return view;
    }

    private void updateBalance() {
        double balance = currentIncome - currentExpense;
        tvBalance.setText("$" + String.format(Locale.getDefault(), "%,.2f", balance));
    }
}
