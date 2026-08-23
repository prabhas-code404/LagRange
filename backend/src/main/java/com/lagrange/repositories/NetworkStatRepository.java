package com.lagrange.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lagrange.models.NetworkStatEntity;

@Repository
public interface NetworkStatRepository extends JpaRepository<NetworkStatEntity, Long> {
}