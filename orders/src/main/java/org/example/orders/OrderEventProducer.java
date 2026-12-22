package org.example.orders;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderEventProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "new_orders";

    public void sendNewOrdersCreateEvent (Long orderId) {
        String key = String.valueOf(orderId);
        String payload = """
            {
             "event_type": "Создан новый заказ!",
             "order_id": %d
            }
            """.formatted(orderId);

        kafkaTemplate.send(TOPIC, key, payload);
    }
}
