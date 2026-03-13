package com.banco.consumer;

import com.rabbitmq.client.*; 
import com.google.gson.Gson;
import java.util.UUID;

public class ConsumerService {

    private static final String[] COLAS = {
            "BANRURAL",
            "BAC",
            "GYT",
            "BI",
    };

    public void iniciar() throws Exception {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        Gson gson = new Gson();

        for(String cola : COLAS){

            channel.queueDeclare(cola, true, false, false, null);

            System.out.println("Escuchando cola: " + cola);

            DeliverCallback deliverCallback = (consumerTag, delivery) -> {

                String mensaje = new String(delivery.getBody(), "UTF-8");

                System.out.println("Mensaje recibido: " + mensaje);

                Transaccion t = gson.fromJson(mensaje, Transaccion.class);
                
                t.setIdTransaccion(t.getIdTransaccion() + "#JhonyDeLeon#" + UUID.randomUUID());

                t.setNombre("Jhony De León"); 
                t.setCarnet("0905-24-22282");

               boolean enviado = ApiClient.enviarTransaccion(t);

                if(enviado){

                    channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
                    System.out.println("ACK enviado exitosamente");

                }else{

                    System.out.println("Error en POST, no se confirma mensaje");

                }

            };

            channel.basicConsume(cola, false, deliverCallback, consumerTag -> {});
        }
    }
}