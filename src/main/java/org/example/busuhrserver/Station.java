package org.example.busuhrserver;

public class Station {
//Stationnamen für die GUI werden gespeichert und DIVA für die API-Abfragen
    private final String diva;
    private final String name;

    public Station(String diva, String name) {
        this.diva = diva;
        this.name = name;
    }

    public String getDiva() {
        return diva;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
