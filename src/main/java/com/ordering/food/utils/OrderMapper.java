package com.ordering.food.utils;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.ordering.food.Entity.Order;
import com.ordering.food.response.OrderResponse;
import com.ordering.food.response.OrderResponse.DeliveryInfoResponse;
import com.ordering.food.response.OrderResponse.OrderItemResponse;

@Component
public class OrderMapper {
   
   public OrderResponse toResponse(Order order) {
       var response = OrderResponse.builder()
           .id(order.getId())
           .orderType(order.getOrderType())
           .status(order.getStatus())
           .totalAmount(order.getTotalAmount())
           .createdAt(order.getCreatedAt())
           .completedAt(order.getCompletedAt())
           .paymentStatus(order.getPaymentStatus())
           .paymentMethod(order.getPaymentMethod())
           .tableNumber(order.getTableNumber())
           .specialInstructions(order.getSpecialInstructions())
           .build();
           
       if (order.getDeliveryInfo() != null) {
           response.setDeliveryInfo(DeliveryInfoResponse.builder()
               .name(order.getDeliveryInfo().getName())
               .address(order.getDeliveryInfo().getAddress())
               .phoneNumber(order.getDeliveryInfo().getPhoneNumber())
               .deliveryNotes(order.getDeliveryInfo().getDeliveryNotes())
               .deliveryStatus(order.getDeliveryInfo().getDeliveryStatus())
               .estimatedDeliveryTime(order.getDeliveryInfo().getEstimatedDeliveryTime())
               .build());
       }
       
       response.setItems(order.getOrderItems().stream()
           .map(item -> OrderItemResponse.builder()
               .menuItemId(item.getMenuItem().getId())
               .menuItemName(item.getMenuItem().getName())
               .quantity(item.getQuantity())
               .price(item.getPrice())
               .subtotal(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
               .specialInstructions(item.getSpecialInstructions())
               .build())
           .toList());
           
       return response;
   }
}