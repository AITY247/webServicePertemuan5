package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatusContainingIgnoreCase(String status);

    List<Order> findByUserId(Long userId);

}