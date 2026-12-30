package com.example.minibankingapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.minibankingapp.R;
import com.example.minibankingapp.data.model.Transaction;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {
    private List<Transaction> transactions = new ArrayList<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
    private OnTransactionLongClickListener longClickListener;

    public interface OnTransactionLongClickListener {
        void onLongClick(Transaction transaction);
    }

    public void setOnTransactionLongClickListener(OnTransactionLongClickListener listener) {
        this.longClickListener = listener;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactions.get(position);
        holder.tvTitle.setText(transaction.getTitle());
        holder.tvDate.setText(dateFormat.format(transaction.getDate()));
        
        String prefix = transaction.getType().equals("INCOME") ? "+" : "-";
        holder.tvAmount.setText(prefix + "$" + String.format(Locale.getDefault(), "%.2f", transaction.getAmount()));
        
        int colorRes = transaction.getType().equals("INCOME") ? R.color.income_green : R.color.expense_red;
        holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), colorRes));

        holder.itemView.setOnClickListener(v -> {
            android.widget.PopupMenu popup = new android.widget.PopupMenu(v.getContext(), v);
            addActions(popup.getMenu(), v, transaction);
            popup.show();
        });
        holder.itemView.setOnCreateContextMenuListener((menu, v, info) -> addActions(menu, v, transaction));
    }

    private void addActions(android.view.Menu menu, View v, Transaction t) {
        menu.add("Edit").setOnMenuItemClickListener(i -> {
            if (editListener != null) editListener.onLongClick(t);
            return true;
        });
        menu.add("Delete").setOnMenuItemClickListener(i -> {
            if (longClickListener != null) longClickListener.onLongClick(t);
            return true;
        });
    }

    private OnTransactionLongClickListener editListener;
    public void setOnEditListener(OnTransactionLongClickListener listener) { this.editListener = listener; }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    static class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate, tvAmount;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_transaction_title);
            tvDate = itemView.findViewById(R.id.tv_transaction_date);
            tvAmount = itemView.findViewById(R.id.tv_transaction_amount);
        }
    }
}
