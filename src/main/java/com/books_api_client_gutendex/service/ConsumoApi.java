package com.books_api_client_gutendex.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoApi {
    public String obtenerDatos(String url) {
        try{
            HttpClient client = HttpClient.newBuilder()
                    .followRedirects(HttpClient.Redirect.NORMAL) //Normalmente cuando se llama a la URL el servidor pueede responder (200 OK) o (301/302 que son redirects + header Location: <otra URL>) y gracias a esta linea el cliente sigue automaticamente los redirects
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json") //Le dice al servidor (no importa las representaciones que tenga el recurso) que queremos la representacion en JSON
                    .GET()
                    .build();
            HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

//            System.out.println("STATUS => " + response.statusCode());
//            System.out.println("LOCATION => " + response.headers().firstValue("location").orElse("(no location)"));
//            System.out.println("BODY LENGTH => " + (response.body() == null ? "null" : response.body().length()));

            return response.body();

        } catch (IOException e){
            throw new RuntimeException(e);
        } catch (InterruptedException e){
            throw new RuntimeException(e);
        }
    }
}