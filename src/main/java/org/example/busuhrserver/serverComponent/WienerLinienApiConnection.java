package org.example.busuhrserver.serverComponent;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class WienerLinienApiConnection {


    public static HttpResponse<String> callWienerLinienApi(List<OeffiGeneral> lines) throws IOException, InterruptedException {

        List<String> divas = createDivaArrayList(lines);
        HttpRequest request = createRequest(divas);
        return sendRequest(request);



    }
    private static HttpResponse<String> sendRequest(HttpRequest request) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response;
    }
    public static List<String> createDivaArrayList(List<OeffiGeneral> lines){
        List<String> divas = new ArrayList<>();
        for (OeffiGeneral line : lines){
            if (!divas.contains(line.diva)){
                divas.add(line.diva);
            }
        }
//        for (String diva : divas){
//            System.out.println("divatest "+diva);
//        }
        return divas;
    }
    private static HttpRequest createRequest(List<String> divas){
        String inputUrl = "http://www.wienerlinien.at/ogd_realtime/monitor?diva=";
        String inputUrlClose = "&activateTrafficInfo=stoerungkurz&activateTrafficInfo=stoerunglang&activateTrafficInfo=aufzugsinfo";

        for (String diva : divas){
            inputUrl += diva+"&diva=";
        }
        inputUrl = inputUrl.substring(0, inputUrl.length()-6);
        inputUrl += inputUrlClose;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(inputUrl))
                .GET()
                .header("Accept","application/json")
                .header("Content-Type","application/json")
                .build();
//        System.out.println(inputUrl);
        return request;
    }
}
