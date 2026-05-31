package com.example.snackhub;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText regName, regEmail, regPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        regName = findViewById(R.id.regName);
        regEmail = findViewById(R.id.regEmail);
        regPassword = findViewById(R.id.regPassword);

        // Header back button
        ImageView btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Functional Register Button with Validation
        Button btnRegisterSubmit = findViewById(R.id.btnRegisterSubmit);
        if (btnRegisterSubmit != null) {
            btnRegisterSubmit.setOnClickListener(v -> performRegistration());
        }

        // Navigation back to Login
        TextView btnBackToLogin = findViewById(R.id.btnBackToLogin);
        if (btnBackToLogin != null) {
            btnBackToLogin.setOnClickListener(v -> finish());
        }

        setupNavigation();
    }

    private void performRegistration() {
        String name = regName.getText().toString().trim();
        String email = regEmail.getText().toString().trim();
        String password = regPassword.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            regName.setError("Full name is required");
            return;
        }
        if (TextUtils.isEmpty(email)) {
            regEmail.setError("Email is required");
            return;
        }
        if (TextUtils.isEmpty(password) || password.length() < 6) {
            regPassword.setError("Password must be at least 6 characters");
            return;
        }

        // Success simulation
        Toast.makeText(this, "Welcome to SnackHub, " + name + "!", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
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
