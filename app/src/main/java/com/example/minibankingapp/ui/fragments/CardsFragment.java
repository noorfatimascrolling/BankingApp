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
import com.example.minibankingapp.R;
import com.example.minibankingapp.data.model.CardSettings;
import com.example.minibankingapp.viewmodel.BankingViewModel;
import com.google.android.material.slider.Slider;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.Locale;

public class CardsFragment extends Fragment {
    private BankingViewModel viewModel;
    private SwitchMaterial switchFreeze, switchInternational;
    private Slider sliderAtmLimit;
    private TextView tvAtmLimitValue, tvFreezeOverlay;
    private CardSettings currentSettings;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cards, container, false);

        switchFreeze = view.findViewById(R.id.switch_freeze);
        switchInternational = view.findViewById(R.id.switch_international);
        sliderAtmLimit = view.findViewById(R.id.slider_atm_limit);
        tvAtmLimitValue = view.findViewById(R.id.tv_atm_limit_value);
        tvFreezeOverlay = view.findViewById(R.id.tv_freeze_overlay);

        viewModel = new ViewModelProvider(this).get(BankingViewModel.class);

        viewModel.getCardSettings().observe(getViewLifecycleOwner(), settings -> {
            if (settings != null) {
                currentSettings = settings;
                updateUI(settings);
            } else {
                // Initialize default settings if none exist
                currentSettings = new CardSettings(false, true, 1500.0);
                viewModel.updateCardSettings(currentSettings);
            }
        });

        setupListeners();

        return view;
    }

    private void updateUI(CardSettings settings) {
        switchFreeze.setChecked(settings.isFrozen());
        switchInternational.setChecked(settings.isInternationalPayments());
        sliderAtmLimit.setValue((float) settings.getAtmLimit());
        tvAtmLimitValue.setText(String.format(Locale.getDefault(), "$%,.0f", settings.getAtmLimit()));
        tvFreezeOverlay.setVisibility(settings.isFrozen() ? View.VISIBLE : View.GONE);
    }

    private void setupListeners() {
        switchFreeze.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (currentSettings != null) {
                currentSettings.setFrozen(isChecked);
                viewModel.updateCardSettings(currentSettings);
            }
        });

        switchInternational.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (currentSettings != null) {
                currentSettings.setInternationalPayments(isChecked);
                viewModel.updateCardSettings(currentSettings);
            }
        });

        sliderAtmLimit.addOnChangeListener((slider, value, fromUser) -> {
            if (fromUser && currentSettings != null) {
                currentSettings.setAtmLimit(value);
                viewModel.updateCardSettings(currentSettings);
                tvAtmLimitValue.setText(String.format(Locale.getDefault(), "$%,.0f", (double) value));
            }
        });
    }
}
