package com.harborflow.gate.service;

import com.harborflow.gate.client.ContainerClient;
import com.harborflow.gate.entity.GateTransaction;
import com.harborflow.gate.repository.GateRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GateService {

	private final GateRepository repository;

	private final ContainerClient containerClient;

	public GateService(
	        GateRepository repository,
	        ContainerClient containerClient) {

	    this.repository = repository;
	    this.containerClient = containerClient;
	}

    // CHECK-IN
	public GateTransaction checkIn(Long containerId, String truckLicense) {

	    // 1. Check whether container exists
	    Object container = containerClient.getContainerById(containerId);

	    if (container == null) {
	        throw new RuntimeException("Container not found");
	    }

	    // 2. Place container in yard
	    containerClient.placeContainer(containerId);

	    // 3. Create gate transaction
	    GateTransaction transaction = new GateTransaction();

	    transaction.setContainerId(containerId);
	    transaction.setTransactionType("CHECK_IN");
	    transaction.setTruckLicense(truckLicense);
	    transaction.setTimestamp(LocalDateTime.now());

	    // 4. Save gate transaction
	    return repository.save(transaction);
	}
	
    // CHECK-OUT
    public GateTransaction checkOut(
            Long containerId,
            String truckLicense) {

        GateTransaction transaction =
                new GateTransaction();

        transaction.setContainerId(containerId);

        transaction.setTransactionType("CHECK_OUT");

        transaction.setTruckLicense(truckLicense);

        transaction.setTimestamp(
                LocalDateTime.now()
        );

        return repository.save(transaction);
    }

    // GET ALL TRANSACTIONS
    public List<GateTransaction> getAllTransactions() {

        return repository.findAll();
    }

    // GET TRANSACTION BY ID
    public GateTransaction getTransactionById(Long id) {

        return repository.findById(id)
                .orElse(null);
    }
}