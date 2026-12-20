package com.moosavi.order_service.dto;
import java.math.BigDecimal;
import java.util.UUID;

import com.moosavi.order_service.entity.OrderStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {

    private UUID customerId;
    
    private UUID productId;

    private BigDecimal totalAmount;

    private OrderStatus status;

    private String orderNumber;
}