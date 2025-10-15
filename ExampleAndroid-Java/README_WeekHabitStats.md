# 习惯打卡周统计功能

## 功能概述

本功能实现了习惯打卡的周统计视图，可以查看用户在一周内所有习惯的打卡统计信息。

## 主要特性

1. **周时间范围计算**: 自动计算上一周的时间范围（周一到周日）
2. **习惯列表展示**: 显示所有用户习惯及其打卡情况
3. **可视化打卡状态**: 用绿色方块表示已打卡，灰色方块表示未打卡
4. **统计数据**: 显示连续打卡天数和本周总打卡天数

## 文件结构

### 数据模型类
- `WeekHabitStats.java` - 周习惯统计数据模型
- `HabitWeekStats.java` - 单个习惯的周统计数据模型

### 工具类
- `DateUtils.java` - 日期计算工具类，处理周时间范围计算

### 服务类
- `HabitStatsService.java` - 习惯统计服务类，提供数据查询和统计功能

### UI组件
- `WeekHabitStatsActivity.java` - 周统计主Activity
- `HabitWeekStatsAdapter.java` - 习惯列表适配器

### 布局文件
- `activity_week_habit_stats.xml` - 周统计主布局
- `item_habit_week_stats.xml` - 习惯项布局

### 资源文件
- `bg_frog_label.xml` - Frog标签背景
- `bg_check_in_status.xml` - 未打卡状态背景
- `bg_check_in_checked.xml` - 已打卡状态背景

## 使用方法

### 1. 启动周统计视图

```java
Intent intent = new Intent(this, WeekHabitStatsActivity.class);
startActivity(intent);
```

### 2. 获取周统计数据

```java
HabitStatsService service = new HabitStatsService();
WeekHabitStats weekStats = service.getWeekHabitStats();

// 获取时间范围
String startDate = weekStats.getWeekStartDate();
String endDate = weekStats.getWeekEndDate();

// 获取习惯统计列表
List<HabitWeekStats> habitStatsList = weekStats.getHabitStatsList();
```

### 3. 处理单个习惯的统计数据

```java
for (HabitWeekStats habitStats : habitStatsList) {
    String habitName = habitStats.getHabitName();
    String icon = habitStats.getIcon();
    int continueDays = habitStats.getContinueDays();
    int totalCheckInDays = habitStats.getTotalCheckInDays();
    
    // 获取打卡状态 (周一到周日)
    List<Boolean> checkInStatus = habitStats.getCheckInStatus();
    for (int i = 0; i < checkInStatus.size(); i++) {
        boolean isChecked = checkInStatus.get(i);
        // 处理每天的打卡状态
    }
}
```

## 数据模拟

当前实现使用模拟数据来演示功能：

### 模拟习惯列表
- 泡脚 🦶
- 喝水 2000ml 💧
- 23点前睡觉 💤
- 英语听读 👂
- 6点起床 🐥
- 敷面膜 🧖‍♀️
- 不吃外卖不喝奶茶 🍎
- 八段锦+八部虚功 ☯️
- 跳舞 💃
- 轻断食 🥗
- 背500个单词 📖

### 模拟打卡数据
根据图片中的打卡情况，模拟了相应的打卡记录。

## 时间计算逻辑

### 上一周时间范围计算
- 获取当前日期是周几
- 计算到上周一的偏移天数
- 生成上周一到上周日的完整时间范围

### 示例
如果当前是10月15日（周三），则上一周时间范围是：
- 开始日期：10月6日（周一）
- 结束日期：10月12日（周日）

## UI设计

### 头部区域
- Frog标签（绿色圆角背景）
- 时间范围显示（如：10.06 - 10.12）
- 星期标题行（一到日）

### 习惯列表
- 左侧：习惯图标 + 习惯名称
- 右侧：7个打卡状态方块（周一到周日）
- 已打卡：绿色背景，显示"1"
- 未打卡：灰色背景，空白

## 分享功能

### 功能特性
- **悬浮分享按钮**: 位于页面右下角的绿色分享按钮
- **权限管理**: 自动申请存储权限，支持Android 11+的新权限模型
- **图片生成**: 将打卡统计生成为800x1200像素的PNG图片
- **二维码集成**: 图片底部包含App推广二维码
- **系统分享**: 支持微信、QQ、微博等所有支持图片分享的应用

### 使用方法
1. 在周统计页面点击右下角的分享按钮
2. 首次使用会申请存储权限
3. 系统自动生成包含打卡统计的图片
4. 打开系统分享选择器
5. 选择要分享到的应用

### 图片内容
- **头部**: Frog标签 + 时间范围 + 星期标题
- **主体**: 所有习惯的打卡状态（绿色=已打卡，灰色=未打卡）
- **底部**: 二维码 + App信息

### 技术实现
- `PermissionUtils.java` - 权限管理工具
- `ImageUtils.java` - 图片生成工具
- `QRCodeUtils.java` - 二维码生成工具
- 支持Android 6.0+的运行时权限申请

## 扩展功能

### 数据库集成
要集成真实数据库，需要：

1. 修改 `HabitStatsService.java` 中的数据查询方法
2. 替换模拟数据为真实的数据库查询
3. 实现数据库连接和查询逻辑

### 自定义样式
可以通过修改以下文件来自定义UI样式：
- 布局文件中的颜色和尺寸
- Drawable资源文件中的背景样式
- 适配器中的视图绑定逻辑

### 分享功能扩展
- 可以修改 `ImageUtils.java` 来自定义图片样式
- 可以修改 `QRCodeUtils.java` 来使用专业的二维码库
- 可以添加更多分享选项（如保存到相册、发送邮件等）

## 注意事项

1. 时间计算基于当前系统时间
2. 模拟数据仅用于演示，实际使用时需要连接真实数据库
3. UI设计参考了提供的图片样式
4. 所有文本都使用中文显示
