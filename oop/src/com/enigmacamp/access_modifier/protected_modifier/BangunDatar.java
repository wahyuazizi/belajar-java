package com.enigmacamp.access_modifier.protected_modifier;

public class BangunDatar {
    protected double panjang;
    protected double lebar;

    public BangunDatar(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    protected double hitungLuas(){
        return panjang *  lebar;
    }
}
