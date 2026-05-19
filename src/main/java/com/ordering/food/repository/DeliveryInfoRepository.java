package com.ordering.food.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ordering.food.Entity.DeliveryInfo;

public interface DeliveryInfoRepository extends JpaRepository<DeliveryInfo, Long> {
    List<DeliveryInfo> findByDeliveryStatus(String status);
    List<DeliveryInfo> findByEstimatedDeliveryTimeBetween(LocalDateTime start, LocalDateTime end);
}
