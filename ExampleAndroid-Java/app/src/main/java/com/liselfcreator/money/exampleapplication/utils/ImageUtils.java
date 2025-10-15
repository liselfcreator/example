package com.liselfcreator.money.exampleapplication.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.liselfcreator.money.exampleapplication.R;
import com.liselfcreator.money.exampleapplication.model.HabitWeekStats;
import com.liselfcreator.money.exampleapplication.model.WeekHabitStats;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * 图片生成工具类
 */
public class ImageUtils {
    
    private static final int IMAGE_WIDTH = 800;
    private static final int MARGIN = 40;
    private static final int ROW_HEIGHT = 60;
    private static final int HEADER_HEIGHT = 120;
    private static final int FOOTER_HEIGHT = 200;
    
    /**
     * 生成打卡统计图片并保存到相册
     */
    public static String generateHabitStatsImage(Context context, WeekHabitStats weekStats) {
        try {
            // 计算动态高度
            int totalHeight = calculateImageHeight(weekStats.getHabitStatsList());
            
            // 创建图片
            Bitmap bitmap = Bitmap.createBitmap(IMAGE_WIDTH, totalHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            
            // 设置背景色
            canvas.drawColor(Color.WHITE);
            
            // 绘制标题
            drawHeader(canvas, weekStats);
            
            // 绘制习惯列表
            drawHabitList(canvas, weekStats.getHabitStatsList());
            
            // 绘制二维码
            drawQRCode(canvas, totalHeight);
            
            // 保存到相册
            return saveImageToGallery(context, bitmap);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 计算图片总高度
     */
    private static int calculateImageHeight(List<HabitWeekStats> habitStatsList) {
        // 基础高度：标题 + 底部二维码
        int baseHeight = HEADER_HEIGHT + FOOTER_HEIGHT;
        
        // 习惯列表高度：每个习惯占一行
        int listHeight = habitStatsList.size() * ROW_HEIGHT;
        
        // 添加一些边距
        int margin = 40;
        
        return baseHeight + listHeight + margin;
    }
    
    /**
     * 保存图片到相册
     */
    private static String saveImageToGallery(Context context, Bitmap bitmap) {
        try {
            String fileName = "习惯打卡统计_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".png";
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                // Android 10及以上版本，使用MediaStore API
                return saveImageToGalleryQ(context, bitmap, fileName);
            } else {
                // Android 9及以下版本，使用传统方式
                return saveImageToGalleryLegacy(context, bitmap, fileName);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Android 10及以上版本保存到相册
     */
    private static String saveImageToGalleryQ(Context context, Bitmap bitmap, String fileName) {
        try {
            ContentResolver resolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put(MediaStore.MediaColumns.DISPLAY_NAME, fileName);
            contentValues.put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
            contentValues.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/习惯打卡");
            
            Uri imageUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (imageUri != null) {
                OutputStream outputStream = resolver.openOutputStream(imageUri);
                if (outputStream != null) {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                    outputStream.close();
                    return imageUri.toString();
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Android 9及以下版本保存到相册
     */
    private static String saveImageToGalleryLegacy(Context context, Bitmap bitmap, String fileName) {
        try {
            // 创建Pictures目录
            File picturesDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "习惯打卡");
            if (!picturesDir.exists()) {
                picturesDir.mkdirs();
            }
            
            // 保存图片
            File imageFile = new File(picturesDir, fileName);
            FileOutputStream fos = new FileOutputStream(imageFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
            
            // 通知相册更新
            context.sendBroadcast(new android.content.Intent(android.content.Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, 
                Uri.fromFile(imageFile)));
            
            return imageFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 绘制标题区域
     */
    private static void drawHeader(Canvas canvas, WeekHabitStats weekStats) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        
        // 绘制Frog标签
        paint.setColor(Color.parseColor("#4CAF50"));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRoundRect(50, 30, 150, 80, 20, 20, paint);
        
        // 绘制Frog文字
        paint.setColor(Color.WHITE);
        paint.setTextSize(24);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText("Frog", 80, 60, paint);
        
        // 绘制日期范围
        paint.setColor(Color.BLACK);
        paint.setTextSize(28);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        String dateRange = weekStats.getWeekStartDate() + " - " + weekStats.getWeekEndDate();
        canvas.drawText(dateRange, 180, 60, paint);
        
        // 绘制星期标题
        paint.setTextSize(16);
        paint.setTypeface(Typeface.DEFAULT);
        String[] weekDays = {"一", "二", "三", "四", "五", "六", "日"};
        int startX = 200;
        for (int i = 0; i < weekDays.length; i++) {
            canvas.drawText(weekDays[i], startX + i * 60, 100, paint);
        }
    }
    
    /**
     * 绘制习惯列表
     */
    private static void drawHabitList(Canvas canvas, List<HabitWeekStats> habitStatsList) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        
        int y = HEADER_HEIGHT + 20;
        
        // 显示所有习惯，不再限制数量
        for (int i = 0; i < habitStatsList.size(); i++) {
            HabitWeekStats habitStats = habitStatsList.get(i);
            
            // 绘制习惯图标和名称
            paint.setColor(Color.BLACK);
            paint.setTextSize(18);
            paint.setTypeface(Typeface.DEFAULT);
            canvas.drawText(habitStats.getIcon() + " " + habitStats.getHabitName(), 50, y, paint);
            
            // 绘制打卡状态
            List<Boolean> checkInStatus = habitStats.getCheckInStatus();
            int startX = 200;
            for (int j = 0; j < checkInStatus.size(); j++) {
                if (checkInStatus.get(j)) {
                    // 已打卡 - 绿色方块
                    paint.setColor(Color.parseColor("#4CAF50"));
                    paint.setStyle(Paint.Style.FILL);
                    canvas.drawRect(startX + j * 60, y - 20, startX + j * 60 + 30, y + 10, paint);
                    
                    // 绘制"1"
                    paint.setColor(Color.WHITE);
                    paint.setTextSize(16);
                    paint.setTypeface(Typeface.DEFAULT_BOLD);
                    canvas.drawText("1", startX + j * 60 + 10, y - 5, paint);
                } else {
                    // 未打卡 - 灰色方块
                    paint.setColor(Color.parseColor("#E0E0E0"));
                    paint.setStyle(Paint.Style.FILL);
                    canvas.drawRect(startX + j * 60, y - 20, startX + j * 60 + 30, y + 10, paint);
                }
            }
            
            y += ROW_HEIGHT;
        }
    }
    
    /**
     * 绘制二维码
     */
    private static void drawQRCode(Canvas canvas, int totalHeight) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        
        // 计算二维码位置（在图片底部）
        int qrTop = totalHeight - 150;
        int qrBottom = totalHeight - 20;
        
        // 绘制二维码背景
        paint.setColor(Color.WHITE);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(IMAGE_WIDTH - 150, qrTop, IMAGE_WIDTH - 20, qrBottom, paint);
        
        // 绘制二维码边框
        paint.setColor(Color.BLACK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        canvas.drawRect(IMAGE_WIDTH - 150, qrTop, IMAGE_WIDTH - 20, qrBottom, paint);
        
        // 绘制二维码占位文字
        paint.setColor(Color.BLACK);
        paint.setTextSize(12);
        paint.setTypeface(Typeface.DEFAULT);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawText("QR Code", IMAGE_WIDTH - 100, qrTop + 60, paint);
        
        // 绘制App信息
        paint.setTextSize(14);
        canvas.drawText("习惯打卡App", IMAGE_WIDTH - 100, qrTop + 90, paint);
    }
    
    /**
     * 将View转换为Bitmap
     */
    public static Bitmap viewToBitmap(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);
        
        return bitmap;
    }
    
    /**
     * 生成长截图（支持ScrollView或RecyclerView）
     */
    public static String generateLongScreenshot(Context context, View view, String title) {
        try {
            // 确保View已经完成布局
            view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            
            int viewWidth = view.getMeasuredWidth();
            int viewHeight = view.getMeasuredHeight();
            
            if (viewWidth <= 0 || viewHeight <= 0) {
                return null;
            }
            
            // 创建长截图
            Bitmap bitmap = Bitmap.createBitmap(viewWidth, viewHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            
            // 设置背景色
            canvas.drawColor(Color.WHITE);
            
            // 绘制View内容
            view.draw(canvas);
            
            // 保存到相册
            return saveLongScreenshotToGallery(context, bitmap, title);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 生成RecyclerView的长截图
     */
    private static String generateRecyclerViewScreenshot(Context context, androidx.recyclerview.widget.RecyclerView recyclerView, String title) {
        try {
            androidx.recyclerview.widget.RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                return null;
            }
            
            int itemCount = adapter.getItemCount();
            if (itemCount == 0) {
                return null;
            }
            
            // 获取RecyclerView的宽度
            int width = recyclerView.getWidth();
            if (width <= 0) {
                return null;
            }
            
            // 使用更简单的方法：直接截取RecyclerView的可见内容
            return generateRecyclerViewScreenshotSimple(context, recyclerView, title);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 简单的RecyclerView截图方法
     */
    private static String generateRecyclerViewScreenshotSimple(Context context, androidx.recyclerview.widget.RecyclerView recyclerView, String title) {
        try {
            // 获取RecyclerView的宽度
            int width = recyclerView.getWidth();
            if (width <= 0) {
                return null;
            }
            
            // 使用View的draw方法直接截图
            return generateViewScreenshot(context, recyclerView, title);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 使用View的draw方法截图
     */
    private static String generateViewScreenshot(Context context, View view, String title) {
        try {
            // 获取View的尺寸
            int width = view.getWidth();
            int height = view.getHeight();
            
            if (width <= 0 || height <= 0) {
                return null;
            }
            
            // 创建Bitmap
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            
            // 设置背景色
            canvas.drawColor(Color.WHITE);
            
            // 绘制View
            view.draw(canvas);
            
            // 保存到相册
            return saveLongScreenshotToGallery(context, bitmap, title);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 保存长截图到相册
     */
    private static String saveLongScreenshotToGallery(Context context, Bitmap bitmap, String title) {
        try {
            String fileName = title + "_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".png";
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                // Android 10及以上版本，使用MediaStore API
                return saveImageToGalleryQ(context, bitmap, fileName);
            } else {
                // Android 9及以下版本，使用传统方式
                return saveImageToGalleryLegacy(context, bitmap, fileName);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
