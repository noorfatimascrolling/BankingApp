package com.example.minibankingapp.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.minibankingapp.R;
import com.example.minibankingapp.adapter.GoalAdapter;
import com.example.minibankingapp.viewmodel.BankingViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class GoalsFragment extends Fragment {
    private BankingViewModel viewModel;
    private GoalAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_goals, container, false);

        RecyclerView rvGoals = view.findViewById(R.id.rv_goals);
        ExtendedFloatingActionButton fabAdd = view.findViewById(R.id.fab_add_goal);

        rvGoals.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new GoalAdapter();
        rvGoals.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(BankingViewModel.class);
        viewModel.getAllGoals().observe(getViewLifecycleOwner(), goals -> {
            if (goals == null || goals.isEmpty()) {
                // Add some default goals for demonstration
                viewModel.insertGoal(new com.example.minibankingapp.data.model.Goal("New Laptop", 1200.0, 450.0, "laptop"));
                viewModel.insertGoal(new com.example.minibankingapp.data.model.Goal("Travel Fund", 3000.0, 1500.0, "flight"));
                viewModel.insertGoal(new com.example.minibankingapp.data.model.Goal("Electric Guitar", 800.0, 200.0, "music"));
            } else {
                adapter.setGoals(goals);
            }
        });

        fabAdd.setOnClickListener(v -> {
            // Logic to show dialog and add goal
        });

        return view;
    }
}
