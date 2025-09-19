package com.kafka.kafka.services;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

  private static final String TOPIC = "example_readings";
  private final KafkaTemplate<String, String> kafkaTemplate;

  public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void sendMessage(String message) {
    System.out.println("Producing message: " + message);
    // The send method is asynchronous
    this.kafkaTemplate.send(TOPIC, message);
  }
}
