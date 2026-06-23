package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Supplier;
import com.example.demo.service.SupplierService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    // CREATE
    @PostMapping
    public ResponseEntity<Supplier> createSupplier(
            @Valid @RequestBody Supplier supplier){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(supplierService.createSupplier(supplier));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Supplier>> getAllSuppliers(){

        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable Long id){

        return supplierService.getSupplierById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Supplier> updateSupplier(
            @PathVariable Long id,
            @Valid @RequestBody Supplier supplier){

        return ResponseEntity.ok(supplierService.updateSupplier(id, supplier));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id){

        supplierService.deleteSupplier(id);

        return ResponseEntity.noContent().build();
    }

    // SEARCH NAME
    @GetMapping("/search/name")
    public ResponseEntity<List<Supplier>> searchByName(
            @RequestParam String name){

        return ResponseEntity.ok(supplierService.searchByName(name));
    }

    // SEARCH ADDRESS
    @GetMapping("/search/address")
    public ResponseEntity<List<Supplier>> searchByAddress(
            @RequestParam String address){

        return ResponseEntity.ok(supplierService.searchByAddress(address));
    }
}