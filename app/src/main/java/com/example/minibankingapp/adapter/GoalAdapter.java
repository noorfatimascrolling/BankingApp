package com.example.minibankingapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.minibankingapp.R;
import com.example.minibankingapp.data.model.Goal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GoalAdapter extends RecyclerView.Adapter<GoalAdapter.GoalViewHolder> {
    private List<Goal> goals = new ArrayList<>();

    public void setGoals(List<Goal> goals) {
        this.goals = goals;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public GoalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_goal, parent, false);
        return new GoalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GoalViewHolder holder, int position) {
        Goal goal = goals.get(position);
        holder.tvTitle.setText(goal.getTitle());
        holder.tvAmount.setText(String.format(Locale.getDefault(), "$%.0f / $%.0f", goal.getSavedAmount(), goal.getTargetAmount()));
        holder.progressBar.setProgress(goal.getProgress());
        holder.tvPercent.setText(goal.getProgress() + "%");
    }

    @Override
    public int getItemCount() {
        return goals.size();
    }

    static class GoalViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAmount, tvPercent;
        ProgressBar progressBar;

        public GoalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_goal_title);
            tvAmount = itemView.findViewById(R.id.tv_goal_amount);
            tvPercent = itemView.findViewById(R.id.tv_goal_percent);
            progressBar = itemView.findViewById(R.id.pb_goal);
        }
    }
}
