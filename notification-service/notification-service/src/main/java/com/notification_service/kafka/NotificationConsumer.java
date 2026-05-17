package com.notification_service.kafka;

import com.notification_service.dto.OrderEvent;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener(
            topics = "order-events",
            groupId = "notification-group"
    )
    public void consume(OrderEvent event) {

        System.out.println("Message Received");

        System.out.println(
                "Order Id : " + event.getOrderId()
        );

        System.out.println(
                "Email : " + event.getEmail()
        );

        System.out.println(
                "Status : " + event.getStatus()
        );

        System.out.println("Notification Sent");
    }
}