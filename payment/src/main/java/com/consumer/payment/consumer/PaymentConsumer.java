package com.consumer.payment.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.consumer.payment.model.Order;
import com.consumer.payment.service.PaymentService;

@Service
public class PaymentConsumer {

    @Autowired
    private PaymentService paymentService;

    @KafkaListener(
            topics = "order-topic",
            groupId = "payment-group"
    )
    public void consume(Order order){

        paymentService.processPayment(order);
    }
}

