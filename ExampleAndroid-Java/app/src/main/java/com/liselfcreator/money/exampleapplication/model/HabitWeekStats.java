package com.liselfcreator.money.exampleapplication.model;

import java.io.Serializable;
import java.util.List;

/**
 * 单个习惯的周统计数据
 */
public class HabitWeekStats implements Serializable {
    
    // 习惯ID
    private long habitId;
    
    // 习惯名称
    private String habitName;
    
    // 习惯图标
    private String icon;
    
    // 习惯图标资源ID
    private int habitRes;
    
    // 图标类型，1是图片，0是纯色
    private int habitResType;
    
    // 背景颜色
    private int bgColor;
    
    // 周一到周日的打卡状态 (true表示已打卡，false表示未打卡)
    private List<Boolean> checkInStatus;
    
    // 连续打卡天数
    private int continueDays;
    
    // 本周打卡总天数
    private int totalCheckInDays;
    
    public HabitWeekStats() {
    }
    
    public HabitWeekStats(long habitId, String habitName, String icon, int habitRes, 
                          int habitResType, int bgColor, List<Boolean> checkInStatus, 
                          int continueDays, int totalCheckInDays) {
        this.habitId = habitId;
        this.habitName = habitName;
        this.icon = icon;
        this.habitRes = habitRes;
        this.habitResType = habitResType;
        this.bgColor = bgColor;
        this.checkInStatus = checkInStatus;
        this.continueDays = continueDays;
        this.totalCheckInDays = totalCheckInDays;
    }
    
    public long getHabitId() {
        return habitId;
    }
    
    public void setHabitId(long habitId) {
        this.habitId = habitId;
    }
    
    public String getHabitName() {
        return habitName;
    }
    
    public void setHabitName(String habitName) {
        this.habitName = habitName;
    }
    
    public String getIcon() {
        return icon;
    }
    
    public void setIcon(String icon) {
        this.icon = icon;
    }
    
    public int getHabitRes() {
        return habitRes;
    }
    
    public void setHabitRes(int habitRes) {
        this.habitRes = habitRes;
    }
    
    public int getHabitResType() {
        return habitResType;
    }
    
    public void setHabitResType(int habitResType) {
        this.habitResType = habitResType;
    }
    
    public int getBgColor() {
        return bgColor;
    }
    
    public void setBgColor(int bgColor) {
        this.bgColor = bgColor;
    }
    
    public List<Boolean> getCheckInStatus() {
        return checkInStatus;
    }
    
    public void setCheckInStatus(List<Boolean> checkInStatus) {
        this.checkInStatus = checkInStatus;
    }
    
    public int getContinueDays() {
        return continueDays;
    }
    
    public void setContinueDays(int continueDays) {
        this.continueDays = continueDays;
    }
    
    public int getTotalCheckInDays() {
        return totalCheckInDays;
    }
    
    public void setTotalCheckInDays(int totalCheckInDays) {
        this.totalCheckInDays = totalCheckInDays;
    }
}
