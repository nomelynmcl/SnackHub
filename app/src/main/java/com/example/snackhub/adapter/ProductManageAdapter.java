package com.example.snackhub.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.snackhub.R;
import com.example.snackhub.models.Product;
import java.util.ArrayList;

public class ProductManageAdapter extends RecyclerView.Adapter<ProductManageAdapter.ViewHolder> {

    ArrayList<Product> list;

    public ProductManageAdapter(ArrayList<Product> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product_manage, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = list.get(position);
        holder.name.setText(p.name);
        holder.price.setText("P" + p.price);
        
        // Mocking stock values to match the design images
        int stockValue = (p.name.contains("Graham")) ? 120 : 40;
        holder.stock.setText(String.valueOf(stockValue));
        if (holder.badge != null) {
            holder.badge.setText(String.valueOf(stockValue));
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, price, stock, badge;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.txtName);
            price = itemView.findViewById(R.id.txtPrice);
            stock = itemView.findViewById(R.id.txtStock);
            badge = itemView.findViewById(R.id.txtBadge);
        }
    }
}
