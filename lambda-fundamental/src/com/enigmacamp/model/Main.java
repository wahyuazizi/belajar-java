package com.enigmacamp.model;

import java.time.DayOfWeek;
import java.time.temporal.WeekFields;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<DailySales> salesData = Arrays.asList(
//                Week 1
                new DailySales("Monday", 1, 1, 200.00),
                new DailySales("Tuesday", 1, 1, 340.00),
                new DailySales("Wednesday", 1, 1, 450.00),
                new DailySales("Thursday", 1, 1, 210.00),
                new DailySales("Friday", 1, 1, 120.00),
                new DailySales("Saturday", 1, 1, 230.00),
                new DailySales("Sunday", 1, 1, 310.00),
//              Week 2
                new DailySales("Monday", 2, 1, 450.00),
                new DailySales("Tuesday", 2, 1, 230.00),
                new DailySales("Wednesday", 2, 1, 140.00),
                new DailySales("Thursday", 2, 1, 530.00),
                new DailySales("Friday", 2, 1, 280.00),
                new DailySales("Saturday", 2, 1, 430.00),
                new DailySales("Sunday", 2, 1, 550.00)
        );

        Optional<DailySales> highestAmount = salesData.stream()
                .filter(dailySales -> dailySales.getWeekNumber() == 1)
                .max(Comparator.comparingDouble(DailySales::getSalesAmount));

        System.out.println(highestAmount);

        Optional<Map.Entry<Integer, Double>> highestAmountInMonth = salesData.stream()
                .filter(d->d.getMonth()==1)
                .collect(Collectors.groupingBy(DailySales::getWeekNumber,
                        Collectors.summingDouble(DailySales::getSalesAmount)))
                .entrySet().stream().max(Map.Entry.comparingByValue());

        System.out.println(highestAmountInMonth.get().getValue());
    }
}
