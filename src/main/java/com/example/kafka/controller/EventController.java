package com.example.kafka.controller;

import com.example.kafka.dto.OrderEvent;
import com.example.kafka.dto.PaymentEvent;
import com.example.kafka.service.EventProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventProducer producer;

    public EventController(EventProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/order")
    public String sendOrder(@RequestBody OrderEvent order) {
        producer.sendOrder(order);
        return "✅ Order event sent!";
    }

    @PostMapping("/payment")
    public String sendPayment(@RequestBody PaymentEvent payment) {
        producer.sendPayment(payment);
        return "✅ Payment event sent!";
    }
}