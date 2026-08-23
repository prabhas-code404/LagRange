package com.lagrange.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lagrange.models.SystemMetricEntity;

@Repository
public interface SystemMetricRepository extends JpaRepository<SystemMetricEntity, Long> {
    // By extending JpaRepository, Spring Boot automatically writes all the SQL INSERT, UPDATE, and SELECT statements
}