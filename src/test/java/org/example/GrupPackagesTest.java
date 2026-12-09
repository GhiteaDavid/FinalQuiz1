package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GrupPackagesTest {

    @Test
    void getPackages(){
        List<Package> packages = new ArrayList<>();
        Package p1 = new Package("Deva",20,100, LocalDate.of(2020,10,10));
        packages.add(p1);
        GrupPackages packages = new GrupPackages();
    }

}