package org.example.shipping;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ShippingEventConsumer {

    @KafkaListener(topics = "payed_orders", groupId = "payment-group")
    public void listen(ConsumerRecord<String, String> record) {
        String key = record.key();
        String value = record.value();

        log.info("Received event from topic={}, partition={}, offset={}",
                record.topic(), record.partition(), record.offset());
        log.info("Key: {}, Value: {}", key, value);
    }
}
