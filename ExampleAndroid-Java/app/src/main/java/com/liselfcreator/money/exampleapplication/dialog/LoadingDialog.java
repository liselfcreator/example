package com.liselfcreator.money.exampleapplication.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.liselfcreator.money.exampleapplication.R;

/**
 * 加载对话框
 */
public class LoadingDialog extends Dialog {
    
    private String message;
    
    public LoadingDialog(@NonNull Context context) {
        super(context);
        this.message = "正在生成图片...";
    }
    
    public LoadingDialog(@NonNull Context context, String message) {
        super(context);
        this.message = message;
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_loading, null);
        setContentView(view);
        
        // 设置对话框属性
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        
        // 初始化视图
        TextView tvMessage = view.findViewById(R.id.tv_loading_message);
        tvMessage.setText(message);
    }
    
    /**
     * 更新加载消息
     */
    public void updateMessage(String message) {
        this.message = message;
        TextView tvMessage = findViewById(R.id.tv_loading_message);
        if (tvMessage != null) {
            tvMessage.setText(message);
        }
    }
}
