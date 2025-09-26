package com.kafka.producer.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class KafkaScheduledProducer {

    private final KafkaProducerService producerService;
    private static final String TOPIC = "demo-topic";

    public KafkaScheduledProducer(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    // Runs every 2 minutes
    @Scheduled(fixedRate = 1000) // 120000 ms = 2 minutes
    public void sendMessageEveryTwoMinutes() {
        String message = "Hello Kafka! Time: " + LocalDateTime.now();
        for (int i = 0; i < 5000; i++) {
            producerService.sendMessage(TOPIC, message +"  " + i);
        }
       // producerService.sendMessage(TOPIC, message);
    }
}
