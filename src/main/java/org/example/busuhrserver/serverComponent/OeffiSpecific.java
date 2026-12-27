package org.example.busuhrserver.serverComponent;

public class OeffiSpecific extends OeffiGeneral {

    String timePlanned;
    int countdown;
    boolean wheelchairAccessible;
    boolean trafficjam;

    public OeffiSpecific(OeffiGeneral general, String timePlanned, int countdown, boolean wheelchairAccessible, boolean trafficjam) {
        super(general.diva, general.name, general.towards);
        this.timePlanned = timePlanned;
        this.countdown = countdown;
        this.wheelchairAccessible = wheelchairAccessible;
        this.trafficjam = trafficjam;
    }
}
