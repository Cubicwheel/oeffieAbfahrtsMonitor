package org.example.busuhrserver;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
//die Stationen aus der .csv Datei auslesen
public class StationLoader {
    public static ArrayList<Station> loadStation() throws IOException {
        ArrayList<Station> stations = new ArrayList<>();
        ArrayList<String> divaNumbers = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                    new FileReader("informationResources/wienerlinien-ogd-haltepunkte.csv"))){
            reader.readLine();
            String line;

            while ((line = reader.readLine()) != null){
                String[] parts = line.split(";", -1);
                if (parts.length < 4){
                    continue;
                }
                String diva = parts[1];
                String name = parts[2];
                String city = parts[3];

                if (city.equals("Wien") && !name.isEmpty() && !diva.isEmpty()){
                    if (!divaNumbers.contains(diva)){
                        stations.add(new Station(diva, name));
                        divaNumbers.add(diva);
                    }
                }
            }
        }
        return stations;
    }
}
