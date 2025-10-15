package com.liselfcreator.money.exampleapplication.model;

import java.io.Serializable;
import java.util.List;

/**
 * 周习惯统计数据模型
 */
public class WeekHabitStats implements Serializable {
    
    // 周开始日期 (格式: MM.dd)
    private String weekStartDate;
    
    // 周结束日期 (格式: MM.dd)
    private String weekEndDate;
    
    // 周一到周日的日期列表
    private List<String> weekDays;
    
    // 习惯统计列表
    private List<HabitWeekStats> habitStatsList;
    
    public WeekHabitStats() {
    }
    
    public WeekHabitStats(String weekStartDate, String weekEndDate, List<String> weekDays, List<HabitWeekStats> habitStatsList) {
        this.weekStartDate = weekStartDate;
        this.weekEndDate = weekEndDate;
        this.weekDays = weekDays;
        this.habitStatsList = habitStatsList;
    }
    
    public String getWeekStartDate() {
        return weekStartDate;
    }
    
    public void setWeekStartDate(String weekStartDate) {
        this.weekStartDate = weekStartDate;
    }
    
    public String getWeekEndDate() {
        return weekEndDate;
    }
    
    public void setWeekEndDate(String weekEndDate) {
        this.weekEndDate = weekEndDate;
    }
    
    public List<String> getWeekDays() {
        return weekDays;
    }
    
    public void setWeekDays(List<String> weekDays) {
        this.weekDays = weekDays;
    }
    
    public List<HabitWeekStats> getHabitStatsList() {
        return habitStatsList;
    }
    
    public void setHabitStatsList(List<HabitWeekStats> habitStatsList) {
        this.habitStatsList = habitStatsList;
    }
}
