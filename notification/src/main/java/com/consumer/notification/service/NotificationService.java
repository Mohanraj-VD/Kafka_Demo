package com.consumer.notification.service;

import org.springframework.stereotype.Service;

import com.consumer.notification.model.Order;

@Service
public class NotificationService {

    public void sendNotification(Order order){

        System.out.println(
            "Notification sent for Order : "
            + order.getOrderId()
        );
    }
}
