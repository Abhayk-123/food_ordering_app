package com.foodapp.model;
import java.util.List;
public class EarningsResponse {
    private double today, week, month, total;
    private List<Float> dailyData;
    public EarningsResponse(double today, double week, double month, double total, List<Float> dailyData) {
        this.today = today; this.week = week; this.month = month; this.total = total; this.dailyData = dailyData;
    }
    public double getToday() { return today; }
    public double getWeek() { return week; }
    public double getMonth() { return month; }
    public double getTotal() { return total; }
    public List<Float> getDailyData() { return dailyData; }
}
