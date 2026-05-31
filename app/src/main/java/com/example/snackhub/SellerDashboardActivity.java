package com.example.snackhub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SellerDashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_dashboard);

        ImageView btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Functional buttons for Seller Dashboard
        Button btnManageProducts = findViewById(R.id.btnManageProducts);
        if (btnManageProducts != null) {
            btnManageProducts.setOnClickListener(v -> {
                startActivity(new Intent(this, ProductManagementActivity.class));
            });
        }

        Button btnViewOrders = findViewById(R.id.btnViewOrders);
        if (btnViewOrders != null) {
            btnViewOrders.setOnClickListener(v -> {
                startActivity(new Intent(this, ViewOrdersActivity.class));
            });
        }

        Button btnSalesReports = findViewById(R.id.btnSalesReports);
        if (btnSalesReports != null) {
            btnSalesReports.setOnClickListener(v -> {
                startActivity(new Intent(this, SalesReportsActivity.class));
            });
        }

        Button btnInventory = findViewById(R.id.btnInventory);
        if (btnInventory != null) {
            btnInventory.setOnClickListener(v -> {
                startActivity(new Intent(this, InventoryActivity.class));
            });
        }

        setupNavigation();
    }

    private void setupNavigation() {
        View navHome = findViewById(R.id.nav_home);
        if (navHome != null) {
            navHome.setOnClickListener(v -> {
                Intent intent = new Intent(this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            });
        }

        View navHistory = findViewById(R.id.nav_history);
        if (navHistory != null) {
            navHistory.setOnClickListener(v -> startActivity(new Intent(this, OrderHistoryActivity.class)));
        }

        View navCart = findViewById(R.id.nav_cart);
        if (navCart != null) {
            navCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        }

        View navProfile = findViewById(R.id.nav_profile);
        if (navProfile != null) {
            // Already on Profile (Dashboard)
        }
    }
}
