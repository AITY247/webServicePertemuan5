package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Inventory;
import com.example.demo.repository.InventoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    // CREATE
    public Inventory createInventory(Inventory inventory){
        return inventoryRepository.save(inventory);
    }

    // READ ALL
    public List<Inventory> getAllInventories(){
        return inventoryRepository.findAll();
    }

    // READ BY ID
    public Optional<Inventory> getInventoryById(Long id){
        return inventoryRepository.findById(id);
    }

    // UPDATE
    public Inventory updateInventory(Long id, Inventory inventoryDetails){

        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory tidak ditemukan dengan id : " + id));

        inventory.setProductId(inventoryDetails.getProductId());
        inventory.setQuantity(inventoryDetails.getQuantity());
        inventory.setLocation(inventoryDetails.getLocation());

        return inventoryRepository.save(inventory);
    }

    // DELETE
    public void deleteInventory(Long id){

        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory tidak ditemukan dengan id : " + id));

        inventoryRepository.delete(inventory);
    }

    // SEARCH PRODUCT
    public List<Inventory> getByProduct(Long productId){
        return inventoryRepository.findByProductId(productId);
    }

    // LOW STOCK
    public List<Inventory> getLowStock(Integer quantity){
        return inventoryRepository.findByQuantityLessThan(quantity);
    }

}