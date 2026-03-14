package com.banco.consumer;

public class Main {

    public static void main(String[] args) {

        try {

            ConsumerService consumer = new ConsumerService();
            consumer.iniciar();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
