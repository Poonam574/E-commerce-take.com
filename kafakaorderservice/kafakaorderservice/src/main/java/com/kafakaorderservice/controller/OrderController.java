package com.kafakaorderservice.controller;


import com.kafakaorderservice.kafka.KafkaProducerService;
import com.kafakaorderservice.payload.OrderEvent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @PostMapping("/send")
    public String sendOrder(
            @RequestBody OrderEvent event
    ) {

        kafkaProducerService.publishOrderEvent(String.valueOf(event));

        return "Order Event Sent Successfully";
    }
}
