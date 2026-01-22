package com.enigmacamp.encapsulation;

public class Main {
    public static void main(String[] args) {
        Car avanza = new Car("Red", false, 100);

        System.out.println("Avanza color : " + avanza.getColor());


        avanza.setColor("Blue");
        avanza.setStart(true);
        avanza.setFuel(200);
        System.out.println(avanza);
    }
}
