package com.kafka.producer.service;

import org.apache.kafka.common.Metric;
import org.apache.kafka.common.MetricName;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class KafkaMetricsService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaMetricsService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void printProducerMetrics() {
        Map<MetricName, ? extends Metric> metrics = kafkaTemplate.metrics();

        metrics.forEach((name, metric) -> {
            System.out.println(name.name() + " (" + name.group() + ") = " + metric.metricValue());
        });
    }
}
