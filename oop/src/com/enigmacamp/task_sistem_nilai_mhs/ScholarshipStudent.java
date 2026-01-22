package com.enigmacamp.task_sistem_nilai_mhs;

public class ScholarshipStudent extends Student{
    public ScholarshipStudent(String name, double baseScore) {
        super(name, baseScore);
    }

    public ScholarshipStudent() {
    }

    @Override
    public double calculateFinalGrade(double  baseScore) {
        double nilaiAkhir = (baseScore+10.0);
        return nilaiAkhir;
    }
}
