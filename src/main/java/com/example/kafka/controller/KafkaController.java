package com.example.kafka.controller;

import com.example.kafka.service.ProducerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final ProducerService producerService;

    public KafkaController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/publish")
    public String sendMessage(@RequestParam String key, @RequestParam String message) {
        producerService.sendMessage("my-topic", key, message);
        return "Message sent!";
    }

    /**
     *      API to send message via configurable
     */
    @PostMapping("/send")
    public String send(@RequestParam String topic,
                       @RequestParam(required = false) String key,
                       @RequestParam String message) {
        producerService.sendMessage(topic, key, message);
        return "Message sent to topic " + topic;
    }
}