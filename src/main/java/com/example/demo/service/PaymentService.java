package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Payment;
import com.example.demo.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    // CREATE
    public Payment createPayment(Payment payment){
        return paymentRepository.save(payment);
    }

    // READ ALL
    public List<Payment> getAllPayments(){
        return paymentRepository.findAll();
    }

    // READ BY ID
    public Optional<Payment> getPaymentById(Long id){
        return paymentRepository.findById(id);
    }

    // UPDATE
    public Payment updatePayment(Long id, Payment paymentDetails){

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment tidak ditemukan dengan id : " + id));

        payment.setOrderId(paymentDetails.getOrderId());
        payment.setAmount(paymentDetails.getAmount());
        payment.setPaymentMethod(paymentDetails.getPaymentMethod());
        payment.setPaymentStatus(paymentDetails.getPaymentStatus());

        return paymentRepository.save(payment);
    }

    // DELETE
    public void deletePayment(Long id){

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment tidak ditemukan dengan id : " + id));

        paymentRepository.delete(payment);
    }

    // SEARCH STATUS
    public List<Payment> searchByStatus(String status){
        return paymentRepository.findByPaymentStatusContainingIgnoreCase(status);
    }

    // SEARCH METHOD
    public List<Payment> searchByMethod(String method){
        return paymentRepository.findByPaymentMethodContainingIgnoreCase(method);
    }
}