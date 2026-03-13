package com.banco.producer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


public class Main {

	public static void main(String[] args) {
		
		 try {

	            ApiClient apiClient = new ApiClient();
	            ProducerService producer = new ProducerService();

	            String json = apiClient.obtenerTransacciones();

	            ObjectMapper mapper = new ObjectMapper();

	            JsonNode root = mapper.readTree(json);

	            JsonNode transacciones = root.get("transacciones");

	            for (JsonNode t : transacciones) {

	                String bancoDestino = t.get("bancoDestino").asText();

	                String transaccionJson = mapper.writeValueAsString(t);

	                producer.enviarMensaje(bancoDestino, transaccionJson);

	            }

	        } catch (Exception e) {

	            System.out.println("Error en el proceso: " + e.getMessage());

	        }

	    
		

	}

}
