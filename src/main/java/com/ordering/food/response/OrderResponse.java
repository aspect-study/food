package com.ordering.food.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.ordering.food.Entity.Order;
import com.ordering.food.Entity.OrderType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private OrderType orderType;
    private String status;
    private BigDecimal totalAmount;
    private String specialInstructions;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private String paymentStatus;
    private String paymentMethod;
    private String tableNumber;
    private DeliveryInfoResponse deliveryInfo;
    private List<OrderItemResponse> items;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DeliveryInfoResponse {
        private String name;
        private String address;
        private String phoneNumber;
        private String deliveryNotes;
        private String deliveryStatus;
        private LocalDateTime estimatedDeliveryTime;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemResponse {
        private Long menuItemId;
        private String menuItemName;
        private Integer quantity;
        private BigDecimal price;
        private BigDecimal subtotal;
        private String specialInstructions;
    }

    public static OrderResponse fromOrder(Order order) {
        OrderResponseBuilder builder = OrderResponse.builder()
            .id(order.getId())
            .orderType(order.getOrderType())
            .status(order.getStatus())
            .totalAmount(order.getTotalAmount())
            .specialInstructions(order.getSpecialInstructions())
            .createdAt(order.getCreatedAt())
            .completedAt(order.getCompletedAt())
            .paymentStatus(order.getPaymentStatus())
            .tableNumber(order.getTableNumber());

        if (order.getDeliveryInfo() != null) {
            DeliveryInfoResponse deliveryInfo = DeliveryInfoResponse.builder()
                .name(order.getDeliveryInfo().getName())
                .address(order.getDeliveryInfo().getAddress())
                .phoneNumber(order.getDeliveryInfo().getPhoneNumber())
                .deliveryNotes(order.getDeliveryInfo().getDeliveryNotes())
                .deliveryStatus(order.getDeliveryInfo().getDeliveryStatus())
                .estimatedDeliveryTime(order.getDeliveryInfo().getEstimatedDeliveryTime())
                .build();
            builder.deliveryInfo(deliveryInfo);
        }

        List<OrderItemResponse> items = order.getOrderItems().stream()
            .map(item -> OrderItemResponse.builder()
                .menuItemId(item.getMenuItem().getId())
                .menuItemName(item.getMenuItem().getName())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .subtotal(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .specialInstructions(item.getSpecialInstructions())
                .build())
            .toList();
        builder.items(items);

        return builder.build();
    }
}