package com.banco.consumer;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class ApiClient {
	
	private static final String URL = 
		    "https://7e0d9ogwzd.execute-api.us-east-1.amazonaws.com/default/guardarTransacciones";

		    public static boolean enviarTransaccion(Transaccion transaccion) {

		        try {

		            Gson gson = new Gson();
		            String json = gson.toJson(transaccion);

		            HttpRequest request = HttpRequest.newBuilder()
		                    .uri(URI.create(URL))
		                    .header("Content-Type", "application/json")
		                    .POST(HttpRequest.BodyPublishers.ofString(json))
		                    .build();

		            HttpClient client = HttpClient.newHttpClient();

		            HttpResponse<String> response =
		                    client.send(request, HttpResponse.BodyHandlers.ofString());

		            System.out.println("Respuesta API: " + response.body());

		            return response.statusCode() == 201;

		        } catch (Exception e) {
		            e.printStackTrace();
		            return false;
		        }
		    }

}
