package com.example.kafkaconsumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.kafkaconsumer.entity.Order;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "order-topic", groupId = "my-group")
    public void consume(Order order) {

        System.out.println("Order Received");
        System.out.println("Order Id      : " + order.getOrderId());
        System.out.println("Product Name  : " + order.getProductName());
        System.out.println("Price         : " + order.getPrice());
        System.out.println("Customer Name : " + order.getCustomerName());

    }
}