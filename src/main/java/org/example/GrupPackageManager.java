package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GrupPackageManager {
    GrupPackages grupPackages;


    public void separateGrup(List<Package> packages) {
        Map<String,List<Package>> separateGrup = new HashMap<>();

        for (Package p : packages) {
            if(p.getTargetLocation().equals("Apahida") && p.getDate().equals(grupPackages.getTargetTimeOfGrup())) {
                if(!separateGrup.containsKey(p.getTargetLocation())) {
                    separateGrup.put(p.getTargetLocation(),);
                }
            }
        }
    }
}
