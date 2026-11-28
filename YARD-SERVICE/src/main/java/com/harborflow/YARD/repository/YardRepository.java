package com.harborflow.YARD.repository;

import com.harborflow.YARD.entity.Yard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface YardRepository
        extends JpaRepository<Yard, Long> {

    Optional<Yard> findFirstByIsOccupiedFalse();
}