package com.liselfcreator.money.exampleapplication;

import android.Manifest;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.liselfcreator.money.exampleapplication.adapter.HabitWeekStatsAdapter;
import com.liselfcreator.money.exampleapplication.dialog.LoadingDialog;
import com.liselfcreator.money.exampleapplication.dialog.PermissionDialog;
import com.liselfcreator.money.exampleapplication.dialog.PreviewDialog;
import com.liselfcreator.money.exampleapplication.model.HabitWeekStats;
import com.liselfcreator.money.exampleapplication.model.WeekHabitStats;
import com.liselfcreator.money.exampleapplication.service.HabitStatsService;
import com.liselfcreator.money.exampleapplication.utils.ImageUtils;
import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.RequestCallback;

import java.io.File;
import java.util.List;

/**
 * 周习惯统计Activity
 */
public class WeekHabitStatsActivity extends AppCompatActivity {

    private TextView tvDateRange;
    private RecyclerView rvHabitList;
    private ImageView fabShare;
    private HabitWeekStatsAdapter adapter;
    private HabitStatsService habitStatsService;
    private WeekHabitStats weekStats;
    private LoadingDialog loadingDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_week_habit_stats);

        initViews();
        initData();
        loadWeekHabitStats();
    }

    /**
     * 初始化视图
     */
    private void initViews() {
        tvDateRange = findViewById(R.id.tv_date_range);
        rvHabitList = findViewById(R.id.rv_habit_list);
        fabShare = findViewById(R.id.fab_share);

        // 设置RecyclerView
        rvHabitList.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HabitWeekStatsAdapter(null);
        rvHabitList.setAdapter(adapter);

        // 设置分享按钮点击事件
        fabShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleShareClick();
            }
        });
    }

    /**
     * 初始化数据
     */
    private void initData() {
        habitStatsService = new HabitStatsService();
    }

    /**
     * 加载周习惯统计数据
     */
    private void loadWeekHabitStats() {
        // 获取周统计数据
        weekStats = habitStatsService.getWeekHabitStats();

        // 设置日期范围
        String dateRange = weekStats.getWeekStartDate() + " - " + weekStats.getWeekEndDate();
        tvDateRange.setText(dateRange);

        // 设置习惯列表数据
        List<HabitWeekStats> habitStatsList = weekStats.getHabitStatsList();
        adapter.updateData(habitStatsList);
    }

    /**
     * 处理分享按钮点击
     */
    private void handleShareClick() {
        // 显示预览对话框
        showPermissionDialog();
    }

    /**
     * 显示预览对话框
     */
    private void showPreviewDialog() {
        PreviewDialog dialog = new PreviewDialog(this, weekStats, new PreviewDialog.OnPreviewDialogListener() {
            @Override
            public void onSaveToGallery() {
                // 用户点击保存到相册
                handleSaveToGallery();
            }

            @Override
            public void onCancel() {
                // 用户取消，不做任何操作
            }
        });
        dialog.show();
    }

    /**
     * 处理保存到相册
     */
    private void handleSaveToGallery() {
        generateAndSaveImage();
    }

    /**
     * 显示权限说明对话框
     */
    private void showPermissionDialog() {
        PermissionDialog dialog = new PermissionDialog(this, new PermissionDialog.OnPermissionDialogListener() {
            @Override
            public void onConfirm() {
                // 用户确认申请权限
                Toast.makeText(WeekHabitStatsActivity.this, "正在申请存储权限...", Toast.LENGTH_SHORT).show();
                requestPermission();
            }

            @Override
            public void onCancel() {
                // 用户取消，显示提示
                Toast.makeText(WeekHabitStatsActivity.this, "需要存储权限才能保存图片到相册", Toast.LENGTH_LONG).show();
            }
        });
        dialog.show();
    }

    private void requestPermission() {
        PermissionX.init(this)
                .permissions(Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE)
                .request((allGranted, grantedList, deniedList) -> {
                    if (allGranted) {
                        showPreviewDialog();
                    } else {
                        Toast.makeText(WeekHabitStatsActivity.this, "需要存储权限才能保存图片到相册", Toast.LENGTH_LONG).show();
                    }
                });


    }


    /**
     * 生成长截图
     */
    private String generateLongScreenshot() {
        try {
            // 获取整个Activity的根布局
            View rootView = getWindow().getDecorView().getRootView();
            if (rootView == null) {
                android.util.Log.e("WeekHabitStatsActivity", "根布局为空");
                return null;
            }

            android.util.Log.d("WeekHabitStatsActivity", "开始生成长截图");

            // 使用调试版本的长截图方法
            return ImageUtils.generateLongScreenshotDebug(this, rootView, "习惯打卡统计");
        } catch (Exception e) {
            android.util.Log.e("WeekHabitStatsActivity", "生成长截图时出错: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 生成并保存图片
     */
    private void generateAndSaveImage() {
        // 显示加载对话框
        showLoadingDialog();

        // 在后台线程生成图片
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // 更新加载消息
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (loadingDialog != null) {
                                loadingDialog.updateMessage("正在生成图片...");
                            }
                        }
                    });


                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            // 生成长截图
                            String imagePath = generateLongScreenshot();
                            hideLoadingDialog();

                            if (imagePath != null) {
                                // 更新加载消息
                                showLoadingDialog();
                                if (loadingDialog != null) {
                                    loadingDialog.updateMessage("正在准备分享...");
                                }

                                // 保存图片到相册
                                saveImageToGallery(imagePath);

                                // 延迟隐藏加载对话框
                                new android.os.Handler().postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        hideLoadingDialog();
                                        Toast.makeText(WeekHabitStatsActivity.this, "图片已保存到相册！", Toast.LENGTH_SHORT).show();
                                    }
                                }, 1000);
                            } else {
                                Toast.makeText(WeekHabitStatsActivity.this, "图片生成失败，请重试", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            hideLoadingDialog();
                            Toast.makeText(WeekHabitStatsActivity.this, "生成图片时出错：" + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        }).start();
    }

    /**
     * 显示加载对话框
     */
    private void showLoadingDialog() {
        if (loadingDialog == null) {
            loadingDialog = new LoadingDialog(this, "正在生成图片...");
        }
        loadingDialog.show();
    }

    /**
     * 隐藏加载对话框
     */
    private void hideLoadingDialog() {
        if (loadingDialog != null && loadingDialog.isShowing()) {
            loadingDialog.dismiss();
        }
    }

    /**
     * 保存图片到相册
     */
    private void saveImageToGallery(String imagePath) {
        try {
            Uri imageUri;

            if (imagePath.startsWith("content://")) {
                // Android 10+ 使用MediaStore URI
                imageUri = Uri.parse(imagePath);
            } else {
                // Android 9及以下版本使用文件URI
                File imageFile = new File(imagePath);
                if (imageFile.exists()) {
                    imageUri = Uri.fromFile(imageFile);
                } else {
                    Toast.makeText(this, "图片文件不存在", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            // 图片已经保存到相册，不需要额外操作
            // 用户可以在相册中查看和分享
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "分享图片时出错：" + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

// 注意：使用RxPermissions后，不再需要重写onRequestPermissionsResult方法
// RxPermissions会自动处理权限申请结果

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 清理加载对话框
        if (loadingDialog != null && loadingDialog.isShowing()) {
            loadingDialog.dismiss();
        }
    }
}
