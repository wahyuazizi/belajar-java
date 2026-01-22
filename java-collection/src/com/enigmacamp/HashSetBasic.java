package com.enigmacamp;

import java.util.HashSet;
import java.util.Set;

public class HashSetBasic {
    public static void main(String[] args) {
        Set<Circle> circleSet = new HashSet<>();
        circleSet.add(new Circle(10));
        circleSet.add(new Circle(5));
        circleSet.add(new Circle(1));
        circleSet.add(new Circle(1));
        circleSet.add(new Circle(3));

        for (Circle circle : circleSet) {
            System.out.println(circle);
        }
        System.out.println("CircleSet Size: " + circleSet.size());

    }

    static void BasicHashSet() {


        //membuat hashset untuk menyimpan string nama
        Set<String> names = new HashSet<>();
        // menambahkan element ke hashset
        names.add("John");
        names.add("John"); //duplikat tidak akan ditambahkan
        names.add("Jane");
        names.add("Bob");
        names.add("Mary");

        //menampilkan element di hashset
        System.out.println("Names : " + names);

        //apakah suatu hashset memiliki elemen tertentu
        boolean isContainJohn = names.contains("John");
        System.out.println("isContainJohn : " + isContainJohn);

        //mengecek panjang dari hashset
        int size = names.size();
        System.out.println("Panjang dari hashset names: " + size);

        //menghapus element hashset
        names.remove("John");
        System.out.println("Setelah menghapus nama John: " + names);

        //menghapus semua elemen hashset
        names.clear();
        System.out.println("Setelah menghapus semua element :" + names);
        System.out.println("Panjang hashset setelah hapus semua element  " + names.size());


    }



}
