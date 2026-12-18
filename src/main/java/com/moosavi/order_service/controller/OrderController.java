package com.moosavi.order_service.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.moosavi.order_service.dto.OrderRequest;
import com.moosavi.order_service.dto.OrderResponse;

import com.moosavi.order_service.entity.Order;
import com.moosavi.order_service.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderRequest request) {
        Order order = Order.builder()
                .orderNumber(request.getOrderNumber())
                .customerId(request.getCustomerId())
                .totalAmount(request.getTotalAmount())
                .status(request.getStatus())
                .build();

                Order saveOrder = orderService.createOrder(order);
                return ResponseEntity.status(HttpStatus.CREATED)
                        .body(toResponse(saveOrder));
    }
    
    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public OrderResponse getProductById(@PathVariable UUID id) {
        return toResponse(orderService.getOrderById(id));
    }

    @PutMapping("/{id}")
    public OrderResponse updateOrder(
            @PathVariable UUID id,
            @Valid @RequestBody OrderRequest request) {

        Order updatedOrder = Order.builder()
                .orderNumber(request.getOrderNumber())
                .customerId(request.getCustomerId())
                .totalAmount(request.getTotalAmount())
                .status(request.getStatus())
                .build();

        return toResponse(orderService.updateOrder(id, updatedOrder));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable UUID id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    private OrderResponse toResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .customerId(order.getCustomerId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }
}
