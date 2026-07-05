package com.delivery.courierservicenew.repository;

import com.delivery.courierservicenew.entity.CourierEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourierRepository extends JpaRepository<CourierEntity, Long> {
}