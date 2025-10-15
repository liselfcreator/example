package com.liselfcreator.money.exampleapplication.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;

/**
 * 二维码生成工具类
 */
public class QRCodeUtils {
    
    /**
     * 生成简单的二维码Bitmap
     * 注意：这里使用简单的模拟二维码，实际项目中建议使用ZXing等专业库
     */
    public static Bitmap generateQRCode(String content, int width, int height) {
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        
        // 设置背景色
        canvas.drawColor(Color.WHITE);
        
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(Color.BLACK);
        
        // 绘制简单的二维码图案（模拟）
        drawQRPattern(canvas, paint, width, height, content);
        
        return bitmap;
    }
    
    /**
     * 绘制二维码图案
     */
    private static void drawQRPattern(Canvas canvas, Paint paint, int width, int height, String content) {
        int cellSize = Math.min(width, height) / 25; // 25x25的网格
        
        // 绘制定位点（左上、右上、左下）
        drawFinderPattern(canvas, paint, 0, 0, cellSize);
        drawFinderPattern(canvas, paint, width - 7 * cellSize, 0, cellSize);
        drawFinderPattern(canvas, paint, 0, height - 7 * cellSize, cellSize);
        
        // 绘制数据区域（随机图案）
        for (int row = 0; row < 25; row++) {
            for (int col = 0; col < 25; col++) {
                // 跳过定位点区域
                if (isFinderPatternArea(row, col)) {
                    continue;
                }
                
                // 根据内容生成伪随机图案
                boolean shouldFill = (row * 25 + col + content.hashCode()) % 3 == 0;
                if (shouldFill) {
                    canvas.drawRect(col * cellSize, row * cellSize, 
                        (col + 1) * cellSize, (row + 1) * cellSize, paint);
                }
            }
        }
    }
    
    /**
     * 绘制定位点
     */
    private static void drawFinderPattern(Canvas canvas, Paint paint, int startX, int startY, int cellSize) {
        // 外框 7x7
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(startX, startY, startX + 7 * cellSize, startY + 7 * cellSize, paint);
        
        // 内框 5x5 (白色)
        paint.setColor(Color.WHITE);
        canvas.drawRect(startX + cellSize, startY + cellSize, 
            startX + 6 * cellSize, startY + 6 * cellSize, paint);
        
        // 中心点 3x3 (黑色)
        paint.setColor(Color.BLACK);
        canvas.drawRect(startX + 2 * cellSize, startY + 2 * cellSize, 
            startX + 5 * cellSize, startY + 5 * cellSize, paint);
    }
    
    /**
     * 检查是否在定位点区域
     */
    private static boolean isFinderPatternArea(int row, int col) {
        // 左上角定位点
        if (row < 7 && col < 7) return true;
        // 右上角定位点
        if (row < 7 && col >= 18) return true;
        // 左下角定位点
        if (row >= 18 && col < 7) return true;
        
        return false;
    }
    
    /**
     * 在图片上添加二维码
     */
    public static void addQRCodeToImage(Canvas canvas, int x, int y, int size) {
        String qrContent = "习惯打卡App - 让好习惯成为生活的一部分";
        Bitmap qrBitmap = generateQRCode(qrContent, size, size);
        canvas.drawBitmap(qrBitmap, x, y, null);
    }
}
