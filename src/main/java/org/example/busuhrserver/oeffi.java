package org.example.busuhrserver;

public class oeffi {
    String diva;
    String name;
    String towards;
    String timePlanned;
    int countdown;
    boolean wheelchairAccessible;
    boolean trafficjam;

    public oeffi(String diva, String name, String towards,  String timePlanned, int countdown, boolean wheelchairAccessible, boolean trafficjam) {
        this.name = name;
        this.towards = towards;
        this.diva = diva;
        this.timePlanned = timePlanned;
        this.countdown = countdown;
        this.wheelchairAccessible = wheelchairAccessible;
        this.trafficjam = trafficjam;
    }
}
