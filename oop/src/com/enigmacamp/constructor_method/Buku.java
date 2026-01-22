package com.enigmacamp.constructor_method;

public class Buku {
    String judul;
    String penulis;
    double harga;
    int stok;

    Buku(String judul, String penulis, double harga, int stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.stok = stok;
    }
    Buku(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    Buku(){
    }

    void tampilkanInfo(){
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stok);
    }

    void beliBuku(int jumlah){
        if (jumlah <= this.stok){
            this.stok -= jumlah;
            System.out.println("Udah beli " + jumlah + "buku");
        } else {
            System.out.println("kurang stok");
        }
    }


    //buatkan kelas buku
//attribute: judul, penulis, harga, stok
// constructor semua parameter
// constructor judul dan penulis
// constructor kosong/tanpa parameter
// method tampilkanInfo() menampilkan semua info buku
// method beliBuku(int jumlah) mengurangi jumlah stok
}
