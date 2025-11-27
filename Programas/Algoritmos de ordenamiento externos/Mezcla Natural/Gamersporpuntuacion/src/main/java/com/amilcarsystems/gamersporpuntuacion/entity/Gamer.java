package com.amilcarsystems.gamersporpuntuacion.entity;

public class Gamer {
    private String name;
    private int score;

    public Gamer(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return name + " - Score: " + score;
    }
}
