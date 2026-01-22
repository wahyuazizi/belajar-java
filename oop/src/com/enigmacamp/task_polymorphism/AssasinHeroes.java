package com.enigmacamp.task_polymorphism;

public class AssasinHeroes extends Heroes {
    public AssasinHeroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed) {
        super(name, hp, mana, baseDamage, attackSpeed);
        this.attackSpeed = attackSpeed + 100;
    }

    public AssasinHeroes() {
    }

    @Override
    public void specialAttack(Object obj) {
        if (obj instanceof Monster) {
            Monster monster = (Monster) obj;
            monster.reduceMana(this.mana);
        }
    }


}
