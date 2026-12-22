package org.example.common;

import lombok.Data;

@Data
public class OrderDTO {
    private Long id;
    private String productName;
    private Long productCount;
    private String email;
    private OrderStatusType orderStatus;
}
