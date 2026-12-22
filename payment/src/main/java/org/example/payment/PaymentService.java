package org.example.payment;

import lombok.RequiredArgsConstructor;
import org.example.common.OrderDTO;
import org.example.common.OrderStatusType;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentEventProducer eventProducer;

    public void processPayment(OrderDTO orderDTO) {
        orderDTO.setOrderStatus(OrderStatusType.PAYED);
        System.out.println("Произошла оплата заказа №" + orderDTO.getId());
        eventProducer.sendNewPayedOrdersEvent(orderDTO.getId());
    }
}
