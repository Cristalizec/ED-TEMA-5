package com.amilcarsystems.battleheapsortfx.entity;

public class Warrior {
    private int power;
    private int health;
    private String name;
    private String status;

    public Warrior(String name, int power) {
        this.name = name;
        this.power = power;
        this.health = 100;
        this.status = "READY";
    }

    // GETTERS AND SETTERS
    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health <= 0) {
            this.health = 0;
            this.status = "DEFEATED";
        } else {
            this.health = health;
        }
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    // ATTACK METHOD (simula batalla)
    public void attack(Warrior enemy) {
        int damage = this.power / 2;
        enemy.setHealth(enemy.getHealth() - damage);
    }

    @Override
    public String toString() {
        return name + " | Power: " + power + " | Health: " + health + " | Status: " + status;
    }

}
