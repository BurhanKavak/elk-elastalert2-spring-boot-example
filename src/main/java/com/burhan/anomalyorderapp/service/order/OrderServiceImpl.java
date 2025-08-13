package com.burhan.anomalyorderapp.service.order;

import com.burhan.anomalyorderapp.domain.model.Order;
import com.burhan.anomalyorderapp.domain.model.User;
import com.burhan.anomalyorderapp.repository.OrderRepository;
import com.burhan.anomalyorderapp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class OrderServiceImpl implements OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderServiceImpl.class);
    
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Order createOrder(Long userId, BigDecimal amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.isLocked()) {
            logger.error("Order creation attempt by locked user - userId: {}, amount: {}", userId, amount);
            throw new RuntimeException("User account is locked");
        }

        Order order = new Order(user, amount);
        order = orderRepository.save(order);
        
        logger.info("Order created successfully - orderId: {}, userId: {}, amount: {}", 
                   order.getId(), userId, amount);
        
        return order;
    }

    @Override
    public Order getOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
                
        logger.info("Order retrieved - orderId: {}, userId: {}, status: {}", 
                   order.getId(), order.getUser().getId(), order.getStatus());
                   
        return order;
    }

    @Override
    @Transactional
    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
                
        order.setStatus("CANCELLED");
        orderRepository.save(order);
        
        logger.info("Order cancelled - orderId: {}, userId: {}", 
                   order.getId(), order.getUser().getId());
    }

    @Override
    @Transactional
    public void completeOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
                
        order.setStatus("COMPLETED");
        orderRepository.save(order);
        
        logger.info("Order completed - orderId: {}, userId: {}, amount: {}", 
                   order.getId(), order.getUser().getId(), order.getTotalAmount());
    }
} 