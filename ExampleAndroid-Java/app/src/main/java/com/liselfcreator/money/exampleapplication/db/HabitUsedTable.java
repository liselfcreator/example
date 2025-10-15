package com.liselfcreator.money.exampleapplication.db;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.io.Serializable;
import java.util.Random;

/**
 * 已经使用的习惯表结构
 */
public class HabitUsedTable implements Serializable {

    private String timeUsed;

    private long usedId;

    //习惯添加的时间戳
    private long timeUsedLong;

    private long habitId;

    private String id;

    private String icon;
    private String typeName;

    //连续打卡的天数
    private int continueDay;

    //习惯名称
    private String habitName;

    //习惯icon（图片或者纯色）
    private int habitRes;

    //icon类型，1是图片，0是纯色id（Color.parse("#245543")）
    private int habitResType;

    //系统习惯还是自定义习惯，type=1，系统预置，type=0，自定义
    private int type;

    private long priority;

    private int sort = 0;
    private int bgColor;
    @Nullable
    private String desc;

    //连续打卡的天数
    private int signDays;

    //今天是否完成签到
    private boolean finished;

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Nullable
    public String getDesc() {
        return desc;
    }

    public void setDesc(@Nullable String desc) {
        this.desc = desc;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public long getPriority() {
        return priority;
    }

    public void setPriority(long priority) {
        this.priority = priority;
    }

    public long getUsedId() {
        return usedId;
    }

    public void setUsedId(long usedId) {
        this.usedId = usedId;
    }

    public HabitUsedTable() {
        super();
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public int getSignDays() {
        return signDays;
    }

    public void setSignDays(int signDays) {
        this.signDays = signDays;
    }
    public int getBgColor() {
        return this.bgColor;
    }

    public void setBgColor(int bgColor) {
        this.bgColor = bgColor;
    }



    public HabitUsedTable(@NonNull String timeUsed, long timeUsedLong,
                                  long habitId, String habitName,
                                  int habitRes, int habitResType,
                                  int type, long priority,
                                  int sort) {
        this.timeUsed = timeUsed;
        this.timeUsedLong = timeUsedLong;
        this.habitId = habitId;
        this.habitName = habitName;
        this.habitRes = habitRes;
        this.habitResType = habitResType;
        this.type = type;
        this.priority = priority;
        this.sort = sort;
    }

    @Override
    public String toString() {
        return "HabitUsedTable{" +
                "timeUsed='" + timeUsed + '\'' +
                ", timeUsedLong=" + timeUsedLong +
                ", habitId=" + habitId +
                ", habitName='" + habitName + '\'' +
                ", habitRes=" + habitRes +
                ", habitResType=" + habitResType +
                ", type=" + type +
                '}';
    }

    public int getContinueDay() {
        return continueDay;
    }

    public void setContinueDay(int continueDay) {
        this.continueDay = continueDay;
    }

    public String getTimeUsed() {
        return timeUsed;
    }

    public void setTimeUsed(String timeUsed) {
        this.timeUsed = timeUsed;
    }

    public long getTimeUsedLong() {
        return timeUsedLong;
    }

    public void setTimeUsedLong(long timeUsedLong) {
        this.timeUsedLong = timeUsedLong;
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

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
