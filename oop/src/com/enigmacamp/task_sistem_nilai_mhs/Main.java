package com.enigmacamp.task_sistem_nilai_mhs;

public class Main {
    public static void main(String[] args) {
        Student regularStudent =  new RegularStudent();
        Student scholarStudent = new ScholarshipStudent();

        System.out.println("Regular");
        String infoRegular = regularStudent.getInfo("Budi", 85.0);
        double nilaiAKhir = regularStudent.calculateFinalGrade(85.0);
        System.out.println(infoRegular);
        System.out.println(nilaiAKhir);

        System.out.println("Scholar");

        String infoScholar = scholarStudent.getInfo("All Might", 95.0);
        double nilaiAkhirScholar = scholarStudent.calculateFinalGrade(95.0);
        System.out.println(infoScholar);
        System.out.println(nilaiAkhirScholar);
    }
}
