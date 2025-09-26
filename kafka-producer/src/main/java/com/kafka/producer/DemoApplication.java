package com.kafka.producer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.ProducerListener;
import org.springframework.kafka.transaction.KafkaTransactionManager;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	@Bean
	public KafkaTemplate<String, String> kafkaTemplate(
			ProducerFactory<String, String> producerFactory,
			ProducerListener<String, String> producerListener) {
		KafkaTemplate<String, String> template = new KafkaTemplate<>(producerFactory);
		template.setProducerListener(producerListener); // ✅ manual registration
		return template;
	}

	//@Bean
	public KafkaTransactionManager<String, String> kafkaTransactionManager(KafkaTemplate<String, String> kafkaTemplate) {
		return new KafkaTransactionManager<>(kafkaTemplate.getProducerFactory());
	}

}
