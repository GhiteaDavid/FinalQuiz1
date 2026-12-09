package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileOperations {

    public List<Package> readFile() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/Packages"))) {
            List<Package> packages = new ArrayList<>();
            String line;
            while((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String location = parts[0];
                int distance = Integer.parseInt(parts[1]);
                double value = Double.parseDouble(parts[2]);
                LocalDate date =  LocalDate.parse(parts[3]);
                Package p = new Package(location, distance, value, date);
                packages.add(p);
            }
            return packages;
        }
    }
}
