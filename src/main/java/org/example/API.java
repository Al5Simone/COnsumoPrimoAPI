package org.example;

import com.google.gson.Gson;
import org.example.Pokemon;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private final String BASE_URL = "https://pokeapi.co/api/v2/";
    private HttpClient client;

    public API() {
        this.client = HttpClient.newHttpClient();
    }

    public Pokemon getPokemonByName(String name) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + name))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if(response.statusCode() != 200)
            throw new RuntimeException("Error " + response.statusCode() + "\n");

        Gson gson = new Gson();

        return gson.fromJson(response.body(), Pokemon.class);
    }


}
