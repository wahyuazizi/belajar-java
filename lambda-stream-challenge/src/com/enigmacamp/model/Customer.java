package com.enigmacamp.model;

public class Customer {
    private String name;
    private int age;
    private double savingsBalance;
    private String creditStatus;

    public Customer(String name, int age, double savingsBalance, String creditStatus) {
        this.name = name;
        this.age = age;
        this.savingsBalance = savingsBalance;
        this.creditStatus = creditStatus;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSavingsBalance() {
        return savingsBalance;
    }

    public void setSavingsBalance(double savingsBalance) {
        this.savingsBalance = savingsBalance;
    }

    public String getCreditStatus() {
        return creditStatus;
    }

    public void setCreditStatus(String creditStatus) {
        this.creditStatus = creditStatus;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", savingsBalance=" + savingsBalance +
                ", creditStatus='" + creditStatus + '\'' +
                '}';
    }
}
