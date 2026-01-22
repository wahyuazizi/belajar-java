package com.enigmacamp.constructor_method;

public class Main {
    public static void main(String[] args) {
        Buku buku = new Buku("MHA", "penulis", 12000.00, 100);
        Buku buku2 = new Buku("Motivasi", "penulis");
        Buku buku3 = new Buku();


        buku.tampilkanInfo();
        buku.beliBuku(5);

        buku.tampilkanInfo();
    }
}
