package com.enigmacamp.access_modifier.protected_modifier;

public class Persegi extends BangunDatar {
    public Persegi(double sisi) {
        super(sisi, sisi);
    }

    @Override
    protected double hitungLuas() {
        return panjang * lebar;
    }
}
