package com.enigmacamp.task_polymorphism;


import java.rmi.MarshalledObject;

public class TankerHeroes extends Heroes {
    public TankerHeroes() {
    }

    public TankerHeroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed) {
        super(name, hp, mana, baseDamage, attackSpeed);
        this.hp = hp + 300;
    }

    @Override
    public void specialAttack(Object obj) {
        if (obj instanceof Monster) {
            Monster monster = (Monster) obj;
            monster.reduceAttackSpeed(this.attackSpeed/8);
        }

    }


}
