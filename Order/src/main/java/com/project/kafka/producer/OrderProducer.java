package com.project.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.project.kafka.model.Order;

@Service
public class OrderProducer {

    @Autowired
    private KafkaTemplate<String, Order> kafkaTemplate;

    private static final String TOPIC = "order-topic";

    public void sendOrder(Order order){
        kafkaTemplate.send(TOPIC, order);
        System.out.println("Order Sent: " + order.getOrderId());
    }
}

