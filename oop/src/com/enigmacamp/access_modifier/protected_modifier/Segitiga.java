package com.enigmacamp.access_modifier.protected_modifier;

public class Segitiga extends BangunDatar {
    public Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    @Override
    protected double hitungLuas() {
        return panjang * lebar * 0.5;
    }
}
