package com.enigmacamp.model;

public class DailySales {
    private String dayOfWeek;
    private Integer weekNumber;
    private Integer month;
    private Double salesAmount;

    public DailySales(String dayOfWeek, Integer weekNumber, Integer month, Double salesAmount) {
        this.dayOfWeek = dayOfWeek;
        this.weekNumber = weekNumber;
        this.month = month;
        this.salesAmount = salesAmount;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public Integer getWeekNumber() {
        return weekNumber;
    }

    public void setWeekNumber(Integer weekNumber) {
        this.weekNumber = weekNumber;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Double getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(Double salesAmount) {
        this.salesAmount = salesAmount;
    }

    @Override
    public String toString() {
        return "DailySales{" +
                "dayOfWeek='" + dayOfWeek + '\'' +
                ", weekNumber=" + weekNumber +
                ", month=" + month +
                ", salesAmount=" + salesAmount +
                '}';
    }
}
