package com.enigmacamp.abstraction;

public class TankerHeroes extends Heroes {
    public TankerHeroes() {
    }

    @Override
    public void specialAtt() {

    }

    public TankerHeroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed) {
        super(name, hp, mana, baseDamage, attackSpeed);
        this.hp = hp + 300;
    }


}
