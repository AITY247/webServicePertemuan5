package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Shipment;
import com.example.demo.repository.ShipmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    // CREATE
    public Shipment createShipment(Shipment shipment){
        return shipmentRepository.save(shipment);
    }

    // READ ALL
    public List<Shipment> getAllShipments(){
        return shipmentRepository.findAll();
    }

    // READ BY ID
    public Optional<Shipment> getShipmentById(Long id){
        return shipmentRepository.findById(id);
    }

    // UPDATE
    public Shipment updateShipment(Long id, Shipment shipmentDetails){

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Shipment tidak ditemukan dengan id : " + id));

        shipment.setOrderId(shipmentDetails.getOrderId());
        shipment.setCourier(shipmentDetails.getCourier());
        shipment.setTrackingNumber(shipmentDetails.getTrackingNumber());
        shipment.setStatus(shipmentDetails.getStatus());

        return shipmentRepository.save(shipment);
    }

    // DELETE
    public void deleteShipment(Long id){

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Shipment tidak ditemukan dengan id : " + id));

        shipmentRepository.delete(shipment);
    }

    // SEARCH STATUS
    public List<Shipment> searchByStatus(String status){
        return shipmentRepository.findByStatusContainingIgnoreCase(status);
    }

    // SEARCH COURIER
    public List<Shipment> searchByCourier(String courier){
        return shipmentRepository.findByCourierContainingIgnoreCase(courier);
    }

}