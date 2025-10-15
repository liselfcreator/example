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
import android.util.LruCache;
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
    
    /**
     * 截图进度回调接口
     */
    public interface ScreenshotProgressCallback {
        void onProgress(int current, int total);
        void onComplete(String imagePath);
        void onError(String error);
    }
    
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
            android.util.Log.d("ImageUtils", "使用MediaStore API保存图片");
            
            ContentResolver resolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put(MediaStore.MediaColumns.DISPLAY_NAME, fileName);
            contentValues.put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
            contentValues.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/习惯打卡");
            
            android.util.Log.d("ImageUtils", "插入MediaStore记录");
            Uri imageUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (imageUri == null) {
                android.util.Log.e("ImageUtils", "插入MediaStore记录失败");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "获取输出流");
                OutputStream outputStream = resolver.openOutputStream(imageUri);
            if (outputStream == null) {
                android.util.Log.e("ImageUtils", "无法获取输出流");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "开始压缩并写入图片");
            boolean compressResult = bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                    outputStream.close();
            
            if (!compressResult) {
                android.util.Log.e("ImageUtils", "图片压缩失败");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "保存成功: " + imageUri.toString());
            return imageUri.toString();
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "MediaStore保存失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Android 9及以下版本保存到相册
     */
    private static String saveImageToGalleryLegacy(Context context, Bitmap bitmap, String fileName) {
        try {
            android.util.Log.d("ImageUtils", "使用传统方式保存图片");
            
            // 检查存储权限
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (context.checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) 
                    != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    android.util.Log.e("ImageUtils", "没有存储权限");
                    return null;
                }
            }
            
            // 创建Pictures目录
            File picturesDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "习惯打卡");
            android.util.Log.d("ImageUtils", "Pictures目录: " + picturesDir.getAbsolutePath());
            
            if (!picturesDir.exists()) {
                boolean mkdirResult = picturesDir.mkdirs();
                android.util.Log.d("ImageUtils", "创建目录结果: " + mkdirResult);
            }
            
            // 保存图片
            File imageFile = new File(picturesDir, fileName);
            android.util.Log.d("ImageUtils", "图片文件路径: " + imageFile.getAbsolutePath());
            
            FileOutputStream fos = new FileOutputStream(imageFile);
            boolean compressResult = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
            
            if (!compressResult) {
                android.util.Log.e("ImageUtils", "图片压缩失败");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "图片保存成功，通知相册更新");
            
            // 通知相册更新
            context.sendBroadcast(new android.content.Intent(android.content.Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, 
                Uri.fromFile(imageFile)));
            
            return imageFile.getAbsolutePath();
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "传统方式保存失败: " + e.getMessage());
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
            android.util.Log.d("ImageUtils", "开始生成长截图，title: " + title);
            
            if (context == null) {
                android.util.Log.e("ImageUtils", "Context为空");
                return null;
            }
            
            if (view == null) {
                android.util.Log.e("ImageUtils", "View为空");
                return null;
            }
            
            // 确保View已经完成布局
            view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            
            int viewWidth = view.getMeasuredWidth();
            int viewHeight = view.getMeasuredHeight();
            
            android.util.Log.d("ImageUtils", "View尺寸: " + viewWidth + "x" + viewHeight);
            
            if (viewWidth <= 0 || viewHeight <= 0) {
                android.util.Log.e("ImageUtils", "View尺寸无效: " + viewWidth + "x" + viewHeight);
                return null;
            }
            
            // 检查内存使用
            long estimatedMemory = (long) viewWidth * viewHeight * 4; // ARGB_8888 = 4 bytes per pixel
            long maxMemory = Runtime.getRuntime().maxMemory();
            long availableMemory = maxMemory - Runtime.getRuntime().totalMemory() + Runtime.getRuntime().freeMemory();
            
            android.util.Log.d("ImageUtils", "预估内存使用: " + (estimatedMemory / 1024 / 1024) + "MB");
            android.util.Log.d("ImageUtils", "可用内存: " + (availableMemory / 1024 / 1024) + "MB");
            
            if (estimatedMemory > availableMemory) {
                android.util.Log.e("ImageUtils", "内存不足，无法创建Bitmap");
                return null;
            }
            
            // 创建长截图
            Bitmap bitmap = Bitmap.createBitmap(viewWidth, viewHeight, Bitmap.Config.ARGB_8888);
            if (bitmap == null) {
                android.util.Log.e("ImageUtils", "创建Bitmap失败");
                return null;
            }
            
            Canvas canvas = new Canvas(bitmap);
            
            // 设置背景色
            canvas.drawColor(Color.WHITE);
            
            // 绘制View内容
            view.draw(canvas);
            
            android.util.Log.d("ImageUtils", "View绘制完成，开始保存到相册");
            
            // 保存到相册
            String result = saveLongScreenshotToGallery(context, bitmap, title);
            if (result == null) {
                android.util.Log.e("ImageUtils", "保存到相册失败");
            } else {
                android.util.Log.d("ImageUtils", "保存成功: " + result);
            }
            
            return result;
        } catch (OutOfMemoryError e) {
            android.util.Log.e("ImageUtils", "内存不足: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "生成截图时出错: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 生成RecyclerView的长截图（优化版本，使用LRU缓存）
     */
    public static String generateRecyclerViewLongScreenshot(Context context, androidx.recyclerview.widget.RecyclerView recyclerView, String title) {
        try {
            android.util.Log.d("ImageUtils", "开始生成RecyclerView长截图");
            
            androidx.recyclerview.widget.RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                android.util.Log.e("ImageUtils", "RecyclerView Adapter为空");
                return null;
            }
            
            int itemCount = adapter.getItemCount();
            if (itemCount == 0) {
                android.util.Log.e("ImageUtils", "RecyclerView没有数据");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "RecyclerView item数量: " + itemCount);
            
            // 使用优化的方法生成Bitmap
            Bitmap bigBitmap = bitmapByRecyclerView(recyclerView);
            if (bigBitmap == null) {
                android.util.Log.e("ImageUtils", "生成RecyclerView Bitmap失败");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "RecyclerView Bitmap生成成功，尺寸: " + bigBitmap.getWidth() + "x" + bigBitmap.getHeight());
            
            // 保存到相册
            return saveLongScreenshotToGallery(context, bigBitmap, title);
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "生成RecyclerView长截图时出错: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 使用LRU缓存优化的RecyclerView截图方法
     */
    public static Bitmap bitmapByRecyclerView(androidx.recyclerview.widget.RecyclerView recyclerView) {
        try {
            android.util.Log.d("ImageUtils", "开始使用LRU缓存方法生成RecyclerView截图");
            
            androidx.recyclerview.widget.RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                android.util.Log.e("ImageUtils", "Adapter为空");
                return null;
            }
            
            int size = adapter.getItemCount();
            if (size == 0) {
                android.util.Log.e("ImageUtils", "Adapter没有数据");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "开始处理 " + size + " 个item");
            
            int height = 0;
            Paint paint = new Paint();
            int iHeight = 0;
            
            // 计算内存缓存大小
            final int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 1024);
            final int cacheSize = maxMemory / 8; // 使用1/8的可用内存
            android.util.Log.d("ImageUtils", "最大内存: " + maxMemory + "KB, 缓存大小: " + cacheSize + "KB");
            
            // 创建LRU缓存
            LruCache<Integer, Bitmap> bitmapCache = new LruCache<Integer, Bitmap>(cacheSize) {
                @Override
                protected int sizeOf(Integer key, Bitmap bitmap) {
                    return bitmap.getByteCount() / 1024; // 返回KB
                }
            };
            
            // 处理每个item
            for (int i = 0; i < size; i++) {
                try {
                    android.util.Log.d("ImageUtils", "处理item " + (i + 1) + "/" + size);
                    
                    // 创建ViewHolder
                    androidx.recyclerview.widget.RecyclerView.ViewHolder holder = 
                        adapter.createViewHolder(recyclerView, adapter.getItemViewType(i));
                    adapter.onBindViewHolder(holder, i);
                    
                    // 测量item
                    holder.itemView.measure(
                        View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), View.MeasureSpec.EXACTLY),
                        View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
                    holder.itemView.layout(0, 0, holder.itemView.getMeasuredWidth(),
                        holder.itemView.getMeasuredHeight());
                    
                    // 启用绘制缓存
                    holder.itemView.setDrawingCacheEnabled(true);
                    holder.itemView.buildDrawingCache();
                    Bitmap drawingCache = holder.itemView.getDrawingCache();
                    
                    // 如果绘制缓存为空，手动创建Bitmap
                    if (drawingCache == null) {
                        android.util.Log.d("ImageUtils", "绘制缓存为空，手动创建Bitmap");
                        drawingCache = Bitmap.createBitmap(
                            holder.itemView.getWidth(), 
                            holder.itemView.getHeight(), 
                            Bitmap.Config.RGB_565);
                        Canvas itemCanvas = new Canvas(drawingCache);
                        holder.itemView.draw(itemCanvas);
                    }
                    
                    if (drawingCache != null) {
                        bitmapCache.put(i, drawingCache);
                        height += holder.itemView.getMeasuredHeight();
                        android.util.Log.d("ImageUtils", "Item " + i + " 高度: " + holder.itemView.getMeasuredHeight());
                    }
                    
                } catch (Exception e) {
                    android.util.Log.e("ImageUtils", "处理item " + i + " 时出错: " + e.getMessage());
                    e.printStackTrace();
                }
            }
            
            android.util.Log.d("ImageUtils", "总高度: " + height);
            
            // 创建最终的长截图
            Bitmap bigBitmap = Bitmap.createBitmap(recyclerView.getMeasuredWidth(), height, Bitmap.Config.RGB_565);
            Canvas bigCanvas = new Canvas(bigBitmap);
            
            // 设置背景色
            android.graphics.drawable.Drawable lBackground = recyclerView.getBackground();
            if (lBackground instanceof android.graphics.drawable.ColorDrawable) {
                android.graphics.drawable.ColorDrawable lColorDrawable = (android.graphics.drawable.ColorDrawable) lBackground;
                int lColor = lColorDrawable.getColor();
                bigCanvas.drawColor(lColor);
            } else {
                bigCanvas.drawColor(Color.WHITE);
            }
            
            // 绘制所有item
            for (int i = 0; i < size; i++) {
                Bitmap bitmap = bitmapCache.get(i);
                if (bitmap != null) {
                    bigCanvas.drawBitmap(bitmap, 0f, iHeight, paint);
                    iHeight += bitmap.getHeight();
                    bitmap.recycle(); // 回收内存
                }
            }
            
            // 清理缓存
            bitmapCache.evictAll();
            
            android.util.Log.d("ImageUtils", "RecyclerView截图生成完成");
            return bigBitmap;
            
        } catch (OutOfMemoryError e) {
            android.util.Log.e("ImageUtils", "内存不足: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "生成RecyclerView截图时出错: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 计算RecyclerView的总高度
     */
    private static int calculateRecyclerViewHeight(androidx.recyclerview.widget.RecyclerView recyclerView, 
                                                  androidx.recyclerview.widget.RecyclerView.Adapter adapter, 
                                                  int itemCount) {
        try {
            int totalHeight = 0;
            int width = recyclerView.getWidth();
            
            for (int i = 0; i < itemCount; i++) {
                androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolder = 
                    adapter.onCreateViewHolder(recyclerView, adapter.getItemViewType(i));
                adapter.onBindViewHolder(viewHolder, i);
                
                View itemView = viewHolder.itemView;
                itemView.measure(
                    View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
                );
                
                totalHeight += itemView.getMeasuredHeight();
            }
            
            return totalHeight;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    /**
     * 生成RecyclerView的长截图（简化版本）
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
     * 生成ScrollView的长截图
     */
    public static String generateScrollViewLongScreenshot(Context context, android.widget.ScrollView scrollView, String title) {
        try {
            // 获取ScrollView的子View
            View childView = scrollView.getChildAt(0);
            if (childView == null) {
                return null;
            }
            
            // 保存当前滚动位置
            int originalScrollY = scrollView.getScrollY();
            
            // 滚动到顶部
            scrollView.scrollTo(0, 0);
            
            // 等待滚动完成
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            // 获取子View的实际尺寸
            int width = scrollView.getWidth();
            int height = childView.getHeight();
            
            if (width <= 0 || height <= 0) {
                return null;
            }
            
            // 创建长截图Bitmap
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(Color.WHITE);
            
            // 绘制ScrollView内容
            scrollView.draw(canvas);
            
            // 恢复原始滚动位置
            scrollView.scrollTo(0, originalScrollY);
            
            // 保存到相册
            return saveLongScreenshotToGallery(context, bitmap, title);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 生成NestedScrollView的长截图
     */
    public static String generateNestedScrollViewLongScreenshot(Context context, androidx.core.widget.NestedScrollView nestedScrollView, String title) {
        try {
            // 获取NestedScrollView的子View
            View childView = nestedScrollView.getChildAt(0);
            if (childView == null) {
                return null;
            }
            
            // 保存当前滚动位置
            int originalScrollY = nestedScrollView.getScrollY();
            
            // 滚动到顶部
            nestedScrollView.scrollTo(0, 0);
            
            // 等待滚动完成
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            // 获取子View的实际尺寸
            int width = nestedScrollView.getWidth();
            int height = childView.getHeight();
            
            if (width <= 0 || height <= 0) {
                return null;
            }
            
            // 创建长截图Bitmap
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(Color.WHITE);
            
            // 绘制NestedScrollView内容
            nestedScrollView.draw(canvas);
            
            // 恢复原始滚动位置
            nestedScrollView.scrollTo(0, originalScrollY);
            
            // 保存到相册
            return saveLongScreenshotToGallery(context, bitmap, title);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 带进度回调的RecyclerView长截图（优化版本）
     */
    public static void generateRecyclerViewLongScreenshotWithCallback(Context context, 
                                                                     androidx.recyclerview.widget.RecyclerView recyclerView, 
                                                                     String title, 
                                                                     ScreenshotProgressCallback callback) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    android.util.Log.d("ImageUtils", "开始带进度回调的RecyclerView长截图");
                    
                    androidx.recyclerview.widget.RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter == null) {
                        callback.onError("Adapter为空");
                        return;
                    }
                    
                    int itemCount = adapter.getItemCount();
                    if (itemCount == 0) {
                        callback.onError("列表为空");
                        return;
                    }
                    
                    android.util.Log.d("ImageUtils", "开始处理 " + itemCount + " 个item");
                    
                    // 使用优化的LRU缓存方法
                    Bitmap bigBitmap = bitmapByRecyclerViewWithProgress(recyclerView, callback);
                    if (bigBitmap == null) {
                        callback.onError("生成RecyclerView Bitmap失败");
                        return;
                    }
                    
                    android.util.Log.d("ImageUtils", "RecyclerView Bitmap生成成功，开始保存");
                    
                    // 保存到相册
                    String imagePath = saveLongScreenshotToGallery(context, bigBitmap, title);
                    if (imagePath != null) {
                        callback.onComplete(imagePath);
                    } else {
                        callback.onError("保存图片失败");
                    }
                } catch (Exception e) {
                    android.util.Log.e("ImageUtils", "带进度回调的RecyclerView长截图出错: " + e.getMessage());
                    e.printStackTrace();
                    callback.onError("生成截图时出错：" + e.getMessage());
                }
            }
        }).start();
    }
    
    /**
     * 带进度回调的LRU缓存RecyclerView截图方法
     */
    public static Bitmap bitmapByRecyclerViewWithProgress(androidx.recyclerview.widget.RecyclerView recyclerView, 
                                                         ScreenshotProgressCallback callback) {
        try {
            android.util.Log.d("ImageUtils", "开始带进度回调的LRU缓存RecyclerView截图");
            
            androidx.recyclerview.widget.RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                android.util.Log.e("ImageUtils", "Adapter为空");
                return null;
            }
            
            int size = adapter.getItemCount();
            if (size == 0) {
                android.util.Log.e("ImageUtils", "Adapter没有数据");
                return null;
            }
            
            int height = 0;
            Paint paint = new Paint();
            int iHeight = 0;
            
            // 计算内存缓存大小
            final int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 1024);
            final int cacheSize = maxMemory / 8; // 使用1/8的可用内存
            android.util.Log.d("ImageUtils", "最大内存: " + maxMemory + "KB, 缓存大小: " + cacheSize + "KB");
            
            // 创建LRU缓存
            LruCache<Integer, Bitmap> bitmapCache = new LruCache<Integer, Bitmap>(cacheSize) {
                @Override
                protected int sizeOf(Integer key, Bitmap bitmap) {
                    return bitmap.getByteCount() / 1024; // 返回KB
                }
            };
            
            // 处理每个item
            for (int i = 0; i < size; i++) {
                try {
                    // 更新进度
                    callback.onProgress(i + 1, size);
                    
                    android.util.Log.d("ImageUtils", "处理item " + (i + 1) + "/" + size);
                    
                    // 创建ViewHolder
                    androidx.recyclerview.widget.RecyclerView.ViewHolder holder = 
                        adapter.createViewHolder(recyclerView, adapter.getItemViewType(i));
                    adapter.onBindViewHolder(holder, i);
                    
                    // 测量item
                    holder.itemView.measure(
                        View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), View.MeasureSpec.EXACTLY),
                        View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
                    holder.itemView.layout(0, 0, holder.itemView.getMeasuredWidth(),
                        holder.itemView.getMeasuredHeight());
                    
                    // 启用绘制缓存
                    holder.itemView.setDrawingCacheEnabled(true);
                    holder.itemView.buildDrawingCache();
                    Bitmap drawingCache = holder.itemView.getDrawingCache();
                    
                    // 如果绘制缓存为空，手动创建Bitmap
                    if (drawingCache == null) {
                        android.util.Log.d("ImageUtils", "绘制缓存为空，手动创建Bitmap");
                        drawingCache = Bitmap.createBitmap(
                            holder.itemView.getWidth(), 
                            holder.itemView.getHeight(), 
                            Bitmap.Config.RGB_565);
                        Canvas itemCanvas = new Canvas(drawingCache);
                        holder.itemView.draw(itemCanvas);
                    }
                    
                    if (drawingCache != null) {
                        bitmapCache.put(i, drawingCache);
                        height += holder.itemView.getMeasuredHeight();
                        android.util.Log.d("ImageUtils", "Item " + i + " 高度: " + holder.itemView.getMeasuredHeight());
                    }
                    
                } catch (Exception e) {
                    android.util.Log.e("ImageUtils", "处理item " + i + " 时出错: " + e.getMessage());
                    e.printStackTrace();
                }
            }
            
            android.util.Log.d("ImageUtils", "总高度: " + height);
            
            // 创建最终的长截图
            Bitmap bigBitmap = Bitmap.createBitmap(recyclerView.getMeasuredWidth(), height, Bitmap.Config.RGB_565);
            Canvas bigCanvas = new Canvas(bigBitmap);
            
            // 设置背景色
            android.graphics.drawable.Drawable lBackground = recyclerView.getBackground();
            if (lBackground instanceof android.graphics.drawable.ColorDrawable) {
                android.graphics.drawable.ColorDrawable lColorDrawable = (android.graphics.drawable.ColorDrawable) lBackground;
                int lColor = lColorDrawable.getColor();
                bigCanvas.drawColor(lColor);
            } else {
                bigCanvas.drawColor(Color.WHITE);
            }
            
            // 绘制所有item
            for (int i = 0; i < size; i++) {
                Bitmap bitmap = bitmapCache.get(i);
                if (bitmap != null) {
                    bigCanvas.drawBitmap(bitmap, 0f, iHeight, paint);
                    iHeight += bitmap.getHeight();
                    bitmap.recycle(); // 回收内存
                }
            }
            
            // 清理缓存
            bitmapCache.evictAll();
            
            android.util.Log.d("ImageUtils", "带进度回调的RecyclerView截图生成完成");
            return bigBitmap;
            
        } catch (OutOfMemoryError e) {
            android.util.Log.e("ImageUtils", "内存不足: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "生成带进度回调的RecyclerView截图时出错: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 智能长截图方法（自动识别View类型）
     */
    public static String generateSmartLongScreenshot(Context context, View view, String title) {
        try {
            if (view instanceof androidx.recyclerview.widget.RecyclerView) {
                return generateRecyclerViewLongScreenshot(context, (androidx.recyclerview.widget.RecyclerView) view, title);
            } else if (view instanceof android.widget.ScrollView) {
                return generateScrollViewLongScreenshot(context, (android.widget.ScrollView) view, title);
            } else if (view instanceof androidx.core.widget.NestedScrollView) {
                return generateNestedScrollViewLongScreenshot(context, (androidx.core.widget.NestedScrollView) view, title);
            } else {
                // 使用通用方法
                return generateLongScreenshot(context, view, title);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 带进度回调的智能长截图方法
     */
    public static void generateSmartLongScreenshotWithCallback(Context context, View view, String title, ScreenshotProgressCallback callback) {
        if (view instanceof androidx.recyclerview.widget.RecyclerView) {
            generateRecyclerViewLongScreenshotWithCallback(context, (androidx.recyclerview.widget.RecyclerView) view, title, callback);
        } else {
            // 对于非RecyclerView，使用同步方法
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        String result = generateSmartLongScreenshot(context, view, title);
                        if (result != null) {
                            callback.onComplete(result);
                        } else {
                            callback.onError("生成截图失败");
                        }
                    } catch (Exception e) {
                        callback.onError("生成截图时出错：" + e.getMessage());
                    }
                }
            }).start();
        }
    }
    
    /**
     * 调试版本的长截图方法
     */
    public static String generateLongScreenshotDebug(Context context, View view, String title) {
        try {
            android.util.Log.d("ImageUtils", "=== 开始调试长截图 ===");
            android.util.Log.d("ImageUtils", "Context: " + (context != null ? "有效" : "空"));
            android.util.Log.d("ImageUtils", "View: " + (view != null ? "有效" : "空"));
            android.util.Log.d("ImageUtils", "Title: " + title);
            
            if (context == null) {
                android.util.Log.e("ImageUtils", "Context为空，无法继续");
                return null;
            }
            
            if (view == null) {
                android.util.Log.e("ImageUtils", "View为空，无法继续");
                return null;
            }
            
            // 检查权限
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                boolean hasPermission = context.checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) 
                    == android.content.pm.PackageManager.PERMISSION_GRANTED;
                android.util.Log.d("ImageUtils", "存储权限: " + (hasPermission ? "已授予" : "未授予"));
                
                if (!hasPermission) {
                    android.util.Log.e("ImageUtils", "没有存储权限，无法保存图片");
                    return null;
                }
            }
            
            // 检查View状态
            android.util.Log.d("ImageUtils", "View可见性: " + view.getVisibility());
            android.util.Log.d("ImageUtils", "View是否已布局: " + view.isLaidOut());
            
            // 强制测量和布局
            view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            
            int viewWidth = view.getMeasuredWidth();
            int viewHeight = view.getMeasuredHeight();
            
            android.util.Log.d("ImageUtils", "View尺寸: " + viewWidth + "x" + viewHeight);
            
            if (viewWidth <= 0 || viewHeight <= 0) {
                android.util.Log.e("ImageUtils", "View尺寸无效，无法创建Bitmap");
                return null;
            }
            
            // 检查内存
            long estimatedMemory = (long) viewWidth * viewHeight * 4;
            long maxMemory = Runtime.getRuntime().maxMemory();
            long availableMemory = maxMemory - Runtime.getRuntime().totalMemory() + Runtime.getRuntime().freeMemory();
            
            android.util.Log.d("ImageUtils", "预估内存使用: " + (estimatedMemory / 1024 / 1024) + "MB");
            android.util.Log.d("ImageUtils", "最大内存: " + (maxMemory / 1024 / 1024) + "MB");
            android.util.Log.d("ImageUtils", "可用内存: " + (availableMemory / 1024 / 1024) + "MB");
            
            if (estimatedMemory > availableMemory) {
                android.util.Log.e("ImageUtils", "内存不足，无法创建Bitmap");
                return null;
            }
            
            // 创建Bitmap
            android.util.Log.d("ImageUtils", "开始创建Bitmap");
            Bitmap bitmap = Bitmap.createBitmap(viewWidth, viewHeight, Bitmap.Config.ARGB_8888);
            if (bitmap == null) {
                android.util.Log.e("ImageUtils", "创建Bitmap失败");
                return null;
            }
            
            android.util.Log.d("ImageUtils", "Bitmap创建成功，开始绘制");
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(Color.WHITE);
            view.draw(canvas);
            
            android.util.Log.d("ImageUtils", "View绘制完成，开始保存");
            
            // 保存到相册
            String result = saveLongScreenshotToGallery(context, bitmap, title);
            
            android.util.Log.d("ImageUtils", "=== 调试长截图完成 ===");
            return result;
            
        } catch (OutOfMemoryError e) {
            android.util.Log.e("ImageUtils", "内存不足: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "调试截图时出错: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 保存长截图到相册
     */
    private static String saveLongScreenshotToGallery(Context context, Bitmap bitmap, String title) {
        try {
            android.util.Log.d("ImageUtils", "开始保存长截图到相册");
            
            if (bitmap == null || bitmap.isRecycled()) {
                android.util.Log.e("ImageUtils", "Bitmap为空或已回收");
                return null;
            }
            
            String fileName = title + "_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".png";
            android.util.Log.d("ImageUtils", "文件名: " + fileName);
            
            String result;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                // Android 10及以上版本，使用MediaStore API
                android.util.Log.d("ImageUtils", "使用MediaStore API保存");
                result = saveImageToGalleryQ(context, bitmap, fileName);
            } else {
                // Android 9及以下版本，使用传统方式
                android.util.Log.d("ImageUtils", "使用传统方式保存");
                result = saveImageToGalleryLegacy(context, bitmap, fileName);
            }
            
            if (result == null) {
                android.util.Log.e("ImageUtils", "保存到相册失败");
            } else {
                android.util.Log.d("ImageUtils", "保存成功: " + result);
            }
            
            return result;
        } catch (Exception e) {
            android.util.Log.e("ImageUtils", "保存到相册时出错: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
