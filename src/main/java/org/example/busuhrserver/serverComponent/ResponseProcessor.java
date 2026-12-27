package org.example.busuhrserver.serverComponent;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.busuhrserver.oeffi;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class ResponseProcessor {
    public static List<OeffiSpecific> processResponse(HttpResponse<String> response, List<OeffiGeneral> oeffis) throws JsonProcessingException {
        String responseBody = response.body();
//        System.out.println(responseBody);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(responseBody);


        
        for (JsonNode monitor : root.at("/data/monitors")){
            for (JsonNode line : monitor.path("lines")){
                if(line.path("name").asText().equals(inputName) && line.path("towards").asText().equals(inputTowards)){
                    for(JsonNode depatureNo : line.at("/departures/departure")){
                        //System.out.println(line.at("/trafficjam").asBoolean());
                        String timePlanned = depatureNo.at("/departureTime/timePlanned").asText();
                        int countdown = depatureNo.at("/departureTime/countdown").asInt(-1);
                        boolean wheelchairAccessible = depatureNo.at("/vehicle/barrierFree").asBoolean();
                        boolean trafficjam = depatureNo.at("/vehicle/trafficjam").asBoolean();
                        oeffis.add(new oeffi(diva,inputName,inputTowards,timePlanned,countdown,wheelchairAccessible,trafficjam));
                    }
                }
            }
        }
        for(oeffi thing : oeffis){
            System.out.println(thing.timePlanned);
        }
    }
}
