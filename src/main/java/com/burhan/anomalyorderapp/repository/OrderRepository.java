package com.burhan.anomalyorderapp.repository;

import com.burhan.anomalyorderapp.domain.model.Order;
import com.burhan.anomalyorderapp.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
    @Query("SELECT o FROM Order o WHERE o.user = :user AND o.orderDate >= :startTime")
    List<Order> findRecentOrdersByUser(@Param("user") User user, @Param("startTime") LocalDateTime startTime);

    @Query("SELECT COUNT(o) FROM Order o WHERE o.user = :user AND o.orderDate >= :startTime")
    long countRecentOrdersByUser(@Param("user") User user, @Param("startTime") LocalDateTime startTime);

    List<Order> findByUserAndSuspiciousTrue(User user);
} 