package com.kafka.kafka.services;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

  private List<String> msgs = new CopyOnWriteArrayList<>();

  @KafkaListener(topics = "example_readings", groupId = "my-spring-consumer-group")
  public void consume(String message) {
    System.out.println("Consumed message: " + message);
    this.msgs.add(message);
  }

  public List<String> getAll() {
    return msgs;
  }
}