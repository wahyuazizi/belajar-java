package com.enigmacamp.access_modifier.protected_modifier;

public class Main {
    public static void main(String[] args) {
        Segitiga segitiga = new Segitiga(4.0, 6.0);
        Persegi persegi = new Persegi(4.0);

        System.out.println("Luas Segitiga : " + segitiga.hitungLuas());
        System.out.println("Luas Persegi : " + persegi.hitungLuas());
    }
}
