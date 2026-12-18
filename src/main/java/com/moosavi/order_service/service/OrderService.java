package com.moosavi.order_service.service;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import com.moosavi.order_service.entity.Order;
import com.moosavi.order_service.repository.OrderRepository;

@Service
public class OrderService {

private final OrderRepository orderRepository;
    public OrderService (OrderRepository orderRepository){
    this.orderRepository = orderRepository;
    }

    public Order createOrder(Order order){
    order.setOrderNumber(UUID.randomUUID().toString());
    return orderRepository.save(order);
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
}
