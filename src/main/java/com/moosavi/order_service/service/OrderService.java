package com.moosavi.order_service.service;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

import com.moosavi.order_service.client.ProductClient;
import com.moosavi.order_service.dto.OrderRequest;
import com.moosavi.order_service.dto.ProductResponse;
import com.moosavi.order_service.entity.Order;
import com.moosavi.order_service.entity.OrderStatus;
import com.moosavi.order_service.event.OrderCreatedEvent;
import com.moosavi.order_service.repository.OrderRepository;
import com.moosavi.order_service.service.producer.OrderEventProducer;

@Service
public class OrderService {

private final OrderRepository orderRepository;
private final ProductClient productClient;
private final OrderEventProducer orderEventProducer;

    public OrderService (OrderRepository orderRepository, ProductClient productClient, OrderEventProducer orderEventProducer){
    this.orderRepository = orderRepository;
    this.productClient = productClient;
    this.orderEventProducer = orderEventProducer;
    }

    public Order createOrder(OrderRequest orderRequest){

    ProductResponse product = this.getProductById(orderRequest.getProductId());

    if(product == null || product.getStockQuantity() < 1){
        throw new IllegalArgumentException("Product is not available");
    }

    Order order = Order.builder()
            .customerId(orderRequest.getCustomerId())
            .productId(orderRequest.getProductId())
            .totalAmount(product.getPrice())
            .status(OrderStatus.PENDING)
            .orderNumber(UUID.randomUUID().toString())
            .build();        
    Order savedOrder = orderRepository.save(order);

    OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(
        savedOrder.getId().toString(),
        savedOrder.getProductId().toString(),
        1
    );
    orderEventProducer.sendOrderCreatedEvent(orderCreatedEvent);

    return savedOrder;
    }

    public List<Order> getAllOrders(){
    return orderRepository.findAll();
    }

    public Order getOrderById(UUID id){
        return orderRepository.findById(id).orElse(null);
    }

    public Order updateOrder(UUID id, Order orderDetails){
        Order order = orderRepository.findById(id).orElse(null);
        if(order != null){
            order.setOrderNumber(orderDetails.getOrderNumber());
            order.setCustomerId(orderDetails.getCustomerId());
            order.setTotalAmount(orderDetails.getTotalAmount());
            order.setStatus(orderDetails.getStatus());
            return orderRepository.save(order);
        }
        return null;
    }
    public Order deleteOrder(UUID id){
        Order order = orderRepository.findById(id).orElse(null);
        if(order != null){
            orderRepository.delete(order);
            return order;
        }
        return null;
    }

    public ProductResponse getProductById(UUID productId) {
        return productClient.getProductById(productId);
    }
}
