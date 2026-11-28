package com.harborflow.gate.controller;

import com.harborflow.gate.entity.GateTransaction;
import com.harborflow.gate.service.GateService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gate")
public class GateController {

    private final GateService service;

    public GateController(GateService service) {
        this.service = service;
    }

    // CHECK-IN
    @PostMapping("/check-in")
    public GateTransaction checkIn(
            @RequestParam Long containerId,
            @RequestParam String truckLicense) {

        return service.checkIn(
                containerId,
                truckLicense
        );
    }

    // CHECK-OUT
    @PostMapping("/check-out")
    public GateTransaction checkOut(
            @RequestParam Long containerId,
            @RequestParam String truckLicense) {

        return service.checkOut(
                containerId,
                truckLicense
        );
    }

    // GET ALL
    @GetMapping("/transactions")
    public List<GateTransaction> getAllTransactions() {

        return service.getAllTransactions();
    }

    // GET BY ID
    @GetMapping("/transactions/{id}")
    public GateTransaction getTransactionById(
            @PathVariable Long id) {

        return service.getTransactionById(id);
    }
}