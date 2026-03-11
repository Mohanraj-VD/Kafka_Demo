package com.consumer.payment.service;

import org.springframework.stereotype.Service;

import com.consumer.payment.model.Order;

@Service
public class PaymentService {

    public void processPayment(Order order){

        System.out.println(
            "Processing payment for Order : "
            + order.getOrderId()
        );

        System.out.println("Payment Successful");
    }
}

