package com.liselfcreator.money.exampleapplication.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.liselfcreator.money.exampleapplication.R;

/**
 * 权限说明对话框
 */
public class PermissionDialog extends Dialog {
    
    private OnPermissionDialogListener listener;
    
    public interface OnPermissionDialogListener {
        void onConfirm();
        void onCancel();
    }
    
    public PermissionDialog(@NonNull Context context, OnPermissionDialogListener listener) {
        super(context);
        this.listener = listener;
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_permission, null);
        setContentView(view);
        
        // 设置对话框属性
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        
        // 初始化视图
        TextView tvTitle = view.findViewById(R.id.tv_dialog_title);
        TextView tvMessage = view.findViewById(R.id.tv_dialog_message);
        Button btnConfirm = view.findViewById(R.id.btn_confirm);
        Button btnCancel = view.findViewById(R.id.btn_cancel);
        
        // 设置内容
        tvTitle.setText("需要存储权限");
        tvMessage.setText("为了保存您的习惯打卡统计图片到本地相册，需要申请存储权限。\n\n" +
                         "权限用途：\n" +
                         "• 生成打卡统计图片\n" +
                         "• 自动保存到相册的'习惯打卡'文件夹\n" +
                         "• 方便您在相册中查看和管理\n" +
                         "• 支持分享到微信、QQ等应用");
        
        // 设置按钮点击事件
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onConfirm();
                }
                dismiss();
            }
        });
        
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onCancel();
                }
                dismiss();
            }
        });
    }
}
