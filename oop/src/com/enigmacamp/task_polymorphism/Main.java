package com.enigmacamp.task_polymorphism;


public class Main {
        public static void main(String[] args) {
            Heroes tanker = new TankerHeroes("Tanker", 700, 50, 30, 100);
            Heroes assasin = new AssasinHeroes("Assasin", 500, 200, 50, 200);
            Heroes mage = new MageHeroes("Mage", 300, 500, 60, 50);
            Monster monster = new Monster("Monster", 300, 30, 900, 120);


//            System.out.println("Before Attack");
//            System.out.println(monster);
//            System.out.println(tanker);
//            System.out.println(assasin);
//            System.out.println(mage);
//            System.out.println("====".repeat(10));

//         Monster attack hero
            monster.attack(assasin);
            System.out.println("Monster att hero assasin. current Hp: " + assasin.hp);
            monster.attack(mage);
            System.out.println("Monster att hero mage. current Hp: " + mage.hp);
            monster.attack(tanker);
            System.out.println("Monster att hero tanker. current Hp: " + tanker.hp);
            System.out.println("====".repeat(10));


            assasin.specialAttack(monster);
            System.out.println("Assasin att monster. current Mana: " + monster.mana);
            mage.specialAttack(tanker);
            System.out.println("Mage Heal hero. current hp assasin: " + assasin.hp + ", current hp tanker: " + tanker.hp);
            tanker.specialAttack(monster);
            System.out.println("Tanker att monster. current attack speed: " + monster.attackSpeed);
            System.out.println("====".repeat(10));


//            System.out.println("After Attack");
//            System.out.println(monster);
//            System.out.println(tanker);
//            System.out.println(assasin);
//            System.out.println(mage);
        }

    }

