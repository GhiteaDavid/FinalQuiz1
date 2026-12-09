package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GrupPackages {
    private double valueOfGrup;
    private String targetLocationOfGrup;
    private double targetDistanceOfGrup;
    private LocalDate targetTimeOfGrup;
    List<Package> packages=new ArrayList<Package>();



    public GrupPackages(String targetLocationOfGrup, double targetDistanceOfGrup, LocalDate targetTimeOfGrup, List<Package> packages) {
        this.targetLocationOfGrup = targetLocationOfGrup;
        this.targetDistanceOfGrup = targetDistanceOfGrup;
        this.targetTimeOfGrup = targetTimeOfGrup;
        this.packages = packages;
    }

    public List<Package> getPackages() {
        return packages;
    }

    public double grupValue(List<Package> packages) {
        double totalValueOfGrup=0;
        for(Package p:packages){
            if(p.getTargetLocation().equals(targetLocationOfGrup)&&p.getDate().equals(targetTimeOfGrup)){
                totalValueOfGrup=totalValueOfGrup+p.getValue();
            }
        }
        return totalValueOfGrup;
    }

    public double grupRevenue() {
        double revenue=0;
        revenue=targetDistanceOfGrup*1;
        return revenue;
    }

    public double getValueOfGrup() {
        return valueOfGrup;
    }

    public String getTargetLocationOfGrup() {
        return targetLocationOfGrup;
    }

    public double getTargetDistanceOfGrup() {
        return targetDistanceOfGrup;
    }

    public LocalDate getTargetTimeOfGrup() {
        return targetTimeOfGrup;
    }
}
