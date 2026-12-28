package com.moosavi.order_service.event;


public record OrderCreatedEvent(
     String orderId,
     String productId,
     Integer quantity
    )
{}
