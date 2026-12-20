package org.example.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentEventProducer {
    private final KafkaTemplate<String, String > kafkaTemplate;

    private static final String TOPIC = "payed_orders";

    public void sendNewPayedOrdersEvent (Long orderId) {
        String key = String.valueOf(orderId);
        String payload = """
            {
             "event_type": "Заказ оплачен!",
             "order_id": %d
            }
            """.formatted(orderId);

        kafkaTemplate.send(TOPIC, key, payload);
    }
}
