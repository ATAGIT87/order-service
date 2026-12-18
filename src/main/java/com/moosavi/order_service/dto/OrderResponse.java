package com.moosavi.order_service.dto;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.moosavi.order_service.entity.OrderStatus;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class OrderResponse {

    private UUID id;
    private String orderNumber;
    private UUID customerId;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}