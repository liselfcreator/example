package com.liselfcreator.money.exampleapplication.demo;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.liselfcreator.money.exampleapplication.R;
import com.liselfcreator.money.exampleapplication.utils.ImageUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 长截图功能演示Activity
 * 展示如何使用ImageUtils进行各种类型的长截图
 */
public class LongScreenshotDemo extends AppCompatActivity {
    
    private RecyclerView recyclerView;
    private Button btnScreenshotRecyclerView;
    private Button btnScreenshotSimple;
    private Button btnScreenshotWithProgress;
    private ProgressBar progressBar;
    private TextView tvProgress;
    
    private SimpleAdapter adapter;
    private List<String> dataList;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_long_screenshot_demo);
        
        initViews();
        initData();
        setupRecyclerView();
        setupClickListeners();
    }
    
    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        btnScreenshotRecyclerView = findViewById(R.id.btnScreenshotRecyclerView);
        btnScreenshotSimple = findViewById(R.id.btnScreenshotSimple);
        btnScreenshotWithProgress = findViewById(R.id.btnScreenshotWithProgress);
        progressBar = findViewById(R.id.progressBar);
        tvProgress = findViewById(R.id.tvProgress);
        
        // 初始隐藏进度条
        progressBar.setVisibility(View.GONE);
        tvProgress.setVisibility(View.GONE);
    }
    
    private void initData() {
        dataList = new ArrayList<>();
        // 生成测试数据
        for (int i = 1; i <= 50; i++) {
            dataList.add("测试项目 " + i);
        }
    }
    
    private void setupRecyclerView() {
        adapter = new SimpleAdapter(dataList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
    
    private void setupClickListeners() {
        // 1. 简单的RecyclerView长截图
        btnScreenshotRecyclerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateRecyclerViewScreenshot();
            }
        });
        
        // 2. 智能长截图（自动识别View类型）
        btnScreenshotSimple.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateSmartScreenshot();
            }
        });
        
        // 3. 带进度回调的长截图
        btnScreenshotWithProgress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateScreenshotWithProgress();
            }
        });
    }
    
    /**
     * 生成RecyclerView长截图（使用LRU缓存优化版本）
     */
    private void generateRecyclerViewScreenshot() {
        try {
            android.util.Log.d("LongScreenshotDemo", "开始生成RecyclerView长截图");
            
            String imagePath = ImageUtils.generateRecyclerViewLongScreenshot(
                this, recyclerView, "RecyclerView长截图");
            
            if (imagePath != null) {
                Toast.makeText(this, "RecyclerView长截图已保存：" + imagePath, Toast.LENGTH_LONG).show();
                android.util.Log.d("LongScreenshotDemo", "RecyclerView长截图保存成功：" + imagePath);
            } else {
                Toast.makeText(this, "RecyclerView长截图生成失败", Toast.LENGTH_SHORT).show();
                android.util.Log.e("LongScreenshotDemo", "RecyclerView长截图生成失败");
            }
        } catch (Exception e) {
            android.util.Log.e("LongScreenshotDemo", "生成RecyclerView截图时出错：" + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this, "生成截图时出错：" + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * 生成智能长截图
     */
    private void generateSmartScreenshot() {
        try {
            String imagePath = ImageUtils.generateSmartLongScreenshot(
                this, recyclerView, "智能长截图");
            
            if (imagePath != null) {
                Toast.makeText(this, "智能长截图已保存：" + imagePath, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "智能长截图生成失败", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "生成截图时出错：" + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * 生成带进度回调的长截图
     */
    private void generateScreenshotWithProgress() {
        // 显示进度条
        progressBar.setVisibility(View.VISIBLE);
        tvProgress.setVisibility(View.VISIBLE);
        progressBar.setProgress(0);
        tvProgress.setText("准备开始...");
        
        // 使用带进度回调的方法
        ImageUtils.generateSmartLongScreenshotWithCallback(
            this, recyclerView, "带进度长截图", new ImageUtils.ScreenshotProgressCallback() {
                @Override
                public void onProgress(int current, int total) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            int progress = (int) ((float) current / total * 100);
                            progressBar.setProgress(progress);
                            tvProgress.setText("正在处理 " + current + "/" + total + " (" + progress + "%)");
                        }
                    });
                }
                
                @Override
                public void onComplete(String imagePath) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBar.setVisibility(View.GONE);
                            tvProgress.setVisibility(View.GONE);
                            Toast.makeText(LongScreenshotDemo.this, 
                                "带进度长截图已保存：" + imagePath, Toast.LENGTH_LONG).show();
                        }
                    });
                }
                
                @Override
                public void onError(String error) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBar.setVisibility(View.GONE);
                            tvProgress.setVisibility(View.GONE);
                            Toast.makeText(LongScreenshotDemo.this, 
                                "生成截图失败：" + error, Toast.LENGTH_LONG).show();
                        }
                    });
                }
            });
    }
}
