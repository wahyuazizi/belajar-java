package com.enigmacamp.interface_layer;

public class AssasinHeroes extends Heroes {

    public int criticalRate;

    public AssasinHeroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed, int criticalRate) {
        super(name, hp, mana, baseDamage, attackSpeed);
        this.criticalRate = criticalRate;
    }

    public AssasinHeroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed) {
        super(name, hp, mana, baseDamage, attackSpeed);
        this.attackSpeed = attackSpeed + 100;
    }

    public AssasinHeroes() {
    }

//    @Override
//    public void specialAtt() {
//        System.out.println("Uses special Att");
//    }

    @Override
    public void specialAttack() {

    }
}
