package com.amilcarsystems.carreradeautos.entity;

public class Car {
    private String name;
    private double time; // tiempo en segundos

    public Car(String name, double time) {
        this.name = name;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public double getTime() {
        return time;
    }

    @Override
    public String toString() {
        return name + " - Time: " + String.format("%.2f", time) + "s";
    }
}
