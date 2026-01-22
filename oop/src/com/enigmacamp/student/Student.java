package com.enigmacamp.student;

public class Student {
    String nama;
    String major;

    static int totalStudent = 0;

    Student(String namaArg, String majorArg){
        nama = namaArg;
        major = majorArg;
        totalStudent++;
    }

    void introduce(){
        System.out.println("Hi I'm " + nama + " dari " + major);
    }

    static void printTotalStudents(){
        System.out.println("total student: " + totalStudent);
    }
}



/*
/buatkan class bernama Student yg punya
// property: name, major
// constructor utk ngasih nama sama major
// method: introduce() -> mengenalkan diri dan majornya
// static variable totalStudent
// tiap ada object baru ditambahkan totalStudent nambah
// static method printTotalStudents()
// main: buat beberapa students, panggil method2 yg sudah dibuat
 */