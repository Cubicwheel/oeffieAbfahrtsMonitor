package org.example.busuhrserver;
//Speichert die Daten für eine Zeile in Abfahrtstabelle
public class Departure {
    private final String line;
    private final String direction;
    private final int minutes;
    //eine Abfahrt wird erstellt mit Linie, Richtung und minuten
    public Departure(String line, String direction, int minutes) {
        this.line = line;
        this.direction = direction;
        this.minutes = minutes;
    }

    public String getLine() {
        return line;
    }

    public String getDirection() {
        return direction;
    }

    public int getMinutes() {
        return minutes;
    }
}
