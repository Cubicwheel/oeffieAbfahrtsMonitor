package org.example.busuhrserver;
//Speichert die Daten für eine Zeile in Abfahrtstabelle
public class Departure {
    private final String line;
    private final String direction;
    private final int minutes;
    // Änderungen auf Vorschlag von Matthias
    private final int secondMinutes;
    private final int thirdMinutes;
    //eine Abfahrt wird erstellt mit Linie, Richtung und minuten
    public Departure(String line, String direction, int minutes, int secondMinutes, int thirdMinutes) {
        this.line = line;
        this.direction = direction;
        this.minutes = minutes;
        this.secondMinutes = secondMinutes;
        this.thirdMinutes = thirdMinutes;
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

    public int getSecondMinutes() {
        return secondMinutes;
    }

    public int getThirdMinutes() {
        return thirdMinutes;
    }
}
