package org.example;

import java.time.LocalDate;

public class Package {
   private String targetLocation;
    private int targetDistance;
    private double value;
    private LocalDate date;

    public Package(String targetLocation, int targetDistance, double value, LocalDate date) {
        this.targetLocation = targetLocation;
        this.targetDistance = targetDistance;
        this.value = value;
        this.date = date;
    }

    public String getTargetLocation() {
        return targetLocation;
    }

    public int getTargetDistance() {
        return targetDistance;
    }

    public double getValue() {
        return value;
    }

    public LocalDate getDate() {
        return date;
    }
}