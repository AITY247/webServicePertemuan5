package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Supplier;
import com.example.demo.repository.SupplierRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository supplierRepository;

    // CREATE
    public Supplier createSupplier(Supplier supplier){
        return supplierRepository.save(supplier);
    }

    // READ ALL
    public List<Supplier> getAllSuppliers(){
        return supplierRepository.findAll();
    }

    // READ BY ID
    public Optional<Supplier> getSupplierById(Long id){
        return supplierRepository.findById(id);
    }

    // UPDATE
    public Supplier updateSupplier(Long id, Supplier supplierDetails){

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier tidak ditemukan dengan id : " + id));

        supplier.setName(supplierDetails.getName());
        supplier.setAddress(supplierDetails.getAddress());
        supplier.setPhone(supplierDetails.getPhone());
        supplier.setEmail(supplierDetails.getEmail());

        return supplierRepository.save(supplier);
    }

    // DELETE
    public void deleteSupplier(Long id){

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier tidak ditemukan dengan id : " + id));

        supplierRepository.delete(supplier);
    }

    // SEARCH NAME
    public List<Supplier> searchByName(String name){
        return supplierRepository.findByNameContainingIgnoreCase(name);
    }

    // SEARCH ADDRESS
    public List<Supplier> searchByAddress(String address){
        return supplierRepository.findByAddressContainingIgnoreCase(address);
    }

}