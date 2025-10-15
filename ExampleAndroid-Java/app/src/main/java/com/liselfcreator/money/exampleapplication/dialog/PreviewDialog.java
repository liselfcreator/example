package com.liselfcreator.money.exampleapplication.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.liselfcreator.money.exampleapplication.R;
import com.liselfcreator.money.exampleapplication.adapter.HabitWeekStatsAdapter;
import com.liselfcreator.money.exampleapplication.model.WeekHabitStats;

/**
 * 预览对话框
 */
public class PreviewDialog extends Dialog {
    
    private WeekHabitStats weekStats;
    private OnPreviewDialogListener listener;
    
    public interface OnPreviewDialogListener {
        void onSaveToGallery();
        void onCancel();
    }
    
    public PreviewDialog(@NonNull Context context, WeekHabitStats weekStats, OnPreviewDialogListener listener) {
        super(context);
        this.weekStats = weekStats;
        this.listener = listener;
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_preview, null);
        setContentView(view);
        
        // 设置对话框属性
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        
        // 设置对话框尺寸
        android.view.WindowManager.LayoutParams params = getWindow().getAttributes();
        params.width = (int) (getContext().getResources().getDisplayMetrics().widthPixels * 0.9);
        params.height = (int) (getContext().getResources().getDisplayMetrics().heightPixels * 0.8);
        getWindow().setAttributes(params);
        
        // 初始化视图
        initViews(view);
    }
    
    /**
     * 初始化视图
     */
    private void initViews(View view) {
        // 标题和日期范围
        TextView tvDateRange = view.findViewById(R.id.tv_preview_date_range);
        tvDateRange.setText(weekStats.getWeekStartDate() + " - " + weekStats.getWeekEndDate());
        
        // 关闭按钮
        ImageView ivClose = view.findViewById(R.id.iv_close);
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onCancel();
                }
                dismiss();
            }
        });
        
        // 习惯列表
        RecyclerView rvHabits = view.findViewById(R.id.rv_preview_habits);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rvHabits.setLayoutManager(layoutManager);
        
        // 设置RecyclerView属性，确保能够完整显示
        rvHabits.setNestedScrollingEnabled(false);
        rvHabits.setHasFixedSize(false);
        
        HabitWeekStatsAdapter adapter = new HabitWeekStatsAdapter(weekStats.getHabitStatsList());
        rvHabits.setAdapter(adapter);
        
        // 取消按钮
        Button btnCancel = view.findViewById(R.id.btn_cancel);
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onCancel();
                }
                dismiss();
            }
        });
        
        // 保存到相册按钮
        Button btnSaveToGallery = view.findViewById(R.id.btn_save_to_gallery);
        btnSaveToGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onSaveToGallery();
                }
                dismiss();
            }
        });
    }
}
