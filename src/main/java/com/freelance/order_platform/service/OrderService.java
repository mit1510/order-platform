package com.freelance.order_platform.service;

import com.freelance.order_platform.dto.CreateOrderRequest;
import com.freelance.order_platform.dto.OrderCreatedEvent;
import com.freelance.order_platform.entity.OrderEntity;
import com.freelance.order_platform.mongo.AuditLog;
import com.freelance.order_platform.repository.AuditLogRepository;
import com.freelance.order_platform.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService  {

    private final OrderRepository orderRepository;
    private final AuditLogRepository auditLogRepository;
    private final KafkaProducerService kafkaProducerService;

    public OrderEntity createOrder(CreateOrderRequest request) {

        OrderEntity order = OrderEntity.builder()
                .productName(request.getProductName())
                .amount(request.getAmount())
                .status("CREATED")
                .build();

        OrderEntity savedOrder = orderRepository.save(order);

        AuditLog log = AuditLog.builder()
                .action("ORDER_CREATED")
                .payload(savedOrder.toString())
                .createdAt(LocalDateTime.now())
                .build();

        auditLogRepository.save(log);

        OrderCreatedEvent event = OrderCreatedEvent.builder()
                .orderId(savedOrder.getId())
                .productName(savedOrder.getProductName())
                .amount(savedOrder.getAmount())
                .build();

        kafkaProducerService.publishOrderCreated(event);

        return savedOrder;
    }

    public List<OrderEntity> getAllOrders(){
        return orderRepository.findAll();
    }

    public Optional<OrderEntity> getOrderById(Long id){
         Optional<OrderEntity> order = orderRepository.findById(id);
        return order;
    }

    @Transactional
    public Optional<OrderEntity> updateOrder(
            Long id,
            OrderEntity updatedOrder) {

        return orderRepository.findById(id)
                .map(existingOrder -> {

                    existingOrder.setProductName(
                            updatedOrder.getProductName()
                    );

                    existingOrder.setAmount(
                            updatedOrder.getAmount()
                    );

                    return orderRepository.save(existingOrder);
                });
    }

}
