package org.example.notifications;

import org.example.common.OrderDTO;
import org.example.common.OrderStatusType;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    public void sendSuccessfulShippingNotification(OrderDTO orderDTO) {
        orderDTO.setOrderStatus(OrderStatusType.SHIPPED);
        System.out.println("Ваш заказ " + orderDTO.getId() + " успешно доставлен!");
    }
}
