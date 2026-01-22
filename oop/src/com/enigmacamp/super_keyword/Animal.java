package com.enigmacamp.super_keyword;

public class Animal {
    protected String type = "Animal";
    protected String habitat;

    public Animal(String habitat){
        this.habitat = habitat;
        System.out.println("Animal cons called");
    }

    public  Animal(){
    }

    public void makeSound(){
        System.out.println("Animal make a sound");
    }
}
