package com.enigmacamp;

// hashmap untuk menyimpan data dalam pasangan key value
// dengan key harus unik

import java.util.Map;

public class HashMap {
    public static void main(String[] args) {

        // membuat hashmap
        Map<String, Integer> fruitMap = new java.util.HashMap<>();

        //menambahkan pasangan key value ke dalam hashmap
        fruitMap.put("Apple", 10);
        fruitMap.put("Banana", 20);
        fruitMap.put("Orange", 30);
        fruitMap.put("Grape", 30);
        fruitMap.put("Apple", 40); //mengganti nilai dengan key "Apple"

        //menampilkan pasngan key value
        System.out.println("Fruit Map : " + fruitMap);

        //mengakses value berdasarkan key
        Integer appleCount = fruitMap.get("Apple");
        System.out.println("Apple Count : " + appleCount);

        //menghapus key value berdasarkan key
        fruitMap.remove("Banana");
        System.out.println("Setelah menghapus Banana" + fruitMap);

        //mengecek apakah hashmap punya key tertentu
        boolean isContainOrange = fruitMap.containsKey("Orange");
        System.out.println("Apakah mengandung Orange " + isContainOrange);

        //mengecek apakah hashmap punya value tertentu
        boolean isContainValue40 = fruitMap.containsValue(40);
        System.out.println("Apakah mengandung nilai 40 " + isContainValue40);

        //menghpaus semua pasangan key value
        fruitMap.clear();
        System.out.println("Setelah menghapus semua pasangan key value" + fruitMap);


    }
}
