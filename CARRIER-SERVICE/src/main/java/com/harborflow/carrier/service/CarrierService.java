package com.harborflow.carrier.service;

import com.harborflow.carrier.entity.Carrier;
import com.harborflow.carrier.repository.CarrierRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarrierService {

    private final CarrierRepository repository;

    public CarrierService(CarrierRepository repository) {
        this.repository = repository;
    }

    public Carrier createCarrier(Carrier carrier) {
        return repository.save(carrier);
    }

    public List<Carrier> getAllCarriers() {
        return repository.findAll();
    }

    public Carrier getCarrierById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Carrier updateCarrier(Long id, Carrier carrier) {

        Carrier existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setCompanyName(carrier.getCompanyName());
        existing.setEmail(carrier.getEmail());
        existing.setPassword(carrier.getPassword());
        existing.setVesselIdentifier(carrier.getVesselIdentifier());

        return repository.save(existing);
    }

    public void deleteCarrier(Long id) {
        repository.deleteById(id);
    }
}