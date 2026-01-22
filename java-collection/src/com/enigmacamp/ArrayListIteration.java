package com.enigmacamp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArrayListIteration {
    public static void main(String[] args) {


//        isi arraylist
        List<String> names = new ArrayList<>(List.of("Azizi", "Deku", "Kacchan", "Endevour"));

//        foreach
        System.out.println("Iterasi menggunakan foreach: ");
        for (String name : names) {
            System.out.println(name);
        }

//        for loop biasa
        System.out.println("Iterasi menggunakan for loop biasa: ");
        for(int i = 0; i < names.size(); i++){
            System.out.println(names.get(i));
        }

//        Iterasi dengan iterable
        System.out.println("Iterasi menggunakan iterable: ");
        System.out.println("Sebelum sort: " + names);
        Collections.sort(
                names
        );
        Iterator<String> iter = names.iterator();
        while (iter.hasNext()) {
            System.out.println(iter.next());
        }

    }
}
