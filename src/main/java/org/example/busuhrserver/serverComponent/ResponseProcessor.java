package org.example.busuhrserver.serverComponent;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class ResponseProcessor {
    public static List<OeffiSpecific> processResponse(HttpResponse<String> response, List<OeffiGeneral> oeffisGeneral) throws JsonProcessingException {
        String responseBody = response.body();
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(responseBody);
        int i =0;
        List<OeffiSpecific> oeffisSpecific = new ArrayList<OeffiSpecific>() {};
        System.out.println(responseBody);
        for (OeffiGeneral oeffiGeneral : oeffisGeneral ){
            for (JsonNode monitor : root.at("/data/monitors")){
                for (JsonNode line : monitor.path("lines")){
                    i=0;
                    if (monitor.at("/locationStop/properties/name").asText().equals(oeffiGeneral.diva)
                            && (oeffiGeneral.name == null || line.path("name").asText().equals(oeffiGeneral.name))
                            && (oeffiGeneral.towards == null || line.path("towards").asText().equals(oeffiGeneral.towards))) {
                        for(JsonNode depatureNo : line.at("/departures/departure")){
                            String timePlanned = depatureNo.at("/departureTime/timePlanned").asText();
                            int countdown = depatureNo.at("/departureTime/countdown").asInt(-1);
                            boolean wheelchairAccessible = depatureNo.at("/vehicle/barrierFree").asBoolean();
                            boolean trafficjam = depatureNo.at("/vehicle/trafficjam").asBoolean();
                            String name = line.path("name").asText();
                            String towards = line.path("towards").asText();
                            oeffisSpecific.add(new OeffiSpecific(new OeffiGeneral(oeffiGeneral.diva,name,towards), timePlanned,countdown,wheelchairAccessible,trafficjam));
                            i++;
                            if (i>=3){
                                break;
                            }
                        }
                    }
                }
            }
        }
        return oeffisSpecific;
    }
}
