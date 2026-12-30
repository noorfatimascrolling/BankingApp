package com.example.minibankingapp.ui.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.minibankingapp.R;
import com.example.minibankingapp.adapter.TransactionAdapter;
import com.example.minibankingapp.data.model.Transaction;
import com.example.minibankingapp.viewmodel.BankingViewModel;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionsFragment extends Fragment {
    private BankingViewModel viewModel;
    private TransactionAdapter adapter;
    private List<Transaction> allTransactionsList = new ArrayList<>();
    private String currentFilter = "ALL";
    private TextView tvEmptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_transactions, container, false);

        EditText etSearch = view.findViewById(R.id.et_search);
        MaterialButtonToggleGroup filterGroup = view.findViewById(R.id.filter_group);
        RecyclerView rvHistory = view.findViewById(R.id.rv_history);
        tvEmptyState = view.findViewById(R.id.tv_empty_state);

        rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TransactionAdapter();
        rvHistory.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(BankingViewModel.class);

        adapter.setOnTransactionLongClickListener(transaction -> {
            new androidx.appcompat.app.AlertDialog.Builder(getContext())
                    .setTitle("Delete Transaction")
                    .setMessage("Are you sure you want to delete this transaction?")
                    .setPositiveButton("Delete", (dialog, which) -> viewModel.delete(transaction))
                    .setNegativeButton("Cancel", null)
                    .show();
        });
        
        adapter.setOnEditListener(t -> {
            EditText title = new EditText(getContext());
            title.setText(t.getTitle());
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Edit title").setView(title)
                    .setPositiveButton("Save", (d, w) -> {
                        Transaction changed = new Transaction(title.getText().toString(), t.getAmount(), t.getCategory(), t.getDate(), t.getType());
                        changed.setId(t.getId());
                        viewModel.update(changed);
                    })
                    .setNegativeButton("Cancel", null).show();
        });

        viewModel.getAllTransactions().observe(getViewLifecycleOwner(), transactions -> {
            allTransactionsList = transactions;
            applyFilters(etSearch.getText().toString());
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilters(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        filterGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                if (checkedId == R.id.btn_all) currentFilter = "ALL";
                else if (checkedId == R.id.btn_filter_income) currentFilter = "INCOME";
                else if (checkedId == R.id.btn_filter_expense) currentFilter = "EXPENSE";
                applyFilters(etSearch.getText().toString());
            }
        });

        return view;
    }

    private void applyFilters(String query) {
        List<Transaction> filteredList = allTransactionsList.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(query.toLowerCase()) || 
                            t.getCategory().toLowerCase().contains(query.toLowerCase()))
                .filter(t -> currentFilter.equals("ALL") || t.getType().equals(currentFilter))
                .collect(Collectors.toList());

        adapter.setTransactions(filteredList);
        tvEmptyState.setVisibility(filteredList.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
