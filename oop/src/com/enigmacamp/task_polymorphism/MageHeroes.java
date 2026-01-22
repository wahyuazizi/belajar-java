package com.enigmacamp.task_polymorphism;

public class MageHeroes extends Heroes {
    public MageHeroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed) {
        super(name, hp, mana, baseDamage, attackSpeed);
        this.mana = mana + 400;
    }

    public MageHeroes() {
    }

    @Override
    public void specialAttack(Object obj) {
        if (obj instanceof Heroes){
            Heroes heroes = (Heroes) obj;
            heroes.getHeal(this.hp);
        }
    }


}
