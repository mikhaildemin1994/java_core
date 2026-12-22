package org.example.orders;

import lombok.RequiredArgsConstructor;
import org.example.common.OrderDTO;
import org.example.common.OrderStatusType;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final Map<Long, OrderDTO> orderList = new ConcurrentHashMap<>();
    private final OrderEventProducer serviceProducer;

    public OrderDTO getById(Long id) {
        if(!orderList.containsKey(id)) {
            throw new IllegalArgumentException("Заказ не найден!");
        }
        return orderList.get(id);
    }

    public void create(OrderDTO item) {
        long nextId = (orderList.isEmpty() ? 0 : orderList.size()) + 1;

        item.setOrderStatus(OrderStatusType.CREATED);
        orderList.put(nextId, item);
        serviceProducer.sendNewOrdersCreateEvent(item.getId());
    }
}
