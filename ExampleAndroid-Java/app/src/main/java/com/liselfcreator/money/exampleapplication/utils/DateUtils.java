package com.liselfcreator.money.exampleapplication.utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * 日期工具类
 */
public class DateUtils {
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MM.dd", Locale.getDefault());
    private static final SimpleDateFormat FULL_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    
    /**
     * 获取上一周的时间范围
     * @return 包含周开始日期、结束日期和7天日期列表的数组
     */
    public static String[] getLastWeekRange() {
        Calendar calendar = Calendar.getInstance();
        
        // 获取当前日期是周几 (1=周日, 2=周一, ..., 7=周六)
        int currentDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        
        // 计算到上周一的偏移天数
        int daysToLastMonday = (currentDayOfWeek == 1) ? 13 : currentDayOfWeek + 5;
        
        // 获取上周一的日期
        calendar.add(Calendar.DAY_OF_MONTH, -daysToLastMonday);
        Date lastMonday = calendar.getTime();
        
        // 获取上周日的日期
        calendar.add(Calendar.DAY_OF_MONTH, 6);
        Date lastSunday = calendar.getTime();
        
        String startDate = DATE_FORMAT.format(lastMonday);
        String endDate = DATE_FORMAT.format(lastSunday);
        
        return new String[]{startDate, endDate};
    }
    
    /**
     * 获取上一周的7天日期列表
     * @return 包含7天日期的列表
     */
    public static List<String> getLastWeekDays() {
        List<String> weekDays = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        
        // 获取当前日期是周几
        int currentDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        
        // 计算到上周一的偏移天数
        int daysToLastMonday = (currentDayOfWeek == 1) ? 13 : currentDayOfWeek + 5;
        
        // 获取上周一的日期
        calendar.add(Calendar.DAY_OF_MONTH, -daysToLastMonday);
        
        // 生成7天的日期
        for (int i = 0; i < 7; i++) {
            weekDays.add(DATE_FORMAT.format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }
        
        return weekDays;
    }
    
    /**
     * 获取上一周的完整日期范围（用于数据库查询）
     * @return 包含开始日期和结束日期的数组
     */
    public static String[] getLastWeekFullDateRange() {
        Calendar calendar = Calendar.getInstance();
        
        // 获取当前日期是周几
        int currentDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        
        // 计算到上周一的偏移天数
        int daysToLastMonday = (currentDayOfWeek == 1) ? 13 : currentDayOfWeek + 5;
        
        // 获取上周一的日期
        calendar.add(Calendar.DAY_OF_MONTH, -daysToLastMonday);
        Date lastMonday = calendar.getTime();
        
        // 获取上周日的日期
        calendar.add(Calendar.DAY_OF_MONTH, 6);
        Date lastSunday = calendar.getTime();
        
        String startDate = FULL_DATE_FORMAT.format(lastMonday);
        String endDate = FULL_DATE_FORMAT.format(lastSunday);
        
        return new String[]{startDate, endDate};
    }
    
    /**
     * 获取星期几的中文表示
     * @return 星期几的中文数组
     */
    public static String[] getWeekDayNames() {
        return new String[]{"一", "二", "三", "四", "五", "六", "日"};
    }
}
