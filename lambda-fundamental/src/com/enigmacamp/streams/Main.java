package com.enigmacamp.streams;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

/*
    Stream in java (cara memproses data koleksi)
    turn a collection into a flow of elements, they enables developers to perform functional operations on collections sucs as mapping, filtering, and reducing.
    streams are best for operations that involve transformation. aggregation, or filetring of data
    - lazy evaluation

    intermediate operations transform a stream into another stream, while terminal operations produce a final result or a side effect, ending the stream pipeline

    java stream operations
    intermediate operation
    1.filter()
    2.map()
    3.sorted()

    terminanl operation
    forEach();
    collect()
    count();

    streams pipeline, rangkaian lengkap proses stream, dari beberapa operation

 */

        List<Integer> numbArr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        numbArr.stream()
                .filter(num -> num % 2 != 0)
                .forEach(System.out::println);

        List<String> names = new ArrayList<>(Arrays.asList("Budi", "Cindy", "Zabuza", "Anomali"));
        List<String> sortedNames = names.stream().sorted().toList();
        System.out.println(sortedNames);
    }
}
