package com.amilcarsystems.galaxysortfx.entity;

public class Planet {
    private String name;
    private double mass;
    private double distanceFromSun;
    private String type;

    public Planet(String name, double mass, double distanceFromSun, String type) {
        this.name = name;
        this.mass = mass;
        this.distanceFromSun = distanceFromSun;
        this.type = type;
    }

    // GETTERS & SETTERS
    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    public double getDistanceFromSun() {
        return distanceFromSun;
    }

    public String getType() {
        return type;
    }

    public void setMass(double mass) {
        this.mass = mass;
    }

    // Representación bonita
    @Override
    public String toString() {
        return "🪐 " + name +
                " | Mass: " + mass +
                " | Distance: " + distanceFromSun +
                " | Type: " + type;
    }
}
