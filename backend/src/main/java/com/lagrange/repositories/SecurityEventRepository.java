package com.lagrange.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lagrange.models.SecurityEventEntity;

@Repository
public interface SecurityEventRepository extends JpaRepository<SecurityEventEntity, Long> {
}