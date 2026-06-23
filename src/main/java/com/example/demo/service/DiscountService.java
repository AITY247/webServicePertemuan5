package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.model.Discount;
import com.example.demo.repository.DiscountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DiscountService {

    private final DiscountRepository discountRepository;

    // CREATE
    public Discount createDiscount(Discount discount){
        return discountRepository.save(discount);
    }

    // READ ALL
    public List<Discount> getAllDiscounts(){
        return discountRepository.findAll();
    }

    // READ BY ID
    public Optional<Discount> getDiscountById(Long id){
        return discountRepository.findById(id);
    }

    // UPDATE
    public Discount updateDiscount(Long id, Discount discountDetails){

        Discount discount = discountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Discount tidak ditemukan"));

        discount.setName(discountDetails.getName());
        discount.setPercentage(discountDetails.getPercentage());
        discount.setStatus(discountDetails.getStatus());

        return discountRepository.save(discount);
    }

    // DELETE
    public void deleteDiscount(Long id){

        Discount discount = discountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Discount tidak ditemukan"));

        discountRepository.delete(discount);
    }

    // SEARCH STATUS
    public List<Discount> getByStatus(String status){
        return discountRepository.findByStatus(status);
    }

    // SEARCH PERCENTAGE
    public List<Discount> getByPercentage(Integer percentage){
        return discountRepository.findByPercentageGreaterThanEqual(percentage);
    }
}