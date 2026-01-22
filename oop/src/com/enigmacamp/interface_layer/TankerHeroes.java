package com.enigmacamp.interface_layer;

public class TankerHeroes extends Heroes {
    public TankerHeroes() {
    }

    public TankerHeroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed) {
        super(name, hp, mana, baseDamage, attackSpeed);
        this.hp = hp + 300;
    }


    @Override
    public void specialAttack() {

    }
}
