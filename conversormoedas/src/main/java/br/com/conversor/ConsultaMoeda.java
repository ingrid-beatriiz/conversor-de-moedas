package br.com.conversor;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoeda {

    public Moeda buscaMoeda(String moedaBase, String moedaAlvo, double valor) {
        String apiKey = "6c84f502b122c1fb12150952"; 
        
        String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + moedaBase + "/" + moedaAlvo + "/" + valor;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET() 
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            
            JsonElement elemento = JsonParser.parseString(response.body());
            JsonObject objectRoot = elemento.getAsJsonObject();
            
          
            double conversionRate = objectRoot.get("conversion_rate").getAsDouble();
            double conversionResult = objectRoot.get("conversion_result").getAsDouble();
            
            
            return new Moeda(moedaBase, moedaAlvo, conversionRate, conversionResult);
            
        } catch (Exception e) {
            throw new RuntimeException("Não foi possível realizar a conversão com essas moedas.");
        }
    }
}