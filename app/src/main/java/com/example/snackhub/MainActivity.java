package com.example.snackhub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.snackhub.adapter.ProductAdapter;
import com.example.snackhub.models.Product;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recycler;
    TextView welcomeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recycler = findViewById(R.id.recycler);
        welcomeText = findViewById(R.id.welcome_text);

        if (welcomeText != null) {
            welcomeText.setText("Hello, Ely \uD83D\uDC4B");
        }

        ArrayList<Product> list = new ArrayList<>();
        list.add(new Product("Graham Balls", "10", R.drawable.ic_graham_balls));
        list.add(new Product("Tuna Mayo Onigiri", "35", R.drawable.ic_onigiri));
        list.add(new Product("Spam Musubi with Egg", "50", R.drawable.ic_spam_musubi));

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new ProductAdapter(list));

        setupTopIcons();
        setupNavigation();
    }

    private void setupTopIcons() {
        // Corrected ID to btnBack to match activity_main.xml
        View btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> Toast.makeText(this, "Menu Clicked", Toast.LENGTH_SHORT).show());
        }

        View btnRefresh = findViewById(R.id.btnRefresh);
        if (btnRefresh != null) {
            btnRefresh.setOnClickListener(v -> Toast.makeText(this, "Refreshing Snacks...", Toast.LENGTH_SHORT).show());
        }
    }

    private void setupNavigation() {
        View navHome = findViewById(R.id.nav_home);
        if (navHome != null) {
            navHome.setOnClickListener(v -> {
                // Already on Home
                Toast.makeText(this, "Already on Home", Toast.LENGTH_SHORT).show();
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
            navProfile.setOnClickListener(v -> startActivity(new Intent(this, SellerDashboardActivity.class)));
        }
    }
}
