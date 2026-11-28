package com.harborflow.YARD.service;



import com.harborflow.YARD.entity.Yard;
import com.harborflow.YARD.repository.YardRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YardService {

    private final YardRepository repository;

    public YardService(YardRepository repository) {
        this.repository = repository;
    }

    // CREATE SLOT
    public Yard createSlot(Yard yard) {

        yard.setOccupied(false);
        yard.setContainerId(null);

        return repository.save(yard);
    }

    // GET ALL SLOTS
    public List<Yard> getAllSlots() {

        return repository.findAll();
    }

    // GET SLOT BY ID
    public Yard getSlotById(Long id) {

        return repository.findById(id).orElse(null);
    }

    // UPDATE SLOT
    public Yard updateSlot(Long id, Yard yard) {

        Yard existing =
                repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setZoneCode(yard.getZoneCode());
        existing.setSlotRow(yard.getSlotRow());

        return repository.save(existing);
    }

    // DELETE SLOT
    public void deleteSlot(Long id) {

        repository.deleteById(id);
    }

    // ASSIGN CONTAINER TO EMPTY SLOT
    public Yard assignContainer(Long containerId) {

        Yard availableSlot =
                repository.findFirstByIsOccupiedFalse()
                        .orElse(null);

        if (availableSlot == null) {
            return null;
        }

        availableSlot.setOccupied(true);
        availableSlot.setContainerId(containerId);

        return repository.save(availableSlot);
    }

    // RELEASE SLOT
    public Yard releaseSlot(Long slotId) {

        Yard slot =
                repository.findById(slotId).orElse(null);

        if (slot == null) {
            return null;
        }

        slot.setOccupied(false);
        slot.setContainerId(null);

        return repository.save(slot);
    }
    
    public Yard getEmptySlot() {

        List<Yard> slots = repository.findAll();

        for (Yard slot : slots) {

            if (!slot.isOccupied()) {
                return slot;
            }
        }

        return null;
    }
    
    public Yard assignContainer(Long slotId, Long containerId) {

        Yard slot = repository.findById(slotId).orElse(null);

        if (slot == null) {
            throw new RuntimeException("Yard slot not found");
        }

        if (slot.isOccupied()) {
            throw new RuntimeException("Yard slot is already occupied");
        }

        slot.setOccupied(true);
        slot.setContainerId(containerId);

        return repository.save(slot);
    }
}
