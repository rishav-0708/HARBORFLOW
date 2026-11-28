package com.harborflow.container.service;

import com.harborflow.container.client.YardClient;
import com.harborflow.container.dto.YardSlotDTO;
import com.harborflow.container.entity.Container;
import com.harborflow.container.repository.ContainerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContainerService {

    private final ContainerRepository repository;
    private final YardClient yardClient;

    public ContainerService(ContainerRepository repository,
            YardClient yardClient) {

this.repository = repository;
this.yardClient = yardClient;
}

    // CREATE
    public Container createContainer(Container container) {

        if (container.getCurrentStatus() == null ||
            container.getCurrentStatus().isEmpty()) {

            container.setCurrentStatus("REGISTERED");
        }

        return repository.save(container);
    }

    // READ ALL
    public List<Container> getAllContainers() {

        return repository.findAll();
    }

    // READ ONE
    public Container getContainerById(Long id) {

        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Container updateContainer(
            Long id,
            Container container) {

        Container existing =
                repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setCarrierId(container.getCarrierId());
        existing.setWeight(container.getWeight());
        existing.setCargoType(container.getCargoType());
        existing.setCurrentStatus(container.getCurrentStatus());

        return repository.save(existing);
    }

    // DELETE
    public void deleteContainer(Long id) {

        repository.deleteById(id);
    }
    
    public YardSlotDTO placeContainer(Long containerId) {

        // 1. Find the container
        Container container = repository.findById(containerId)
                .orElseThrow(() ->
                        new RuntimeException("Container not found"));

        // 2. Find an empty yard slot
        YardSlotDTO emptySlot = yardClient.getEmptySlot();

        if (emptySlot == null) {
            throw new RuntimeException("No empty yard slot available");
        }

        // 3. Assign container to the empty slot
        YardSlotDTO assignedSlot =
                yardClient.assignContainer(
                        emptySlot.getSlotId(),
                        containerId
                );

        // 4. Update container status
        container.setCurrentStatus("IN_YARD");

        // 5. Save container
        repository.save(container);

        // 6. Return assigned yard slot
        return assignedSlot;
    }
}