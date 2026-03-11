package com.consumer.notification.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.consumer.notification.model.Order;
import com.consumer.notification.service.NotificationService;

@Service
public class NotificationConsumer {

    @Autowired
    private NotificationService service;

    @KafkaListener(
            topics = "order-topic",
            groupId = "notification-group"
    )
    public void consume(Order order){

        service.sendNotification(order);
    }
}
