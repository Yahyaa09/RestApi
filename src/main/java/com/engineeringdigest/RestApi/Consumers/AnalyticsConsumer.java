package com.engineeringdigest.RestApi.Consumers;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AnalyticsConsumer {
    @KafkaListener(topics = "user-events", groupId = "analytics-service")
    void handleUserEvents(ConsumerRecord<String, String> record) {
        log.info("Received analytics event: partition={}, offset={}, key={}, value={}",
                record.partition(), record.offset(), record.key(), record.value());
        log.info("Received analytics event: {}", record.value());
    }
}
