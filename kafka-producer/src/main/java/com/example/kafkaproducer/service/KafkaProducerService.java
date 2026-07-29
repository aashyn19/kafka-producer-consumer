package com.example.kafkaproducer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.kafkaproducer.entity.Order;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, Order> kafkaTemplate;

    private static final String TOPIC = "order-topic";

    public void sendMessage(Order order) {

        kafkaTemplate.send(TOPIC, order);

        System.out.println("Message Sent : " + order);

    }

}