package com.harborflow.gate.repository;

import com.harborflow.gate.entity.GateTransaction;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GateRepository
        extends JpaRepository<GateTransaction, Long> {
}