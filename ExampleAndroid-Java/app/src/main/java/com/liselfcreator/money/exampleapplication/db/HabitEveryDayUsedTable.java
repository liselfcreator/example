package com.liselfcreator.money.exampleapplication.db;

import androidx.annotation.Nullable;

import java.io.Serializable;

/**
 * 每日打卡习惯,签到打卡
 */
public class HabitEveryDayUsedTable implements Serializable {

    private long usedId;

    private String day;
    private String habitName;

    private long habitId;

    //习惯生成的时间戳
    private long time;

    //习惯添加的日期yyyy-MM-dd: HH:mm:ss
    private String dayTime;

    @Nullable
    private String desc;

    private String id;

    private String icon;
    private String typeName;

    //连续打卡的天数
    private int continueDay;


    //习惯icon（图片或者纯色）
    private int habitRes;

    //icon类型，1是图片，0是纯色id（Color.parse("#245543")）
    private int habitResType;

    //系统习惯还是自定义习惯，type=1，系统预置，type=0，自定义
    private int type;

    private long priority;

    private int sort = 0;
    private int bgColor;

    //连续打卡的天数
    private int signDays;

    //今天是否完成签到
    private boolean finished;

    private String sentenceId;
    private String sentenceUrl;

    public String getSentenceId() {
        return sentenceId;
    }

    public void setSentenceId(String sentenceId) {
        this.sentenceId = sentenceId;
    }

    public String getSentenceUrl() {
        return sentenceUrl;
    }

    public void setSentenceUrl(String sentenceUrl) {
        this.sentenceUrl = sentenceUrl;
    }

    private int total;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public int getContinueDay() {
        return continueDay;
    }

    public void setContinueDay(int continueDay) {
        this.continueDay = continueDay;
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

    public long getPriority() {
        return priority;
    }

    public void setPriority(long priority) {
        this.priority = priority;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public int getBgColor() {
        return bgColor;
    }

    public void setBgColor(int bgColor) {
        this.bgColor = bgColor;
    }

    public int getSignDays() {
        return signDays;
    }

    public void setSignDays(int signDays) {
        this.signDays = signDays;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public long getUsedId() {
        return usedId;
    }

    public void setUsedId(long usedId) {
        this.usedId = usedId;
    }

    public String getHabitName() {
        return habitName;
    }

    public void setHabitName(String habitName) {
        this.habitName = habitName;
    }

    public HabitEveryDayUsedTable() {
        super();
    }

    @Override
    public String toString() {
        return "EveryDayHabitUsedTable{" +
                "day='" + day + '\'' +
                ", habitId=" + habitId +
                ", time=" + time +
                ", dayTime='" + dayTime + '\'' +
                ", type=" + type +
                '}';
    }


    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public long getHabitId() {
        return habitId;
    }

    public void setHabitId(long habitId) {
        this.habitId = habitId;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getDayTime() {
        return dayTime;
    }

    public void setDayTime(String dayTime) {
        this.dayTime = dayTime;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
