package com.example.moduleaccessdemo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private MainViewModel viewModel;
    private TextView tvCoolingBanner;
    private ModuleItemAdapter adapter;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable coolingRunnable;

    private ApiResponse appResponse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tvCoolingBanner = findViewById(R.id.tvCoolingBanner);
        RecyclerView rvModules = findViewById(R.id.rvModules);

        adapter = new ModuleItemAdapter(this::onModuleClicked);
        rvModules.setLayoutManager(new LinearLayoutManager(this));
        rvModules.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        viewModel.getResponse().observe(this, response -> {
            appResponse = response;
            adapter.setModules(response.getModules());
            startCoolingBannerUpdates(response.getUser());
        });

        viewModel.loadData();
    }

    private void onModuleClicked(Module module) {
        if (appResponse == null) return;

        User user = appResponse.getUser();
        AccessManager accessManager = viewModel.getAccessManager();

        AccessManager.AccessResult result = accessManager.canAccessModule(user, module);

        if (result.allowed) {
            Toast.makeText(this, "Navigating to " + module.getTitle(), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, result.message, Toast.LENGTH_SHORT).show();
        }
    }

    private void startCoolingBannerUpdates(User user) {
        stopCoolingBannerUpdates();

        coolingRunnable = new Runnable() {
            @Override
            public void run() {
                AccessManager accessManager = viewModel.getAccessManager();

                if (accessManager.isInCoolingPeriod(user)) {
                    tvCoolingBanner.setVisibility(View.VISIBLE);
                    tvCoolingBanner.setText("⚠️ " + accessManager.getCoolingCountdownText(user));
                } else {
                    tvCoolingBanner.setVisibility(View.GONE);
                }

                handler.postDelayed(this, 1000);
            }
        };

        handler.post(coolingRunnable);
    }

    private void stopCoolingBannerUpdates() {
        if (coolingRunnable != null) {
            handler.removeCallbacks(coolingRunnable);
            coolingRunnable = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCoolingBannerUpdates();
    }
}
