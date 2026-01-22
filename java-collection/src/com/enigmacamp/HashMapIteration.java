package com.enigmacamp;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HashMapIteration {
    public static void main(String[] args) {
        Map<String, String> bookDetails = new HashMap<>(
                Map.of(
                        "Author", "Azizi",
                        "Cover", "Soft Cover",
                        "Terbit", "2027",
                        "Judul", "The Peresean",
                        "Genre", "Action"
                )
        );

//        Iterasi dengan for each
        for (Map.Entry<String, String> entry : bookDetails.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + " : " + value);
        }

//        iterasi key saja
        for (String key : bookDetails.keySet()) {
            System.out.println("Key : " + key);
        }

//        iterasi value saja
        for (String value : bookDetails.values()) {
            System.out.println("Value : " + value);
        }

        //buat hashmap yg nilainya immutable
        // dengan map of
        // dengan Collections.unmodifiableMap
        // coba gunakan method putIfAbsent utk menambahkan elemen baru

//Pakai Map of
//        Map<String, String> bookDetails2 = Map.of(
//                "Author", "One",
//                "Cover", "Soft Cover",
//                "Terbit", "2012",
//                "Judul", "One Punch Man",
//                "Genre", "Action"
//        );

//        System.out.println("Detail book 2 : " + bookDetails2);
//        bookDetails2.put("Author", "One Sensei");

//        Pakai Coll unmodifiable
//        Map<String, String> unmodifiableBookDetails = Collections.unmodifiableMap(bookDetails);
//        unmodifiableBookDetails.put("Author", "One Sensei");
//        System.out.println("Book Details : " + unmodifiableBookDetails);

//        Pakai putifAbsent
        bookDetails.putIfAbsent("Hal", "150");
        System.out.println(bookDetails);

    }
}
