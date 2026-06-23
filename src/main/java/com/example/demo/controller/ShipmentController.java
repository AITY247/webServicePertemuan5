package com.example.demo.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Shipment;
import com.example.demo.service.ShipmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    @PostMapping
    public ResponseEntity<Shipment> createShipment(
            @Valid @RequestBody Shipment shipment){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(shipmentService.createShipment(shipment));
    }

    @GetMapping
    public ResponseEntity<List<Shipment>> getAllShipments(){

        return ResponseEntity.ok(shipmentService.getAllShipments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Shipment> getShipmentById(@PathVariable Long id){

        return shipmentService.getShipmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Shipment> updateShipment(
            @PathVariable Long id,
            @Valid @RequestBody Shipment shipment){

        return ResponseEntity.ok(shipmentService.updateShipment(id, shipment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipment(@PathVariable Long id){

        shipmentService.deleteShipment(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/status")
    public ResponseEntity<List<Shipment>> searchStatus(
            @RequestParam String status){

        return ResponseEntity.ok(shipmentService.searchByStatus(status));
    }

    @GetMapping("/search/courier")
    public ResponseEntity<List<Shipment>> searchCourier(
            @RequestParam String courier){

        return ResponseEntity.ok(shipmentService.searchByCourier(courier));
    }
}