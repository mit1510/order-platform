package com.freelance.order_platform.repository;

import com.freelance.order_platform.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository
        extends JpaRepository<OrderEntity, Long> {
}