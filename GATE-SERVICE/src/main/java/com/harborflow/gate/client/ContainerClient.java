package com.harborflow.gate.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "CONTAINER-SERVICE")
public interface ContainerClient {

    @GetMapping("/containers/{id}")
    Object getContainerById(@PathVariable Long id);
    
    @PostMapping("/containers/{id}/place")
    Object placeContainer(@PathVariable Long id);
}