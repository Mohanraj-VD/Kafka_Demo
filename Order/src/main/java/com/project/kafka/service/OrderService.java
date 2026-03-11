package com.project.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.kafka.model.Order;
import com.project.kafka.producer.OrderProducer;

@Service
public class OrderService {

    @Autowired
    private OrderProducer producer;

    public String placeOrder(Order order){
        producer.sendOrder(order);
        return "Order placed successfully";
    }
}
