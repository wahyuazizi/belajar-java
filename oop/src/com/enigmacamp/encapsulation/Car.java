package com.enigmacamp.encapsulation;

public class Car {
    private String color;
    private Boolean isStart;
    private int fuel;

    public Car(String color, Boolean isStart, int fuel) {
        this.color = color;
        this.isStart = isStart;
        this.fuel = fuel;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getStart() {
        return isStart;
    }

    public void setStart(Boolean start) {
        isStart = start;
    }

    public int getFuel() {
        return fuel;
    }

    public void setFuel(int fuel) {
        this.fuel = fuel;
    }

    @Override
    public String toString() {
        return "Car{" +
                "color='" + color + '\'' +
                ", isStart=" + isStart +
                ", fuel=" + fuel +
                '}';
    }
}
