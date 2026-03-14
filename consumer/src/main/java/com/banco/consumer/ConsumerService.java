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

    private static final String COLA_RECHAZADOS = "cola_rechazados";

    public void iniciar() throws Exception {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        Gson gson = new Gson();

        channel.queueDeclare(COLA_RECHAZADOS, true, false, false, null);

        for(String cola : COLAS){

            channel.queueDeclare(cola, true, false, false, null);

            System.out.println("Escuchando cola: " + cola);

            DeliverCallback deliverCallback = (consumerTag, delivery) -> {

                String mensaje = new String(delivery.getBody(), "UTF-8");

                Transaccion t = gson.fromJson(mensaje, Transaccion.class);

                System.out.println("\nCola atendida: " + cola);
                System.out.println("Procesando ID: " + t.getIdTransaccion());

                if(t.getMonto() > 4000){

                    System.out.println("ID Transaccion: " + t.getIdTransaccion());
                    System.out.println("Monto: Q" + t.getMonto());
                    System.out.println("Estado: RECHAZADA");

                    channel.basicPublish("", COLA_RECHAZADOS, null, mensaje.getBytes());

                    System.out.println("Transacción enviada a cola_rechazados");

                    channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);

                }else{

                    t.setIdTransaccion(t.getIdTransaccion() + "#JhonyDeLeon#" + UUID.randomUUID());

                    t.setNombre("Jhony De León"); 
                    t.setCarnet("0905-24-22282");

                    System.out.println("ID Transaccion: " + t.getIdTransaccion());
                    System.out.println("Monto: Q" + t.getMonto());
                    System.out.println("Estado: ACEPTADA");

                    boolean enviado = ApiClient.enviarTransaccion(t);

                    if(enviado){

                        channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
                        System.out.println("ACK enviado exitosamente");

                    }else{

                        System.out.println("Error en POST, no se confirma mensaje");

                    }
                }

            };

            channel.basicConsume(cola, false, deliverCallback, consumerTag -> {});
        }
    }
}