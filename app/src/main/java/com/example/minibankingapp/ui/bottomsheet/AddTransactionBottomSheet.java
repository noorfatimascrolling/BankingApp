package com.example.minibankingapp.ui.bottomsheet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.example.minibankingapp.R;
import com.example.minibankingapp.data.model.Transaction;
import com.example.minibankingapp.viewmodel.BankingViewModel;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.button.MaterialButtonToggleGroup;

public class AddTransactionBottomSheet extends BottomSheetDialogFragment {
    private BankingViewModel viewModel;
    private EditText etAmount, etTitle;
    private MaterialButtonToggleGroup toggleGroup;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bottom_sheet_add_transaction, container, false);

        etAmount = view.findViewById(R.id.et_amount);
        etTitle = view.findViewById(R.id.et_title);
        toggleGroup = view.findViewById(R.id.toggle_group);
        Button btnSave = view.findViewById(R.id.btn_save);

        viewModel = new ViewModelProvider(requireActivity()).get(BankingViewModel.class);

        btnSave.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString();
            String title = etTitle.getText().toString();
            
            if (!amountStr.isEmpty() && !title.isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                String type = toggleGroup.getCheckedButtonId() == R.id.btn_income ? "INCOME" : "EXPENSE";
                
                Transaction transaction = new Transaction(title, amount, "General", System.currentTimeMillis(), type);
                viewModel.insert(transaction);
                dismiss();
            }
        });

        return view;
    }

    @Override
    public int getTheme() {
        return R.style.CustomBottomSheetDialogTheme;
    }
}
