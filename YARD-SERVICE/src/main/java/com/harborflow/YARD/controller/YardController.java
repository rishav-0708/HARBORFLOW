package com.harborflow.YARD.controller;



import com.harborflow.YARD.entity.Yard;
import com.harborflow.YARD.service.YardService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yard")
public class YardController {

    private final YardService service;

    public YardController(YardService service) {
        this.service = service;
    }
    @GetMapping("/empty")
    public Yard getEmptySlot() {
        return service.getEmptySlot();
    }
    // CREATE SLOT
    @PostMapping("/slots")
    public Yard createSlot(@RequestBody Yard yard) {

        return service.createSlot(yard);
    }

    // GET ALL SLOTS
    @GetMapping("/slots")
    public List<Yard> getAllSlots() {

        return service.getAllSlots();
    }

    // GET SLOT BY ID
    @GetMapping("/slots/{id}")
    public Yard getSlotById(@PathVariable Long id) {

        return service.getSlotById(id);
    }

    // UPDATE SLOT
    @PutMapping("/slots/{id}")
    public Yard updateSlot(
            @PathVariable Long id,
            @RequestBody Yard yard) {

        return service.updateSlot(id, yard);
    }

    // DELETE SLOT
    @DeleteMapping("/slots/{id}")
    public String deleteSlot(@PathVariable Long id) {

        service.deleteSlot(id);

        return "Yard slot deleted successfully";
    }

    // ASSIGN CONTAINER
    @PostMapping("/assign/{containerId}")
    public Yard assignContainer(
            @PathVariable Long containerId) {

        return service.assignContainer(containerId);
    }

    // RELEASE SLOT
    @PutMapping("/release/{slotId}")
    public Yard releaseSlot(
            @PathVariable Long slotId) {

        return service.releaseSlot(slotId);
    }
    
    @PutMapping("/{slotId}/assign")
    public Yard assignContainer(
            @PathVariable Long slotId,
            @RequestParam Long containerId) {

        return service.assignContainer(slotId, containerId);
    }
    
    
}