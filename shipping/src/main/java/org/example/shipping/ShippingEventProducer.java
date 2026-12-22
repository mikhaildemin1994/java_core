package org.example.shipping;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShippingEventProducer {
    private final KafkaTemplate<String, String > kafkaTemplate;

    private static final String TOPIC = "sent_orders";

    public void sendNewPayedOrdersEvent (Long orderId) {
        String key = String.valueOf(orderId);
        String payload = """
            {
             "event_type": "Заказ отправлен!",
             "order_id": %d
            }
            """.formatted(orderId);

        kafkaTemplate.send(TOPIC, key, payload);
    }
}
