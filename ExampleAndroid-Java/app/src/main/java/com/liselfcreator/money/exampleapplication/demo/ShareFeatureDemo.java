package com.liselfcreator.money.exampleapplication.demo;

import com.liselfcreator.money.exampleapplication.model.HabitWeekStats;
import com.liselfcreator.money.exampleapplication.model.WeekHabitStats;
import com.liselfcreator.money.exampleapplication.service.HabitStatsService;
import com.liselfcreator.money.exampleapplication.utils.ImageUtils;
import com.liselfcreator.money.exampleapplication.utils.QRCodeUtils;

import java.util.List;

/**
 * 分享功能演示类
 * 展示如何使用分享功能
 */
public class ShareFeatureDemo {
    
    public static void main(String[] args) {
        // 创建服务实例
        HabitStatsService service = new HabitStatsService();
        
        // 获取周统计数据
        WeekHabitStats weekStats = service.getWeekHabitStats();
        
        System.out.println("=== 分享功能演示 ===");
        System.out.println("时间范围: " + weekStats.getWeekStartDate() + " - " + weekStats.getWeekEndDate());
        System.out.println("习惯总数: " + weekStats.getHabitStatsList().size());
        System.out.println();
        
        // 显示部分习惯的打卡情况
        List<HabitWeekStats> habitStatsList = weekStats.getHabitStatsList();
        System.out.println("前5个习惯的打卡情况:");
        System.out.println("=====================================");
        
        for (int i = 0; i < Math.min(5, habitStatsList.size()); i++) {
            HabitWeekStats habitStats = habitStatsList.get(i);
            System.out.println("习惯: " + habitStats.getHabitName());
            System.out.println("图标: " + habitStats.getIcon());
            System.out.println("连续打卡天数: " + habitStats.getContinueDays());
            System.out.println("本周打卡总天数: " + habitStats.getTotalCheckInDays());
            
            // 显示打卡状态
            List<Boolean> checkInStatus = habitStats.getCheckInStatus();
            System.out.print("打卡状态 (周一到周日): ");
            for (int j = 0; j < checkInStatus.size(); j++) {
                System.out.print(checkInStatus.get(j) ? "✓" : "✗");
                if (j < checkInStatus.size() - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
            System.out.println("-------------------------------------");
        }
        
        System.out.println("\n=== 分享功能说明 ===");
        System.out.println("1. 点击右下角的分享按钮");
        System.out.println("2. 系统会申请存储权限");
        System.out.println("3. 生成包含以下内容的图片:");
        System.out.println("   - Frog标签和时间范围");
        System.out.println("   - 星期标题行");
        System.out.println("   - 所有习惯的打卡统计");
        System.out.println("   - 底部二维码");
        System.out.println("4. 自动打开分享选择器");
        System.out.println("5. 可以选择微信、QQ、微博等应用分享");
        
        System.out.println("\n=== 图片生成特性 ===");
        System.out.println("• 图片尺寸: 800x1200像素");
        System.out.println("• 背景色: 白色");
        System.out.println("• 已打卡: 绿色方块 + 数字'1'");
        System.out.println("• 未打卡: 灰色方块");
        System.out.println("• 二维码: 包含App推广信息");
        System.out.println("• 文件格式: PNG");
        System.out.println("• 保存位置: 应用外部存储目录");
        
        System.out.println("\n=== 权限说明 ===");
        System.out.println("• Android 11+: 需要MANAGE_EXTERNAL_STORAGE权限");
        System.out.println("• Android 10及以下: 需要WRITE_EXTERNAL_STORAGE权限");
        System.out.println("• 权限用于保存生成的图片文件");
        System.out.println("• 分享时使用系统分享功能，无需额外权限");
    }
}
