package com.example.snackhub;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.snackhub.adapter.OrderHistoryAdapter;
import com.example.snackhub.models.Order;
import java.util.ArrayList;

public class ViewOrdersActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_orders);

        ImageView btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        RecyclerView recyclerView = findViewById(R.id.recycler_orders);
        ArrayList<Order> orders = new ArrayList<>();
        // Mocking some seller orders
        orders.add(new Order("1025", "Preparing", "210"));
        orders.add(new Order("1024", "Delivered", "120"));
        orders.add(new Order("1023", "Out for Delivery", "450"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new OrderHistoryAdapter(orders));
    }
}
