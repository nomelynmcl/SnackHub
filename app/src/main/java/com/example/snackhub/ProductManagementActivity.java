package com.example.snackhub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.snackhub.adapter.ProductManageAdapter;
import com.example.snackhub.models.Product;
import java.util.ArrayList;

public class ProductManagementActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_management);

        ImageView btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        RecyclerView recyclerView = findViewById(R.id.recycler_products);
        ArrayList<Product> products = new ArrayList<>();
        // Updated items to match the provided pictures
        products.add(new Product("Graham Balls", "10", R.drawable.ic_graham_balls));
        products.add(new Product("Tuna Mayo Onigiri", "35", R.drawable.ic_onigiri));
        products.add(new Product("Spam Musubi with Egg", "50", R.drawable.ic_spam_musubi));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ProductManageAdapter(products));

        // Bottom nav navigation
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        findViewById(R.id.nav_history).setOnClickListener(v -> {
            startActivity(new Intent(this, OrderHistoryActivity.class));
        });

        findViewById(R.id.nav_cart).setOnClickListener(v -> {
            startActivity(new Intent(this, CartActivity.class));
        });

        findViewById(R.id.nav_profile).setOnClickListener(v -> {
            startActivity(new Intent(this, SellerDashboardActivity.class));
        });
    }
}
