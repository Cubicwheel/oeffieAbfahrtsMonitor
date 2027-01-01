package org.example.busuhrserver.serverComponent;

import java.io.*;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class Server {
    public static void main(String[] args) throws IOException, InterruptedException {

        Path startupLinesPath = Path.of("src/main/java/org/example/busuhrserver/serverComponent/startupLines.csv");
        List<OeffiGeneral> lines = new ArrayList<>();
        for (String line : Files.readAllLines(startupLinesPath)) {
            String[] parts = line.split(";");
            if (parts.length <= 2) {
                lines.add(new OeffiGeneral(parts[0].strip()));
            }else{
                lines.add(new OeffiGeneral(parts[0].strip(), parts[1].strip(), parts[2].strip()));
            }
        }
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleWithFixedDelay(() -> updateDepartures(lines),0 ,30, TimeUnit.SECONDS);

    }
    private static void updateDepartures(List<OeffiGeneral> lines) {
        try {
            HttpResponse<String> response = WienerLinienApiConnection.callWienerLinienApi(lines);
            List<OeffiSpecific> departures = ResponseProcessor.processResponse(response, lines);
            for (OeffiSpecific oeffiSpecific : departures) {
                System.out.println(oeffiSpecific.countdown + " " + oeffiSpecific.name + " " + oeffiSpecific.towards);
            }
        } catch (Exception e) {
            System.err.println("Update failed, retrying in 30s: " + e);
        }
    }
}
