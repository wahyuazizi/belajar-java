package com.enigmacamp.task_polymorphism;

public class Heroes {
    public String name;
    protected Integer hp;
    protected Integer mana;
    protected Integer baseDamage;
    protected Integer attackSpeed;


    public Heroes(String name, Integer hp, Integer mana, Integer baseDamage, Integer attackSpeed) {
        this.name = name;
        this.hp = hp;
        this.mana = mana;
        this.baseDamage = baseDamage;
        this.attackSpeed = attackSpeed;
    }

    public Heroes() {
    }

    public void attack(Monster monster){
        monster.getHit(this.baseDamage);
    }

    public void getHit(Integer damage){
        this.hp = this.hp - damage;
    }

    public void specialAttack(Object obj){

    }

    public void getHeal(Integer hp){
        this.hp = this.hp + hp;
    }

    @Override
    public String toString() {
        return "Heroes{" +
                "name='" + name + '\'' +
                ", hp=" + hp +
                ", mana=" + mana +
                ", baseDamage=" + baseDamage +
                ", attackSpeed=" + attackSpeed +
                '}';
    }
}
