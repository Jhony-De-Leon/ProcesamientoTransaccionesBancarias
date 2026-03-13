package com.banco.producer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;


public class ProducerService {
	
	 public void enviarMensaje(String cola, String mensaje) {

	        try {

	            ConnectionFactory factory = new ConnectionFactory();
	            factory.setHost("localhost"); 

	            Connection connection = factory.newConnection();
	            Channel channel = connection.createChannel();

	            channel.queueDeclare(cola, true, false, false, null);

	            channel.basicPublish("", cola, null, mensaje.getBytes());

	            System.out.println("Mensaje enviado a cola: " + cola);

	            channel.close();
	            connection.close();

	        } catch (Exception e) {

	            System.out.println("Error enviando mensaje: " + e.getMessage());

	        }
	    }
	
}
