package org.example;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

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
                .uri(new URI(BASE_URL + "pokemon/" + name.toLowerCase().trim()))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200)
            throw new RuntimeException("Error " + response.statusCode() + "\n");

        Gson gson = new Gson();
        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

        int id = json.get("id").getAsInt();
        String nome = json.get("name").getAsString();

        // Usa direttamente i tuoi record Types e Type!
        Types[] types = gson.fromJson(json.get("types"), Types[].class);
        String tipo1 = types[0].type().name();
        String tipo2 = types.length > 1 ? types[1].type().name() : "";

        int hp = json.getAsJsonArray("stats").get(0).getAsJsonObject().get("base_stat").getAsInt();
        String abilita = json.getAsJsonArray("abilities").get(0).getAsJsonObject().getAsJsonObject("ability").get("name").getAsString();

        return new Pokemon(id, nome, tipo1, tipo2, hp, abilita);

    }
}