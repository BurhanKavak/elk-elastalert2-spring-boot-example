package com.burhan.anomalyorderapp.controller;

import com.burhan.anomalyorderapp.domain.model.Order;
import com.burhan.anomalyorderapp.service.order.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders", description = "Order management APIs")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Operation(
            summary = "Create a new order",
            description = "Creates a new order for the specified user with given amount"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Order created successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid request parameters"
    )
    @ApiResponse(
            responseCode = "403",
            description = "User account is locked"
    )
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestParam Long userId, 
                                           @RequestParam BigDecimal amount) {
        Order order = orderService.createOrder(userId, amount);
        return ResponseEntity.ok(order);
    }

    @Operation(
            summary = "Get order details",
            description = "Retrieves details of a specific order"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Order details retrieved successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Order not found"
    )
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable Long orderId) {
        Order order = orderService.getOrder(orderId);
        return ResponseEntity.ok(order);
    }

    @Operation(
            summary = "Cancel order",
            description = "Cancels a specific order"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Order cancelled successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Order not found"
    )
    @PostMapping("/{orderId}/cancel")
    public ResponseEntity<Void> cancelOrder(@PathVariable Long orderId) {
        orderService.cancelOrder(orderId);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Complete order",
            description = "Marks a specific order as completed"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Order completed successfully"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Order not found"
    )
    @PostMapping("/{orderId}/complete")
    public ResponseEntity<Void> completeOrder(@PathVariable Long orderId) {
        orderService.completeOrder(orderId);
        return ResponseEntity.ok().build();
    }
} 