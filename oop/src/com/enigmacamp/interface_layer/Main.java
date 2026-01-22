package com.enigmacamp.interface_layer;

public class Main {
    public static void main(String[] args) {
//        Heroes tanker = new TankerHeroes("Tanker", 700, 50, 30, 100);
//        Heroes assasin = new AssasinHeroes("Assasin", 500, 200, 50, 200);
//        Heroes mage = new MageHeroes("Mage", 300, 500, 60, 50);


//        membuat objek dari masing2 subclass
        TankerHeroes tanker = new TankerHeroes("Tanker", 700, 50, 30, 100);
        AssasinHeroes assasin = new AssasinHeroes("Assasin", 500, 200, 50, 200);
        MageHeroes mage = new MageHeroes("Mage", 300, 500, 60, 50);

//         UPCASTING : mengubah referensi objek turunan ke referensi kelas parent
        Heroes heroAssasin = assasin;
        Heroes heroMage = mage;
        Heroes heroTanker = tanker;


        System.out.println("Before Attack");
        System.out.println(tanker);
        System.out.println(assasin);
        System.out.println(mage);

//        Polymorphism dari method attack
        assasin.attack(mage);
        mage.attack(tanker);
        tanker.attack(assasin);

        System.out.println("After Attack");
        System.out.println(tanker);
        System.out.println(assasin);
        System.out.println(mage);

//        DOWNCASTING : mengubah objek referensi kelas parent ke objek kelas child
        AssasinHeroes downcastedAssasin = (AssasinHeroes) assasin;
        System.out.println("Downcasted Assasin");
        System.out.println(downcastedAssasin.criticalRate);

    }
}
