package com.harborflow.container.controller;

import com.harborflow.container.dto.YardSlotDTO;
import com.harborflow.container.entity.Container;
import com.harborflow.container.service.ContainerService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/containers")
public class ContainerController {

    private final ContainerService service;

    public ContainerController(ContainerService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Container createContainer(
            @RequestBody Container container) {

        return service.createContainer(container);
    }

    // READ ALL
    @GetMapping
    public List<Container> getAllContainers() {

        return service.getAllContainers();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Container getContainerById(
            @PathVariable Long id) {

        return service.getContainerById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Container updateContainer(
            @PathVariable Long id,
            @RequestBody Container container) {

        return service.updateContainer(id, container);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteContainer(
            @PathVariable Long id) {

        service.deleteContainer(id);

        return "Container deleted successfully";
    }
    
    @PostMapping("/{id}/place")
    public YardSlotDTO placeContainer(@PathVariable Long id) {

        return service.placeContainer(id);
    }
}