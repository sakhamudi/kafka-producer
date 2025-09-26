package com.kafka.producer.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    KafkaMetricsService kafkaMetricsService;

    private static final String DLQ_TOPIC = "dlq-topic";
    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate,
                                KafkaMetricsService kafkaMetricsService) {
        this.kafkaTemplate = kafkaTemplate;
        this.kafkaMetricsService = kafkaMetricsService;
    }

   // @Transactional("kafkaTransactionManager")
    public void sendMessage(String topic, String message) {
        //kafkaTemplate.send(topic, message);
       // kafkaTemplate.send(topic, "user123", message);
        //specific partition
        kafkaTemplate.send(topic, 0,"user123", message);
        System.out.println("✅ Sent message: " + message + " to topic: " + topic);
        kafkaMetricsService.printProducerMetrics();
    }
}
