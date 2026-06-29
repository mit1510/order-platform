package com.freelance.order_platform.kafka;

import com.freelance.order_platform.dto.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderEventConsumer {


    @KafkaListener(
            topics = "order-events",
            groupId = "order-service"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println("==========================");
        System.out.println("Kafka Event Received");
        System.out.println("Order Id : " + event.getOrderId());
        System.out.println("Product  : " + event.getProductName());
        System.out.println("Amount   : " + event.getAmount());
        System.out.println("==========================");
    }
}
