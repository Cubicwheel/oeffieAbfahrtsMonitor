package org.example.busuhrserver.serverComponent;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.busuhrserver.oeffi;

import java.io.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class Server {
    public static void main(String[] args) throws IOException, InterruptedException {

       // File startupLines = new File();
        Path startupLinesPath = Path.of("src/main/java/org/example/busuhrserver/serverComponent/startupLines.csv");
        List<OeffiGeneral> lines = new ArrayList<>();
        for (String line : Files.readAllLines(startupLinesPath)) {
            String[] parts = line.split(";");
            lines.add(new OeffiGeneral(parts[0].strip(), parts[1].strip(), parts[2].strip()));
        }




        LocalTime startTime = LocalTime.now();
        LocalTime endTime = startTime.plus(Duration.ofSeconds(100));
        do{

            HttpResponse<String> response = WienerLinienApiConnection.callWienerLinienApi(lines);
            String responseBody = response.body();
            List<OeffiSpecific> oeffiSpecifics= ResponseProcessor.processResponse(response,lines);
            for (OeffiSpecific oeffiSpecific : oeffiSpecifics){
                System.out.println(oeffiSpecific.countdown+" "+oeffiSpecific.timePlanned+" "+oeffiSpecific.trafficjam +" "+oeffiSpecific.wheelchairAccessible+" "+oeffiSpecific.diva+" "+oeffiSpecific.name+" "+oeffiSpecific.towards);
            }
            Thread.sleep(30000);
        }while (endTime.isAfter(LocalTime.now()));

    }
}
