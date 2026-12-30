package com.example.minibankingapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import com.example.minibankingapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState) ;
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            NavigationUI.setupWithNavController(binding.bottomNavigation, navController);
            navHostFragment.getChildFragmentManager().registerFragmentLifecycleCallbacks(
                    new androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks() {
                        @Override
                        public void onFragmentViewCreated(androidx.fragment.app.FragmentManager fm, androidx.fragment.app.Fragment f,
                                                          android.view.View view, Bundle state) {
                            showUser(view);
                        }
                    }, false);
            setSupportActionBar(binding.toolbar);
            binding.toolbar.setNavigationIcon(android.R.drawable.ic_menu_sort_by_size);
            binding.toolbar.setNavigationOnClickListener(v -> binding.drawer.openDrawer(androidx.core.view.GravityCompat.START));

            String[] names = {"Home", "Transactions", "Analytics"};
            int[] ids = {R.id.navigation_home, R.id.navigation_transactions, R.id.navigation_analytics};
            for (String n : names) binding.tabs.addTab(binding.tabs.newTab().setText(n));
            binding.tabs.addOnTabSelectedListener(new com.google.android.material.tabs.TabLayout.OnTabSelectedListener() {
                public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab t) { navController.navigate(ids[t.getPosition()]); }
                public void onTabUnselected(com.google.android.material.tabs.TabLayout.Tab t) {}
                public void onTabReselected(com.google.android.material.tabs.TabLayout.Tab t) { navController.navigate(ids[t.getPosition()]); }
            });

            int[] all = {R.id.navigation_home, R.id.navigation_transactions, R.id.navigation_analytics, R.id.navigation_cards, R.id.navigation_goals, R.id.navigation_profile};
            String[] labels = {"Home", "Transactions", "Analytics", "Cards", "Goals", "Profile", "Browser"};
            for (int i = 0; i < labels.length; i++) binding.drawerNav.getMenu().add(0, i, i, labels[i]);
            binding.drawerNav.setNavigationItemSelectedListener(item -> {
                int i = item.getItemId();
                if (i < all.length) navController.navigate(all[i]);
                else startActivity(new android.content.Intent(this, WebActivity.class));
                binding.drawer.closeDrawers();
                return true;
            });
        }
    }

    private void showUser(android.view.View view) {
        android.content.SharedPreferences p = getSharedPreferences("user", MODE_PRIVATE);
        String name = p.getString("name", "Account Holder");
        setText(view, R.id.tv_greeting, "Hello, " + name + "!");
        setText(view, R.id.tv_card_holder, name.toUpperCase());
        setText(view, R.id.tv_holder_name, name.toUpperCase());
        setText(view, R.id.tv_profile_name, name);
        setText(view, R.id.tv_profile_email, p.getString("email", ""));
    }

    private void setText(android.view.View view, int id, String value) {
        android.widget.TextView t = view.findViewById(id);
        if (t != null) t.setText(value);
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        menu.add("Sync to cloud"); menu.add("Exchange rate"); menu.add("Browser");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        String t = String.valueOf(item.getTitle());
        if (t.equals("Sync to cloud")) syncToCloud();
        else if (t.equals("Exchange rate")) showRate();
        else if (t.equals("Browser")) startActivity(new android.content.Intent(this, WebActivity.class));
        else return super.onOptionsItemSelected(item);
        return true;
    }

    private void toast(String s) { android.widget.Toast.makeText(this, s, android.widget.Toast.LENGTH_LONG).show(); }

    private void syncToCloud() {
        com.google.firebase.firestore.FirebaseFirestore cloud = com.google.firebase.firestore.FirebaseFirestore.getInstance();
        new androidx.lifecycle.ViewModelProvider(this).get(com.example.minibankingapp.viewmodel.BankingViewModel.class)
            .getAllTransactions().observe(this, new androidx.lifecycle.Observer<java.util.List<com.example.minibankingapp.data.model.Transaction>>() {
                public void onChanged(java.util.List<com.example.minibankingapp.data.model.Transaction> list) {
                    for (com.example.minibankingapp.data.model.Transaction t : list)
                        cloud.collection("transactions").document(String.valueOf(t.getId())).set(t)
                             .addOnFailureListener(e -> toast("Sync failed: " + e.getMessage()));
                    toast("Queued " + list.size() + " records for sync");
                    ((androidx.lifecycle.LiveData<?>) new androidx.lifecycle.ViewModelProvider(MainActivity.this)
                        .get(com.example.minibankingapp.viewmodel.BankingViewModel.class).getAllTransactions()).removeObservers(MainActivity.this);
                }
            });
    }

    private void showRate() {
        new Thread(() -> {
            String msg;
            try (java.util.Scanner in = new java.util.Scanner(new java.net.URL("https://open.er-api.com/v6/latest/USD").openStream()).useDelimiter("\\A")) {
                msg = "1 USD = " + new org.json.JSONObject(in.next()).getJSONObject("rates").getDouble("PKR") + " PKR";
            } catch (Exception e) { msg = "Could not load the rate. Check your internet"; }
            String result = msg;
            runOnUiThread(() -> toast(result));
        }).start();
    }
}
