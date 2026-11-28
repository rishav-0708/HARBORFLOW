package com.harborflow.carrier.repository;

import com.harborflow.carrier.entity.Carrier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarrierRepository
        extends JpaRepository<Carrier, Long> {

}