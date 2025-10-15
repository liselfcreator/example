package com.liselfcreator.money.exampleapplication.service;

import com.liselfcreator.money.exampleapplication.db.HabitEveryDayUsedTable;
import com.liselfcreator.money.exampleapplication.db.HabitUsedTable;
import com.liselfcreator.money.exampleapplication.model.HabitWeekStats;
import com.liselfcreator.money.exampleapplication.model.WeekHabitStats;
import com.liselfcreator.money.exampleapplication.utils.DateUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 习惯统计服务类
 */
public class HabitStatsService {

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    /**
     * 获取周习惯统计数据
     *
     * @return 周习惯统计数据
     */
    public WeekHabitStats getWeekHabitStats() {
        // 获取上一周的时间范围
        String[] weekRange = DateUtils.getLastWeekRange();
        String weekStartDate = weekRange[0];
        String weekEndDate = weekRange[1];

        // 获取上一周的7天日期
        List<String> weekDays = DateUtils.getLastWeekDays();

        // 模拟从数据库查询习惯列表
        List<HabitUsedTable> habitList = getMockHabitList();

        // 模拟从数据库查询打卡记录
        List<HabitEveryDayUsedTable> checkInRecords = getMockCheckInRecords();

        // 构建习惯周统计数据
        List<HabitWeekStats> habitStatsList = buildHabitWeekStats(habitList, checkInRecords, weekDays);

        return new WeekHabitStats(weekStartDate, weekEndDate, weekDays, habitStatsList);
    }

    /**
     * 模拟获取习惯列表数据
     */
    private List<HabitUsedTable> getMockHabitList() {
        List<HabitUsedTable> habitList = new ArrayList<>();

        // 原始11个习惯
        habitList.add(createMockHabit(1L, "泡脚", "🦶", 0, 0, 0xFF4CAF50));
        habitList.add(createMockHabit(2L, "喝水 2000ml", "💧", 0, 0, 0xFF2196F3));
        habitList.add(createMockHabit(3L, "23点前睡觉", "💤", 0, 0, 0xFF9C27B0));
        habitList.add(createMockHabit(4L, "英语听读", "👂", 0, 0, 0xFFFF9800));
        habitList.add(createMockHabit(5L, "6点起床", "🐥", 0, 0, 0xFFFF5722));
        habitList.add(createMockHabit(6L, "敷面膜", "🧖‍♀️", 0, 0, 0xFFE91E63));
        habitList.add(createMockHabit(7L, "不吃外卖不喝奶茶", "🍎", 0, 0, 0xFF795548));
        habitList.add(createMockHabit(8L, "八段锦+八部虚功", "☯️", 0, 0, 0xFF607D8B));
        habitList.add(createMockHabit(9L, "跳舞", "💃", 0, 0, 0xFF9C27B0));
        habitList.add(createMockHabit(10L, "轻断食", "🥗", 0, 0, 0xFF4CAF50));
        habitList.add(createMockHabit(11L, "背500个单词", "📖", 0, 0, 0xFF2196F3));

        // 新增20个习惯
        addMoreHabits(habitList);

        return habitList;
    }

    /**
     * 添加更多习惯
     */
    private void addMoreHabits(List<HabitUsedTable> habitList) {
        // 新增20个习惯
        habitList.add(createMockHabit(12L, "晨跑5公里", "🏃‍♂️", 0, 0, 0xFF4CAF50));
        habitList.add(createMockHabit(13L, "冥想15分钟", "🧘‍♀️", 0, 0, 0xFF9C27B0));
        habitList.add(createMockHabit(14L, "阅读30分钟", "📚", 0, 0, 0xFF2196F3));
        habitList.add(createMockHabit(15L, "练字一页", "✍️", 0, 0, 0xFF795548));
        habitList.add(createMockHabit(16L, "做瑜伽", "🧘‍♂️", 0, 0, 0xFF4CAF50));
        habitList.add(createMockHabit(17L, "写日记", "📝", 0, 0, 0xFFFF9800));
        habitList.add(createMockHabit(18L, "整理房间", "🧹", 0, 0, 0xFF607D8B));
        habitList.add(createMockHabit(19L, "学习新技能", "💻", 0, 0, 0xFF2196F3));
        habitList.add(createMockHabit(20L, "给家人打电话", "📞", 0, 0, 0xFFE91E63));
        habitList.add(createMockHabit(21L, "做手工", "✂️", 0, 0, 0xFF9C27B0));
        habitList.add(createMockHabit(22L, "听音乐", "🎵", 0, 0, 0xFF4CAF50));
        habitList.add(createMockHabit(23L, "画画", "🎨", 0, 0, 0xFFFF5722));
        habitList.add(createMockHabit(24L, "种花浇水", "🌱", 0, 0, 0xFF4CAF50));
        habitList.add(createMockHabit(25L, "做菜", "👨‍🍳", 0, 0, 0xFFFF9800));
        habitList.add(createMockHabit(26L, "整理照片", "📸", 0, 0, 0xFF2196F3));
        habitList.add(createMockHabit(27L, "练习乐器", "🎸", 0, 0, 0xFF9C27B0));
        habitList.add(createMockHabit(28L, "做志愿者", "🤝", 0, 0, 0xFF4CAF50));
        habitList.add(createMockHabit(29L, "学习外语", "🗣️", 0, 0, 0xFF2196F3));
        habitList.add(createMockHabit(30L, "做运动", "🏋️‍♀️", 0, 0, 0xFFFF5722));
        habitList.add(createMockHabit(31L, "早睡早起", "🌅", 0, 0, 0xFF4CAF50));
    }

    /**
     * 创建模拟习惯数据
     */
    private HabitUsedTable createMockHabit(long habitId, String habitName, String icon,
                                           int habitRes, int habitResType, int bgColor) {
        HabitUsedTable habit = new HabitUsedTable();
        habit.setHabitId(habitId);
        habit.setHabitName(habitName);
        habit.setIcon(icon);
        habit.setHabitRes(habitRes);
        habit.setHabitResType(habitResType);
        habit.setBgColor(bgColor);
        habit.setType(0); // 自定义习惯
        habit.setPriority(System.currentTimeMillis());
        habit.setSort(0);
        return habit;
    }

    /**
     * 模拟获取打卡记录数据
     */
    private List<HabitEveryDayUsedTable> getMockCheckInRecords() {
        List<HabitEveryDayUsedTable> records = new ArrayList<>();

        // 获取上一周的日期范围
        String[] fullDateRange = DateUtils.getLastWeekFullDateRange();
        String startDate = fullDateRange[0];
        String endDate = fullDateRange[1];

        // 模拟打卡数据 - 根据图片中的打卡情况
        // 泡脚: 周一、周二、周五、周六、周日
        records.addAll(createMockCheckInRecords(1L, "泡脚", new String[]{"2024-10-07", "2024-10-08", "2024-10-11", "2024-10-12", "2024-10-13"}));

        // 喝水 2000ml: 周五
        records.addAll(createMockCheckInRecords(2L, "喝水 2000ml", new String[]{"2024-10-11"}));

        // 23点前睡觉: 周一、周二、周日
        records.addAll(createMockCheckInRecords(3L, "23点前睡觉", new String[]{"2024-10-07", "2024-10-08", "2024-10-13"}));

        // 英语听读: 周一、周二、周三、周四、周五、周日
        records.addAll(createMockCheckInRecords(4L, "英语听读", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-13"}));

        // 6点起床: 周一、周二、周三、周四、周五、周日
        records.addAll(createMockCheckInRecords(5L, "6点起床", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-13"}));

        // 敷面膜: 周一、周二、周三、周四、周五、周六
        records.addAll(createMockCheckInRecords(6L, "敷面膜", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-12"}));

        // 不吃外卖不喝奶茶: 周一、周二、周四、周日
        records.addAll(createMockCheckInRecords(7L, "不吃外卖不喝奶茶", new String[]{"2024-10-07", "2024-10-08", "2024-10-10", "2024-10-13"}));

        // 八段锦+八部虚功: 周一、周二、周三、周四、周五、周日
        records.addAll(createMockCheckInRecords(8L, "八段锦+八部虚功", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-13"}));

        // 跳舞: 周日
        records.addAll(createMockCheckInRecords(9L, "跳舞", new String[]{"2024-10-13"}));

        // 轻断食: 周一、周日
        records.addAll(createMockCheckInRecords(10L, "轻断食", new String[]{"2024-10-07", "2024-10-13"}));

        // 背500个单词: 周一、周二、周三、周四、周五、周日
        records.addAll(createMockCheckInRecords(11L, "背500个单词", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-13"}));

        // 新增20个习惯的打卡记录
        addMoreHabitCheckInRecords(records);

        return records;
    }

    /**
     * 添加新增20个习惯的打卡记录
     */
    private void addMoreHabitCheckInRecords(List<HabitEveryDayUsedTable> records) {
        // 新增20个习惯的打卡记录
        records.addAll(createMockCheckInRecords(12L, "晨跑5公里", new String[]{"2024-10-07", "2024-10-09", "2024-10-11", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(13L, "冥想15分钟", new String[]{"2024-10-07", "2024-10-08", "2024-10-10", "2024-10-12", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(14L, "阅读30分钟", new String[]{"2024-10-08", "2024-10-09", "2024-10-11", "2024-10-12"}));
        records.addAll(createMockCheckInRecords(15L, "练字一页", new String[]{"2024-10-07", "2024-10-09", "2024-10-11", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(16L, "做瑜伽", new String[]{"2024-10-08", "2024-10-10", "2024-10-12"}));
        records.addAll(createMockCheckInRecords(17L, "写日记", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-12", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(18L, "整理房间", new String[]{"2024-10-07", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(19L, "学习新技能", new String[]{"2024-10-08", "2024-10-10", "2024-10-12"}));
        records.addAll(createMockCheckInRecords(20L, "给家人打电话", new String[]{"2024-10-07", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(21L, "做手工", new String[]{"2024-10-09", "2024-10-11", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(22L, "听音乐", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-12", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(23L, "画画", new String[]{"2024-10-08", "2024-10-10", "2024-10-12"}));
        records.addAll(createMockCheckInRecords(24L, "种花浇水", new String[]{"2024-10-07", "2024-10-09", "2024-10-11", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(25L, "做菜", new String[]{"2024-10-08", "2024-10-10", "2024-10-12", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(26L, "整理照片", new String[]{"2024-10-07", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(27L, "练习乐器", new String[]{"2024-10-09", "2024-10-11", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(28L, "做志愿者", new String[]{"2024-10-07", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(29L, "学习外语", new String[]{"2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-12"}));
        records.addAll(createMockCheckInRecords(30L, "做运动", new String[]{"2024-10-07", "2024-10-09", "2024-10-11", "2024-10-13"}));
        records.addAll(createMockCheckInRecords(31L, "早睡早起", new String[]{"2024-10-07", "2024-10-08", "2024-10-09", "2024-10-10", "2024-10-11", "2024-10-12", "2024-10-13"}));
    }

    /**
     * 获取随机时间
     */
    private String getRandomTime() {
        String[] times = {"08:30:00", "09:15:00", "10:20:00", "14:30:00", "16:45:00", "19:30:00", "21:00:00"};
        return times[(int) (Math.random() * times.length)];
    }

    /**
     * 根据习惯ID获取图标
     */
    private String getHabitIcon(long habitId) {
        String[] icons = {
                "🦶", "💧", "💤", "👂", "🐥", "🧖‍♀️", "🍎", "☯️", "💃", "🥗", "📖",  // 原始11个
                "🏃‍♂️", "🧘‍♀️", "📚", "✍️", "🧘‍♂️", "📝", "🧹", "💻", "📞", "✂️",  // 新增10个
                "🎵", "🎨", "🌱", "👨‍🍳", "📸", "🎸", "🤝", "🗣️", "🏋️‍♀️", "🌅"   // 新增10个
        };
        int index = (int) (habitId - 1);
        return index >= 0 && index < icons.length ? icons[index] : "🦶";
    }

    /**
     * 创建模拟打卡记录
     */
    private List<HabitEveryDayUsedTable> createMockCheckInRecords(long habitId, String habitName, String[] dates) {
        List<HabitEveryDayUsedTable> records = new ArrayList<>();

        for (String date : dates) {
            HabitEveryDayUsedTable record = new HabitEveryDayUsedTable();
            record.setHabitId(habitId);
            record.setHabitName(habitName);
            record.setDay(date);
            record.setDayTime(date + " 10:00:00");
            record.setTime(System.currentTimeMillis());
            record.setFinished(true);
            record.setIcon("🦶"); // 默认图标
            record.setType(0);
            records.add(record);
        }

        return records;
    }

    /**
     * 构建习惯周统计数据
     */
    private List<HabitWeekStats> buildHabitWeekStats(List<HabitUsedTable> habitList,
                                                     List<HabitEveryDayUsedTable> checkInRecords,
                                                     List<String> weekDays) {
        List<HabitWeekStats> habitStatsList = new ArrayList<>();

        // 按习惯ID分组打卡记录
        Map<Long, List<HabitEveryDayUsedTable>> checkInMap = new HashMap<>();
        for (HabitEveryDayUsedTable record : checkInRecords) {
            if (!checkInMap.containsKey(record.getHabitId())) {
                checkInMap.put(record.getHabitId(), new ArrayList<>());
            }
            checkInMap.get(record.getHabitId()).add(record);
        }

        // 为每个习惯构建周统计数据
        for (HabitUsedTable habit : habitList) {
            List<Boolean> checkInStatus = new ArrayList<>();
            List<HabitEveryDayUsedTable> habitCheckIns = checkInMap.get(habit.getHabitId());

            // 初始化7天的打卡状态
            for (int i = 0; i < 7; i++) {
                checkInStatus.add(false);
            }

            // 根据打卡记录设置打卡状态
            if (habitCheckIns != null) {
                for (HabitEveryDayUsedTable checkIn : habitCheckIns) {
                    String checkInDate = checkIn.getDay();
                    // 找到对应的日期索引
                    for (int i = 0; i < weekDays.size(); i++) {
                        if (checkInDate.equals(convertToFullDate(weekDays.get(i)))) {
                            checkInStatus.set(i, true);
                            break;
                        }
                    }
                }
            }

            // 计算连续打卡天数和总打卡天数
            int continueDays = calculateContinueDays(checkInStatus);
            int totalCheckInDays = calculateTotalCheckInDays(checkInStatus);

            HabitWeekStats habitStats = new HabitWeekStats(
                    habit.getHabitId(),
                    habit.getHabitName(),
                    habit.getIcon(),
                    habit.getHabitRes(),
                    habit.getHabitResType(),
                    habit.getBgColor(),
                    checkInStatus,
                    continueDays,
                    totalCheckInDays
            );

            habitStatsList.add(habitStats);
        }

        return habitStatsList;
    }

    /**
     * 将MM.dd格式转换为yyyy-MM-dd格式
     */
    private String convertToFullDate(String mmdd) {
        // 这里简化处理，实际应该根据当前年份来构建完整日期
        return "2024-" + mmdd.replace(".", "-");
    }

    /**
     * 计算连续打卡天数
     */
    private int calculateContinueDays(List<Boolean> checkInStatus) {
        int maxContinueDays = 0;
        int currentContinueDays = 0;

        for (Boolean status : checkInStatus) {
            if (status) {
                currentContinueDays++;
                maxContinueDays = Math.max(maxContinueDays, currentContinueDays);
            } else {
                currentContinueDays = 0;
            }
        }

        return maxContinueDays;
    }

    /**
     * 计算总打卡天数
     */
    private int calculateTotalCheckInDays(List<Boolean> checkInStatus) {
        int total = 0;
        for (Boolean status : checkInStatus) {
            if (status) {
                total++;
            }
        }
        return total;
    }
}
