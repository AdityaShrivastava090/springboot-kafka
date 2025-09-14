package com.example.kafka.consumer;

import com.example.kafka.dto.OrderEvent;
import com.example.kafka.dto.PaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventConsumer {


    @KafkaListener(topics = "orders", groupId = "order-service")
    public void consumeOrder(OrderEvent event) {
        System.out.println("📩 Received OrderEvent: " + event.getOrderId());
    }

    @KafkaListener(topics = "payments", groupId = "payment-service")
    public void consumePayment(PaymentEvent event) {
        System.out.println("📩 Received PaymentEvent: " + event.getPaymentId());
    }

}
