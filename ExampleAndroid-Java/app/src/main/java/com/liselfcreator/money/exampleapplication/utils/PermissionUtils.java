package com.liselfcreator.money.exampleapplication.utils;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

/**
 * 权限管理工具类
 */
public class PermissionUtils {
    
    public static final int STORAGE_PERMISSION_REQUEST_CODE = 1001;
    
    // 存储权限列表
    private static final String[] STORAGE_PERMISSIONS = {
        Manifest.permission.WRITE_EXTERNAL_STORAGE,
        Manifest.permission.READ_EXTERNAL_STORAGE
    };
    
    /**
     * 检查存储权限是否已授予
     */
    public static boolean hasStoragePermissions(Activity activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10及以上版本，使用MediaStore API，通常不需要特殊权限
            // 但为了保险起见，检查是否有基本的存储权限
            return ContextCompat.checkSelfPermission(activity, 
                Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
        } else {
            // Android 9及以下版本，检查传统存储权限
            return ContextCompat.checkSelfPermission(activity, 
                Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
        }
    }
    
    /**
     * 检查是否需要申请权限
     */
    public static boolean shouldRequestStoragePermissions(Activity activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10+ 版本，检查是否需要申请权限
            return ContextCompat.checkSelfPermission(activity, 
                Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED;
        } else {
            // Android 9及以下版本
            return ContextCompat.checkSelfPermission(activity, 
                Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED;
        }
    }
    
    /**
     * 请求存储权限
     */
    public static void requestStoragePermissions(Activity activity) {
        // 检查是否需要申请权限
        if (!shouldRequestStoragePermissions(activity)) {
            // 权限已经授予，不需要申请
            return;
        }
        
        // 对于Android 10+，WRITE_EXTERNAL_STORAGE权限可能不会弹出对话框
        // 我们直接尝试申请，如果失败则使用其他方法
        try {
            ActivityCompat.requestPermissions(activity, 
                new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 
                STORAGE_PERMISSION_REQUEST_CODE);
        } catch (Exception e) {
            // 如果申请失败，可能是权限已经被授予或者不需要
            // 这种情况下我们假设权限已经可用
            e.printStackTrace();
        }
    }
    
    /**
     * 强制申请存储权限（用于调试）
     */
    public static void forceRequestStoragePermissions(Activity activity) {
        // 强制申请权限，不管当前状态如何
        ActivityCompat.requestPermissions(activity, 
            new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 
            STORAGE_PERMISSION_REQUEST_CODE);
    }
    
    /**
     * 检查权限请求结果
     */
    public static boolean isPermissionGranted(int requestCode, int[] grantResults) {
        return requestCode == STORAGE_PERMISSION_REQUEST_CODE && 
               grantResults.length > 0 && 
               grantResults[0] == PackageManager.PERMISSION_GRANTED;
    }
    
    /**
     * 获取需要请求的权限列表
     */
    public static List<String> getMissingPermissions(Activity activity) {
        List<String> missingPermissions = new ArrayList<>();
        
        for (String permission : STORAGE_PERMISSIONS) {
            if (ContextCompat.checkSelfPermission(activity, permission) 
                != PackageManager.PERMISSION_GRANTED) {
                missingPermissions.add(permission);
            }
        }
        
        return missingPermissions;
    }
}
