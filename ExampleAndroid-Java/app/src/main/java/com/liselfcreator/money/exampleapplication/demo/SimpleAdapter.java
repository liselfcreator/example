package com.liselfcreator.money.exampleapplication.demo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.liselfcreator.money.exampleapplication.R;

import java.util.List;

/**
 * 简单的RecyclerView适配器，用于长截图演示
 */
public class SimpleAdapter extends RecyclerView.Adapter<SimpleAdapter.ViewHolder> {
    
    private List<String> dataList;
    
    public SimpleAdapter(List<String> dataList) {
        this.dataList = dataList;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_simple, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String item = dataList.get(position);
        holder.textView.setText(item);
        
        // 设置不同的背景色以便区分
        if (position % 2 == 0) {
            holder.itemView.setBackgroundColor(0xFFE3F2FD);
        } else {
            holder.itemView.setBackgroundColor(0xFFF3E5F5);
        }
    }
    
    @Override
    public int getItemCount() {
        return dataList.size();
    }
    
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.textView);
        }
    }
}
