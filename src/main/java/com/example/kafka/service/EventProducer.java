package com.example.kafka.service;

import com.example.kafka.dto.OrderEvent;
import com.example.kafka.dto.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public EventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderEvent event) {
        // key = customerId → ensures ordering for same customer
        kafkaTemplate.send("orders", event.getCustomerId(), event);
        System.out.println("✅ Sent OrderEvent: " + event);
    }

    public void sendPayment(PaymentEvent event) {
        // key = orderId → ensures all payments of an order stay ordered
        kafkaTemplate.send("payments", event.getOrderId(), event);
        System.out.println("✅ Sent PaymentEvent: " + event);
    }
}
