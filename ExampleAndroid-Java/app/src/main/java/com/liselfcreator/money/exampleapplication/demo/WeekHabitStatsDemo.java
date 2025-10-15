package com.liselfcreator.money.exampleapplication.demo;

import com.liselfcreator.money.exampleapplication.model.HabitWeekStats;
import com.liselfcreator.money.exampleapplication.model.WeekHabitStats;
import com.liselfcreator.money.exampleapplication.service.HabitStatsService;
import com.liselfcreator.money.exampleapplication.utils.DateUtils;

import java.util.List;

/**
 * 周习惯统计演示类
 * 展示如何使用周统计功能
 */
public class WeekHabitStatsDemo {
    
    public static void main(String[] args) {
        // 创建服务实例
        HabitStatsService service = new HabitStatsService();
        
        // 获取周统计数据
        WeekHabitStats weekStats = service.getWeekHabitStats();
        
        // 打印时间范围
        System.out.println("周统计时间范围: " + weekStats.getWeekStartDate() + " - " + weekStats.getWeekEndDate());
        System.out.println("周日期列表: " + weekStats.getWeekDays());
        System.out.println();
        
        // 打印每个习惯的统计信息
        List<HabitWeekStats> habitStatsList = weekStats.getHabitStatsList();
        System.out.println("习惯统计列表:");
        System.out.println("=====================================");
        
        for (HabitWeekStats habitStats : habitStatsList) {
            System.out.println("习惯名称: " + habitStats.getHabitName());
            System.out.println("习惯图标: " + habitStats.getIcon());
            System.out.println("连续打卡天数: " + habitStats.getContinueDays());
            System.out.println("本周打卡总天数: " + habitStats.getTotalCheckInDays());
            
            // 打印打卡状态
            List<Boolean> checkInStatus = habitStats.getCheckInStatus();
            System.out.print("打卡状态 (周一到周日): ");
            for (int i = 0; i < checkInStatus.size(); i++) {
                System.out.print(checkInStatus.get(i) ? "✓" : "✗");
                if (i < checkInStatus.size() - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
            System.out.println("-------------------------------------");
        }
        
        // 演示时间计算功能
        System.out.println("\n时间计算演示:");
        System.out.println("=====================================");
        String[] weekRange = DateUtils.getLastWeekRange();
        System.out.println("上一周时间范围: " + weekRange[0] + " - " + weekRange[1]);
        
        List<String> weekDays = DateUtils.getLastWeekDays();
        System.out.println("上一周日期列表: " + weekDays);
        
        String[] weekDayNames = DateUtils.getWeekDayNames();
        System.out.print("星期名称: ");
        for (String dayName : weekDayNames) {
            System.out.print(dayName + " ");
        }
        System.out.println();
    }
}
