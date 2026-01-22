package com.enigmacamp.object_references;

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Zee", 100);
        Person person2 = person1;

        person2.setNama("Whatever");
        System.out.println(person1.getNama());
        System.out.println(person2.getNama());

    }
}
