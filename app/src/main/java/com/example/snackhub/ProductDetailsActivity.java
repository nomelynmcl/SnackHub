package com.example.snackhub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {
    private int quantity = 1;
    private int pricePerItem = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        ImageView btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        TextView title = findViewById(R.id.title);
        TextView txtName = findViewById(R.id.txtName);
        TextView txtPrice = findViewById(R.id.txtPrice);
        TextView txtTotal = findViewById(R.id.txtTotal);
        ImageView imgProduct = findViewById(R.id.imgProduct);
        TextView txtQuantity = findViewById(R.id.txtQuantity);
        ImageButton btnPlus = findViewById(R.id.btnPlus);
        ImageButton btnMinus = findViewById(R.id.btnMinus);
        Button btnAddToCart = findViewById(R.id.btnAddToCart);

        String name = getIntent().getStringExtra("product_name");
        String priceStr = getIntent().getStringExtra("product_price");
        int imageRes = getIntent().getIntExtra("product_image", R.drawable.ic_graham_balls);

        if (name != null) {
            title.setText(name);
            txtName.setText(name);
        }
        
        if (priceStr != null) {
            pricePerItem = Integer.parseInt(priceStr);
            txtPrice.setText("P " + pricePerItem + " each");
            updateTotal(txtTotal);
        }

        if (imgProduct != null) {
            imgProduct.setImageResource(imageRes);
        }

        if (txtQuantity != null) {
            txtQuantity.setText(String.valueOf(quantity));
        }

        if (btnPlus != null) {
            btnPlus.setOnClickListener(v -> {
                quantity++;
                txtQuantity.setText(String.valueOf(quantity));
                updateTotal(txtTotal);
            });
        }

        if (btnMinus != null) {
            btnMinus.setOnClickListener(v -> {
                if (quantity > 1) {
                    quantity--;
                    txtQuantity.setText(String.valueOf(quantity));
                    updateTotal(txtTotal);
                }
            });
        }

        if (btnAddToCart != null) {
            btnAddToCart.setOnClickListener(v -> {
                Toast.makeText(this, name + " added to cart!", Toast.LENGTH_SHORT).show();
            });
        }

        setupNavigation();
    }

    private void updateTotal(TextView txtTotal) {
        if (txtTotal != null) {
            txtTotal.setText("P" + (quantity * pricePerItem));
        }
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
            navProfile.setOnClickListener(v -> startActivity(new Intent(this, SellerDashboardActivity.class)));
        }
    }
}
