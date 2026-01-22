package com.enigmacamp.task_sistem_nilai_mhs;

public class Student {
    protected String name;
    protected double baseScore;

    public Student(String name, double baseScore) {
        this.name = name;
        this.baseScore = baseScore;
    }

    public Student() {
    }

    public double calculateFinalGrade(double baseScore){
        double nilaiAkhir = baseScore;
        return nilaiAkhir;
    }

    public String getInfo(String name, double baseScore){
        String info = "Name : " + name + "\nBase Score : " + baseScore;
        return info;

    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", baseScore=" + baseScore +
                '}';
    }
}
