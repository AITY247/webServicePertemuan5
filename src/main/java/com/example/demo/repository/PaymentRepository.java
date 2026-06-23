package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByPaymentStatusContainingIgnoreCase(String paymentStatus);

    List<Payment> findByPaymentMethodContainingIgnoreCase(String paymentMethod);

}