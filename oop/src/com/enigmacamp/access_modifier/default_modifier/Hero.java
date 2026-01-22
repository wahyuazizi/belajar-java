package com.enigmacamp.access_modifier.default_modifier;

public class Hero {
    String name;

    Hero(String name){
        this.name = name;
    }

    void viewName(){
        System.out.println(name);
    }
}
