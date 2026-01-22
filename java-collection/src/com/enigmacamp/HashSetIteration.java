package com.enigmacamp;

import java.util.*;

public class HashSetIteration {
    public static void main(String[] args) {

        Set<String> names = new HashSet<>(List.of("Endevour", "Eraser Head", "All Might", "Deku"));
        Set<String> names2 = new HashSet<>(Arrays.asList("Bakugo", "Uraraka", "Denki", "Momo"));

        System.out.println("Names : " + names);
        System.out.println("Names2 : " + names2);

        //mengiterasi elemen dengan for each
        for (String name : names) {
            System.out.println("Name: " + name);
        }

        //menggunkan iterator
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            System.out.println("Name: " + iterator.next());
        }

        //menggabungkan 2 sets
        Set<String> mergedNames = new HashSet<>(names);
        mergedNames.addAll(names2);

        System.out.println("Merged Names : " + mergedNames);


    }
}
