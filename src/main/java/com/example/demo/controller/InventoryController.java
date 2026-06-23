package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Inventory;
import com.example.demo.service.InventoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventories")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // CREATE
    @PostMapping
    public ResponseEntity<Inventory> createInventory(
            @Valid @RequestBody Inventory inventory){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inventoryService.createInventory(inventory));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Inventory>> getAllInventories(){

        return ResponseEntity.ok(inventoryService.getAllInventories());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id){

        return inventoryService.getInventoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateInventory(
            @PathVariable Long id,
            @Valid @RequestBody Inventory inventory){

        return ResponseEntity.ok(inventoryService.updateInventory(id, inventory));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long id){

        inventoryService.deleteInventory(id);

        return ResponseEntity.noContent().build();
    }

    // SEARCH PRODUCT
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Inventory>> getByProduct(
            @PathVariable Long productId){

        return ResponseEntity.ok(inventoryService.getByProduct(productId));
    }

    // LOW STOCK
    @GetMapping("/low-stock")
    public ResponseEntity<List<Inventory>> getLowStock(
            @RequestParam Integer quantity){

        return ResponseEntity.ok(inventoryService.getLowStock(quantity));
    }

}