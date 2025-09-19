package com.kafka.kafka.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.kafka.services.KafkaConsumerService;
import com.kafka.kafka.services.KafkaProducerService;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

  private final KafkaProducerService producerService;
  private final KafkaConsumerService consumerService;

  public KafkaController(KafkaProducerService producerService, KafkaConsumerService consumerService) {
    this.producerService = producerService;
    this.consumerService = consumerService;
  }

  @PostMapping("/publish")
  public String sendMessage(@RequestParam("message") String message) {
    this.producerService.sendMessage(message);
    return "Message sent to Kafka topic successfully!";
  }

  @GetMapping("/consume")
  public List<String> getMessages() {
    List<String> msgs = consumerService.getAll();

    for (String msg : msgs) {
      System.out.println(msg);
    }

    return this.consumerService.getAll();
  }
}