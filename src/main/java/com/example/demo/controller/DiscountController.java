package com.example.demo.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Discount;
import com.example.demo.service.DiscountService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/discounts")
@RequiredArgsConstructor
public class DiscountController {

    private final DiscountService discountService;

    @PostMapping
    public ResponseEntity<Discount> createDiscount(
            @Valid @RequestBody Discount discount){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(discountService.createDiscount(discount));
    }

    @GetMapping
    public ResponseEntity<List<Discount>> getAllDiscounts(){

        return ResponseEntity.ok(discountService.getAllDiscounts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Discount> getDiscountById(@PathVariable Long id){

        return discountService.getDiscountById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Discount> updateDiscount(
            @PathVariable Long id,
            @Valid @RequestBody Discount discount){

        return ResponseEntity.ok(discountService.updateDiscount(id, discount));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiscount(@PathVariable Long id){

        discountService.deleteDiscount(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Discount>> getByStatus(
            @PathVariable String status){

        return ResponseEntity.ok(discountService.getByStatus(status));
    }

    @GetMapping("/percentage/{percentage}")
    public ResponseEntity<List<Discount>> getByPercentage(
            @PathVariable Integer percentage){

        return ResponseEntity.ok(discountService.getByPercentage(percentage));
    }
}