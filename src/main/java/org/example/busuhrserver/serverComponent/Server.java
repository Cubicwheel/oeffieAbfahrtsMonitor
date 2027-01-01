package org.example.busuhrserver.serverComponent;

import java.io.*;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class Server {
    private static volatile String newDivaInputBuffer = null;
    private static List<OeffiGeneral> lines = new ArrayList<>();
    private static final Path startupLinesPath = Path.of("src/main/java/org/example/busuhrserver/serverComponent/startupLines.csv");

    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    public static void main(String[] args) throws IOException, InterruptedException {
        int Port = 4711;

        newDivaInputBuffer = Files.readString(startupLinesPath);


        scheduler.scheduleWithFixedDelay(() -> updateDepartures(lines),0 ,30, TimeUnit.SECONDS);
        new ClientCommunication(Port, Server::changeLines).listen();

    }

    private static void changeLines(String inputText) {
        for (String entry : inputText.split("\\|", -1)) {
            if (!entry.strip().matches("\\d+(;.*)?")) {
                System.err.println("Ignored invalid message: " + inputText);
                return;
            }
        }
        newDivaInputBuffer = inputText;
        try {
            Files.writeString(startupLinesPath, inputText);
        } catch (IOException e) {
            System.out.println("Coudn't save to startupLines.csv");
            e.printStackTrace();
        }
    }
    private static void generateLines(String inputText){
        lines.clear();
        for (String line : inputText.split("\\R|\\|")) {
            String[] parts = line.split(";");

            if (parts.length <= 2) {
                lines.add(new OeffiGeneral(parts[0].strip()));
            }else{
                lines.add(new OeffiGeneral(parts[0].strip(), parts[1].strip(), parts[2].strip()));
            }
        }
    }

    private static void updateDepartures(List<OeffiGeneral> lines) {
        try {
            generateLines(newDivaInputBuffer);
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
