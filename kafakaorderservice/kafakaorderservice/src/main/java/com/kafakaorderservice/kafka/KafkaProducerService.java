package com.kafakaorderservice.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void publishOrderEvent(String message) {

        kafkaTemplate.send(
                "order-events",
                message
        );

        System.out.println("Message Sent");
    }
}