package com.engineeringdigest.RestApi.Consumers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class NotificationConsumer {
    @KafkaListener(topics = "user-events", groupId = "notification-service")
    void handleUserEvents(String message)
    {
        log.info("Received notification event: {}", message);
        log.info("Sending Welcome Email");
    }
}
