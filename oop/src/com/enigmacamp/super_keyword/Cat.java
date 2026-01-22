package com.enigmacamp.super_keyword;

public class Cat extends Animal {
    public String type = "Mamalia";
    public String breed;

    public Cat(String habitat, String breed){
        super(habitat);
        this.breed = breed;
    }

    public void printType(){
        System.out.println("this type is " + type);
        System.out.println("this type is " + super.type);
    }

    @Override
    public void makeSound(){
        System.out.println("Cat make a sound");
    }

    public void printDetails(){
        System.out.println("this type is " + type);
        System.out.println("this type is " + super.type);
        super.makeSound();
    }
}
