package com.enigmacamp.task_sistem_nilai_mhs;

public class RegularStudent extends Student{
    public RegularStudent(String name, double baseScore) {
        super(name, baseScore);
    }

    public RegularStudent() {
    }

    @Override
    public double calculateFinalGrade(double baseScore) {
        return super.calculateFinalGrade(baseScore);
    }


}
