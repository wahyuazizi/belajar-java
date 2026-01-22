package com.enigmacamp.task_polymorphism;

public class Monster {
    protected String nama;
    protected Integer hp;
    protected Integer baseDamage;
    protected Integer mana;
    protected Integer attackSpeed;

    public Monster(String nama, Integer hp, Integer baseDamage, Integer mana, Integer attackSpeed) {
        this.nama = nama;
        this.hp = hp;
        this.baseDamage = baseDamage;
        this.mana = mana;
        this.attackSpeed = attackSpeed;
    }

    public Monster() {
    }

    public void attack(Heroes heroes){
        heroes.getHit(this.baseDamage);
    }

    public void getHit(Integer damage){
        this.hp = this.hp - damage;
    }

    public void reduceMana(Integer mana){
        this.mana = this.mana - mana;
    }

    public void reduceAttackSpeed(Integer speed){
        this.attackSpeed = this.attackSpeed - speed;
    }

    @Override
    public String toString() {
        return "Monster{" +
                "nama='" + nama + '\'' +
                ", hp=" + hp +
                ", baseDamage=" + baseDamage +
                ", mana=" + mana +
                ", attackSpeed=" + attackSpeed +
                '}';
    }
}
