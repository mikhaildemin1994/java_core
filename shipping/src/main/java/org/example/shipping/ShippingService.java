package org.example.shipping;

import lombok.RequiredArgsConstructor;
import org.example.common.OrderDTO;
import org.example.common.OrderStatusType;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShippingService {
    private final ShippingEventProducer shippingEventProducer;

    public void processShipping(OrderDTO orderDTO) {
        orderDTO.setOrderStatus(OrderStatusType.SHIPPED);
        System.out.println("Заказ №" + orderDTO.getId() + " отправлен!");
        shippingEventProducer.sendNewPayedOrdersEvent(orderDTO.getId());
    }
}
