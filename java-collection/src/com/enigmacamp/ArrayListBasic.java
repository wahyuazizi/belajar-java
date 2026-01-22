package com.enigmacamp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListBasic {
    public static void main(String[] args) {
//        Membuat arraylist untuk menyimpan string
        List<String> names = new ArrayList<>();
//        bisa inisialisasi menggunakan Arrray.asList() pre java 9, dan lebih baru menggunakan List.of()
//        List<String> names2 = new ArrayList<>(Arrays.asList("Azizi"));
//        List<String> names2 = new ArrayList<>(List.of("Azizi", "Wahyu"));

//        Menammbahkan element ke dalam arraylist
        names.add("Deku");
        names.add("Dynamite");
        names.add("Shoto");

//        Menampilkan element di dalam arraylaist
        System.out.println("names : " + names);

//        Mengakses elemen di index tertentu
        String nameAtIndec1 = names.get(1);
        System.out.println("Nama di index 1: "+nameAtIndec1);

//        Mengubah elemen di index terntentu
        names.set(2, "Kacchan");
        System.out.println("setelah ubah nama di index 2: "+names);

//        Menghapus element berdasarkan index tertentu
//        names.remove(0);
        names.removeFirst();
        System.out.println("Setelah hapus index 0: "+names);

//        Menghapus elemen berdasarkan nilai
        names.remove("Shoto");
        System.out.println("Setelah hapus shoto: "+names);

//        mendapatkan ukuran arraylist
        int size = names.size();
        System.out.println("panjang arraylist: "+size);

//        Memeriksa apakah arraylist mengandung elemen tertentu
        boolean isContainDeku = names.contains("Deku");
        System.out.println("isContainDeku: "+isContainDeku);

//        menghapus semua element
        names.clear();
        System.out.println("Setelah hapus semua "+names);
        System.out.println("ukuran setelah menghapus semua: "+names.size());

    }
}
