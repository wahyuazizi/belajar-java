package com.enigmacamp.compare_arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompareObj {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(5);

        List<Circle> list = new ArrayList<>();
        list.add(c1);
        list.add(c2);

        for(int i=1;i<list.size();i++){
            boolean isSame = list.get(i).equals(list.get(i - 1));
            System.out.println("Is the same object? " + isSame);
        }
    }
}
