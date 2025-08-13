package com.burhan.anomalyorderapp.service.order;

import com.burhan.anomalyorderapp.domain.model.Order;
import java.math.BigDecimal;

public interface OrderService {
    Order createOrder(Long userId, BigDecimal amount);
    Order getOrder(Long orderId);
    void cancelOrder(Long orderId);
    void completeOrder(Long orderId);
} 