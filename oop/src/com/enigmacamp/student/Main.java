package com.enigmacamp.student;

public class Main {
    public static void main(String[] args) {
        Student siswa1 = new Student("Wahyu", "Informatics");
        siswa1.introduce();

        Student siswa2 = new Student("Azizi", "Design");
        siswa2.introduce();

        Student siswa3 = new Student("Yuji", "Sihir");
        siswa3.introduce();

        // panggil static method
        Student.printTotalStudents();
    }
}
