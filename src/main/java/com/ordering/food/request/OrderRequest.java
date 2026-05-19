package com.ordering.food.request;

import java.util.List;


import com.ordering.food.Entity.OrderType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    @NotNull(message = "Order type cannot be null")
    private OrderType orderType;

    // For dine-in orders
    private String tableNumber;

    // For delivery orders
    private String deliveryName;
    private String deliveryAddress;
    
    @Pattern(regexp = "^\\+?[0-9\\-\\s]{10,}$", message = "Invalid phone number format")
    private String phoneNumber;
    
    private String deliveryNotes;

    // Common fields
    @NotEmpty(message = "Order must contain at least one item")
    private List<OrderItemRequest> items;
    
    private String specialInstructions;
    
    private String paymentMethod;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemRequest {
        @NotNull(message = "Menu item ID cannot be null")
        private Long menuItemId;

        @NotNull(message = "Quantity cannot be null")
        @Min(value = 1, message = "Quantity must be at least 1")
        private Integer quantity;

        private String specialInstructions;
    }
}