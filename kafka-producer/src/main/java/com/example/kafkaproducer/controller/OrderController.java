package com.example.kafkaproducer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.kafkaproducer.entity.Order;
import com.example.kafkaproducer.service.KafkaProducerService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private KafkaProducerService producerService;

    @PostMapping
    public String sendMessage(@RequestBody Order order) {

        producerService.sendMessage(order);

        return "Order Sent Successfully";

    }

}