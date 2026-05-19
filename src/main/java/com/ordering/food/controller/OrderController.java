package com.ordering.food.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.ordering.food.Entity.Order;
import com.ordering.food.request.OrderRequest;
import com.ordering.food.response.OrderResponse;
import com.ordering.food.service.OrderService;
import com.ordering.food.security.CustomUserDetails;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        Order order = orderService.createOrder(request, extractUserId(userDetails));
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(OrderResponse.fromOrder(order));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getUserOrders(
            @AuthenticationPrincipal UserDetails userDetails) {
        List<Order> orders = orderService.getUserOrders(extractUserId(userDetails));
        List<OrderResponse> responses = orders.stream()
                .map(OrderResponse::fromOrder)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        Order order = orderService.getOrder(id);
        if (!order.getUser().getId().equals(extractUserId(userDetails))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.ok(OrderResponse.fromOrder(order));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        Order order = orderService.getOrder(id);
        if (!order.getUser().getId().equals(extractUserId(userDetails))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        order = orderService.updateOrderStatus(id, "CANCELLED");
        return ResponseEntity.ok(OrderResponse.fromOrder(order));
    }

    private Long extractUserId(UserDetails userDetails) {
        if (userDetails instanceof CustomUserDetails) {
            return ((CustomUserDetails) userDetails).getId();
        }
        throw new IllegalStateException("Unable to extract user ID from authentication");
    }
}