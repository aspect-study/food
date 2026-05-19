package com.ordering.food.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ordering.food.Entity.*;
import com.ordering.food.exception.*;
import com.ordering.food.repository.*;
import com.ordering.food.request.OrderRequest;
import com.ordering.food.request.OrderRequest.OrderItemRequest;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {
    
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final DeliveryInfoRepository deliveryInfoRepository;
    private final MenuItemRepository menuItemRepository;
    
    public Order createOrder(OrderRequest request, Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
            
        Order order = new Order();
        order.setUser(user);
        order.setOrderType(request.getOrderType());
        order.setStatus("PENDING");
        order.setPaymentStatus("UNPAID");
        order.setSpecialInstructions(request.getSpecialInstructions());
        order.setCreatedAt(LocalDateTime.now());
            
        if (OrderType.DINE_IN.equals(request.getOrderType())) {
            order.setTableNumber(request.getTableNumber());
        } else {
            DeliveryInfo deliveryInfo = new DeliveryInfo();
            deliveryInfo.setName(request.getDeliveryName());
            deliveryInfo.setAddress(request.getDeliveryAddress());
            deliveryInfo.setPhoneNumber(request.getPhoneNumber());
            deliveryInfo.setDeliveryNotes(request.getDeliveryNotes());
            deliveryInfo.setDeliveryStatus("PENDING");
            deliveryInfo.setEstimatedDeliveryTime(calculateEstimatedDeliveryTime());
            deliveryInfo.setOrder(order);
            
            order.setDeliveryInfo(deliveryInfo);
        }
        
        List<OrderItem> orderItems = createOrderItems(request.getItems(), order);
        order.setOrderItems(orderItems);
        order.setTotalAmount(calculateTotal(orderItems));
        
        return orderRepository.save(order);
    }
    
    private List<OrderItem> createOrderItems(List<OrderItemRequest> itemRequests, Order order) {
        return itemRequests.stream()
            .map(itemRequest -> {
                MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
                    .orElseThrow(() -> new MenuItemNotFoundException("Menu item not found with id: " + itemRequest.getMenuItemId()));
                
                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setMenuItem(menuItem);
                orderItem.setQuantity(itemRequest.getQuantity());
                orderItem.setPrice(menuItem.getPrice());
                orderItem.setSpecialInstructions(itemRequest.getSpecialInstructions());
                return orderItem;
            })
            .collect(Collectors.toList());
    }
    
    private BigDecimal calculateTotal(List<OrderItem> orderItems) {
        return orderItems.stream()
            .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    private LocalDateTime calculateEstimatedDeliveryTime() {
        return LocalDateTime.now().plusHours(1);
    }
    
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + orderId));
            
        order.setStatus(status);
        
        if ("COMPLETED".equals(status)) {
            order.setCompletedAt(LocalDateTime.now());
        }
        
        return orderRepository.save(order);
    }
    
    public List<Order> getUserOrders(Long userId) {
        userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        return orderRepository.findByUserId(userId);
    }
    
    public Order getOrder(Long orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + orderId));
    }
}