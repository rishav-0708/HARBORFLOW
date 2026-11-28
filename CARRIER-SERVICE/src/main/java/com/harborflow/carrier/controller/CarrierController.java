package com.harborflow.carrier.controller;

import com.harborflow.carrier.entity.Carrier;
import com.harborflow.carrier.service.CarrierService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carriers")
public class CarrierController {

    private final CarrierService service;

    public CarrierController(CarrierService service) {
        this.service = service;
    }

    @PostMapping
    public Carrier createCarrier(@RequestBody Carrier carrier) {
        return service.createCarrier(carrier);
    }

    @GetMapping
    public List<Carrier> getAllCarriers() {
        return service.getAllCarriers();
    }

    @GetMapping("/{id}")
    public Carrier getCarrierById(@PathVariable Long id) {
        return service.getCarrierById(id);
    }

    @PutMapping("/{id}")
    public Carrier updateCarrier(
            @PathVariable Long id,
            @RequestBody Carrier carrier) {

        return service.updateCarrier(id, carrier);
    }

    @DeleteMapping("/{id}")
    public String deleteCarrier(@PathVariable Long id) {

        service.deleteCarrier(id);

        return "Carrier deleted successfully";
    }
}