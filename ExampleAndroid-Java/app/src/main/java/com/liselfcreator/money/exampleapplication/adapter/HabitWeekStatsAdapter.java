package com.liselfcreator.money.exampleapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.liselfcreator.money.exampleapplication.R;
import com.liselfcreator.money.exampleapplication.model.HabitWeekStats;

import java.util.List;

/**
 * 习惯周统计适配器
 */
public class HabitWeekStatsAdapter extends RecyclerView.Adapter<HabitWeekStatsAdapter.ViewHolder> {
    
    private List<HabitWeekStats> habitStatsList;
    
    public HabitWeekStatsAdapter(List<HabitWeekStats> habitStatsList) {
        this.habitStatsList = habitStatsList;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_habit_week_stats, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HabitWeekStats habitStats = habitStatsList.get(position);
        
        // 设置习惯信息
        holder.tvHabitIcon.setText(habitStats.getIcon());
        holder.tvHabitName.setText(habitStats.getHabitName());
        
        // 设置打卡状态
        List<Boolean> checkInStatus = habitStats.getCheckInStatus();
        TextView[] dayViews = {
            holder.tvMonday, holder.tvTuesday, holder.tvWednesday, holder.tvThursday,
            holder.tvFriday, holder.tvSaturday, holder.tvSunday
        };
        
        for (int i = 0; i < dayViews.length && i < checkInStatus.size(); i++) {
            boolean isChecked = checkInStatus.get(i);
            TextView dayView = dayViews[i];
            
            if (isChecked) {
                // 已打卡 - 绿色背景，显示"1"
                dayView.setBackgroundResource(R.drawable.bg_check_in_checked);
                dayView.setText("1");
                dayView.setTextColor(0xFFFFFFFF);
            } else {
                // 未打卡 - 灰色背景，显示空
                dayView.setBackgroundResource(R.drawable.bg_check_in_status);
                dayView.setText("");
                dayView.setTextColor(0xFF999999);
            }
        }
    }
    
    @Override
    public int getItemCount() {
        return habitStatsList != null ? habitStatsList.size() : 0;
    }
    
    /**
     * 更新数据
     */
    public void updateData(List<HabitWeekStats> newHabitStatsList) {
        this.habitStatsList = newHabitStatsList;
        notifyDataSetChanged();
    }
    
    /**
     * ViewHolder类
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        
        // 习惯信息
        TextView tvHabitIcon;
        TextView tvHabitName;
        
        // 打卡状态
        TextView tvMonday;
        TextView tvTuesday;
        TextView tvWednesday;
        TextView tvThursday;
        TextView tvFriday;
        TextView tvSaturday;
        TextView tvSunday;
        
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            
            // 初始化习惯信息视图
            tvHabitIcon = itemView.findViewById(R.id.tv_habit_icon);
            tvHabitName = itemView.findViewById(R.id.tv_habit_name);
            
            // 初始化打卡状态视图
            tvMonday = itemView.findViewById(R.id.tv_monday);
            tvTuesday = itemView.findViewById(R.id.tv_tuesday);
            tvWednesday = itemView.findViewById(R.id.tv_wednesday);
            tvThursday = itemView.findViewById(R.id.tv_thursday);
            tvFriday = itemView.findViewById(R.id.tv_friday);
            tvSaturday = itemView.findViewById(R.id.tv_saturday);
            tvSunday = itemView.findViewById(R.id.tv_sunday);
        }
    }
}
