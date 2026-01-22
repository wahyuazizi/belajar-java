package com.enigmacamp.access_modifier.private_modifier;

public class Hero {
    private String name;

    Hero(String name){
        this.name = name;
    }

    void viewName(){
        System.out.println(name);
    }
}
